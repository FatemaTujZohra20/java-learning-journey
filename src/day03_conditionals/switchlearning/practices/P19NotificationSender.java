package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 19: Sending notifications
 *
 * CONCEPT: Record patterns with several components and guards
 *   Each notification record has several fields. With a record pattern we
 *   take out all of them in one line, then use guards to pick a special
 *   path, for example an urgent email or an SMS that is too long.
 *
 * RULES TO REMEMBER:
 *   - The record pattern must list ALL components, in order.
 *   - A guard can look at any of the extracted components.
 *   - We cannot skip a component in Java 21 (the "_" placeholder came
 *     later), so we give every component a name, even if we do not use it.
 *
 * EXPECTED OUTPUT:
 *   [URGENT EMAIL] to boss@work.com: Server down
 *   Email to friend@mail.com: Lunch?
 *   SMS to +8801700000000: Your code is 1234
 *   SMS to +8801800000000 is too long (45 chars), sending as 2 parts
 *   Push to device-77 (silent)
 *   Push to device-88: New message
 */
public class P19NotificationSender {

    sealed interface Notification permits Email, Sms, Push {}

    record Email(String to, String subject, boolean urgent) implements Notification {}

    record Sms(String phone, String text) implements Notification {}

    record Push(String deviceId, String title, boolean silent) implements Notification {}

    static final int SMS_LIMIT = 30;

    static String send(Notification n) {
        return switch (n) {
            case Email(String to, String subject, boolean urgent) when urgent ->
                    "[URGENT EMAIL] to " + to + ": " + subject;
            case Email(String to, String subject, boolean urgent) ->
                    "Email to " + to + ": " + subject;
            case Sms(String phone, String text) when text.length() > SMS_LIMIT ->
                    "SMS to " + phone + " is too long (" + text.length()
                            + " chars), sending as " + ((text.length() + SMS_LIMIT - 1) / SMS_LIMIT) + " parts";
            case Sms(String phone, String text) -> "SMS to " + phone + ": " + text;
            // title is not used here, but the pattern still has to name it
            case Push(String deviceId, String title, boolean silent) when silent ->
                    "Push to " + deviceId + " (silent)";
            case Push(String deviceId, String title, boolean silent) ->
                    "Push to " + deviceId + ": " + title;
        };
    }

    public static void main(String[] args) {
        Notification[] list = {
                new Email("boss@work.com", "Server down", true),
                new Email("friend@mail.com", "Lunch?", false),
                new Sms("+8801700000000", "Your code is 1234"),
                new Sms("+8801800000000", "Your parcel will arrive tomorrow before noon."),
                new Push("device-77", "Sync done", true),
                new Push("device-88", "New message", false)
        };

        for (Notification n : list) {
            System.out.println(send(n));
        }
    }
}

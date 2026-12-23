package day02_variables.advanced_operators.bitwise_operator.permission_manager_system;

public enum Permission {
    
    READ(1),
    WRITE(2),
    DELETE(4),
    EXECUTE(8);
    
    private final int value;
    
    Permission(int value) {
        this.value = value;
    }
    
    public int getValue(){
        return value;
    }
}

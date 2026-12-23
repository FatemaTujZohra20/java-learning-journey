package day02_variables.advanced_operators.bitwise_operator.permission_manager_system;

public class PermissionApp {
    public static void main(String[] args) {
        PermissionManagerService permissionManagerService = new PermissionManagerService();
        
        // Enable READ and WRITE
        permissionManagerService.enablePermission(Permission.READ);
        permissionManagerService.enablePermission(Permission.WRITE);
        
        System.out.println("Current permission: "
                            + permissionManagerService.getPermissions()
        );
        
        // Check READ
        System.out.println(
                "READ enabled: "
                         + permissionManagerService.hasPermission(Permission.READ)
        );
        
        // Check DELETE
        System.out.println(
                "DELETE enabled: "
                           + permissionManagerService.hasPermission(Permission.DELETE)
        );
        
        // Disable WRITE
        permissionManagerService.disablePermission(Permission.WRITE);
        
        System.out.println(
                "WRITE enabled after disabling: "
                                + permissionManagerService.hasPermission(Permission.WRITE)
        );
        
        // Toggle DELETE: OFF -> ON
        permissionManagerService.togglePermission(Permission.DELETE);
        
        System.out.println(
                "DELETE enabled after toggling: "
                                  + permissionManagerService.hasPermission(Permission.DELETE)
        );
        
        // Toggle DELETE again: ON -> OFF
        permissionManagerService.togglePermission(Permission.DELETE);
        
        System.out.println(
                "DELETE enabled after second toggling: "
                                 + permissionManagerService.hasPermission(Permission.DELETE)
        );
        
    }
}

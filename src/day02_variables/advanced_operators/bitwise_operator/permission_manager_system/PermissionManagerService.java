package day02_variables.advanced_operators.bitwise_operator.permission_manager_system;

public class PermissionManagerService {
    
    private int permissions;
    
    
    public PermissionManagerService() {
        this.permissions = 0;
    }
    
    // Enable a permission
    public void enablePermission(Permission permission) {
        permissions |= permission.getValue();
    }
    
    // Disable a permission
    public void disablePermission(Permission permission) {
        permissions &= ~permission.getValue();
    }
    
    // Check whether a permission is enabled
    public boolean hasPermission(Permission permission) {
        return (permissions & permission.getValue()) != 0;
    }
    
    // Toggle a permission
    public void togglePermission(Permission permission) {
        permissions ^= permission.getValue();
    }
    
    // Return current permission bit mask
    public int getPermissions() {
        return permissions;
    }
}

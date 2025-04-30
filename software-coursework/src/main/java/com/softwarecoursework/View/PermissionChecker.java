package com.softwarecoursework.View;

import com.softwarecoursework.Authenticator;

public class PermissionChecker {
    private Authenticator authenticator;

    public PermissionChecker(Authenticator authenticator) {
        this.authenticator = authenticator;
    }

    public boolean canEditDashboard(String username) {
        String role = authenticator.getUserRole(username);
        return Role.ADMIN.equals(role) || Role.USER.equals(role);
    }

    public boolean canViewDashboard(String username) {
        String role = authenticator.getUserRole(username);
        return role != null; // All roles can view
    }

    public boolean canChangeUserRoles(String username) {
        return Role.ADMIN.equals(authenticator.getUserRole(username));
    }
}

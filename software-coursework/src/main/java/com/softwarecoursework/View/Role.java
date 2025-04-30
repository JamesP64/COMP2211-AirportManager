package com.softwarecoursework.View;

public class Role {
        public static final String ADMIN = "admin";
        public static final String USER = "user";
        public static final String VIEWER = "viewer";

        public static boolean isValidRole(String role) {
                return ADMIN.equals(role) || USER.equals(role) || VIEWER.equals(role);
        }
}
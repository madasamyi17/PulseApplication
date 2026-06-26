package com.icanio.pulse.Utils;

import com.icanio.pulse.Model.User;

public class UserHelperMethods {

    private UserHelperMethods() {
    }

    public static String generateEmployeeCode() {
        return "generated_code";
    }

    public static int calculateProfileCompletion(boolean hasEducation, boolean hasSkills) {

        int percentage = 40;
        if (hasEducation) {
            percentage += 30;
        }
        if (hasSkills) {
            percentage += 30;
        }
        return percentage;
    }

    private static boolean isPersonalInfoCompleted(User user) {

        return user.getEmployeeCode() != null
                && user.getFirstName() != null
                && user.getEmail() != null
                && user.getPhone() != null
                && user.getRole() != null
                && user.getDesignation() != null;
    }
}
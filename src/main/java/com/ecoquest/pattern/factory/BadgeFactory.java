package com.ecoquest.pattern.factory;

public class BadgeFactory {

    public static String createBadge(int points) {
        if (points >= 1000) {
            return "Eco Legend";
        } else if (points >= 500) {
            return "Earth Guardian";
        } else if (points >= 100) {
            return "Nature Friend";
        } else {
            return "Participant";
        }
    }
}

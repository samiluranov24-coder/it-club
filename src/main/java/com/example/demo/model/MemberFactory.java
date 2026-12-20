package com.example.demo.model;

import com.example.demo.exception.ValidationException;

/** The only place where concrete member subclasses are created (Factory pattern). */
public final class MemberFactory {
    private MemberFactory() {}

    public static ClubMember create(String direction, String code, String name, int course,
                                    String dep, String skill, String lang, String e1, String e2) {
        if (direction == null) throw new ValidationException("Direction is required");
        return switch (direction) {
            case "Programming"   -> new Programming(code, name, course, dep, skill, lang, e1, e2);
            case "WebDeveloper"  -> new WebDeveloper(code, name, course, dep, skill, lang, e1, count(e2));
            case "Cybersecurity" -> new Cybersecurity(code, name, course, dep, skill, lang, e1, e2);
            default -> throw new ValidationException("Unknown direction: " + direction);
        };
    }

    private static int count(String s) {
        if (s == null || s.isBlank()) return 0;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("Projects count must be a number");
        }
    }
}

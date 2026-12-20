package com.example.demo.model;

import java.util.Comparator;

public final class Comparators {
    private Comparators() {}

    public static final Comparator<ClubMember> BY_NAME = Comparator.comparing(ClubMember::getName);
    public static final Comparator<ClubMember> BY_COURSE_THEN_NAME =
            Comparator.comparingInt(ClubMember::getCourse).thenComparing(ClubMember::getName);
    public static final Comparator<ClubMember> BY_DEPT_THEN_COURSE_DESC =
            Comparator.comparing(ClubMember::getDepartment)
                    .thenComparing(Comparator.comparingInt(ClubMember::getCourse).reversed());
}

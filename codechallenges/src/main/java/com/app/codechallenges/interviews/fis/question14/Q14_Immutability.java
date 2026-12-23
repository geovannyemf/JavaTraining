package com.app.codechallenges.interviews.fis.question14;

import java.util.Set;

/**
 * Q14 - Immutability
 * Correct options: 1, 2, 4, 5
 * Option 3 (setters) breaks immutability.
 */
public final class Q14_Immutability {

    private final String empId;
    private final Set<String> skills;

    public Q14_Immutability(String empId, Set<String> skills) {
        this.empId = empId;
        this.skills = Set.copyOf(skills); // defensive copy on input
    }

    public String getEmployeeId() {
        return empId;
    }

    public Set<String> getSkills() {
        return skills; // Set.copyOf already returns unmodifiable
    }
}

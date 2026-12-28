package com.aung.employee.enun;

import java.util.Arrays;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum Position {
	CEO("001", "Chief Executive Officer"),
    CTO("002", "Chief Technology Officer"),
    DIRECTOR("003", "Director"),
    DEPUTY_DIRECTOR("004", "Deputy Director"),
    GENERAL_MANAGER("005", "General Manager"),
    MANAGER("006", "MANAGER"),
    ASSISTANT_MANAGER("007", "Assistant Manager"),
    TEAM_LEAD("008", "Team Lead"),
    SENIOR_DEVELOPER("009", "Senior Developer"),
    DEVELOPER("010", "Developer"),
    JUNIOR_DEVELOPER("011", "Junior Developer"),
    INTERN("012", "Intern"),
    SUPERVISOR("013", "Supervisor"),
    STAFF("014", "Staff"),
    Unknown_Position("000", "Unknown Position");	

    private final String code;
    private final String displayName;
	
    public static Position getByCode(String code) {
        return Arrays.stream(values())
                .filter(position -> position.code.equals(code))
                .findFirst()
                .orElse(Unknown_Position);
    }

    public static Position getByDisplayName(String displayName) {
        return Arrays.stream(values())
                .filter(position -> position.displayName.equalsIgnoreCase(displayName))
                .findFirst()
                .orElse(Unknown_Position);
    }
}







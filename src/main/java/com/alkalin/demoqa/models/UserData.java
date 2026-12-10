package com.alkalin.demoqa.models;

/**
 * Represents general user information used in test data.
 *
 * @param fullName the user's full name
 * @param email the user's email address
 * @param currentAddress the user's current address
 * @param permanentAddress the user's permanent address
 */
public record UserData(
        String fullName,
        String email,
        String currentAddress,
        String permanentAddress
) {
}

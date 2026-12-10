package com.alkalin.demoqa.utils;

import com.alkalin.demoqa.models.UserData;
import net.datafaker.Faker;

import java.util.Locale;

/**
 * Generates test data used by automated tests.
 */
public final class TestDataFactory {

    /**
     * Prevents instantiation of this utility class.
     */
    private TestDataFactory() {
    }

    /**
     * Generates random user information.
     *
     * @return a UserData object containing randomly generated information
     */
    public static UserData createUserData() {
        Faker faker = new Faker(Locale.ENGLISH);

        return new UserData(
                faker.name().fullName(),
                faker.internet().safeEmailAddress(),
                faker.address().fullAddress(),
                faker.address().fullAddress()
        );
    }
}

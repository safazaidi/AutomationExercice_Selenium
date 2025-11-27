package com.tests.project_name.utils;

import com.github.javafaker.Faker;

import java.util.Locale;

public class FakerUtils {

	public long generateRandomNumber() {
		Faker faker = new Faker();
		return faker.number().randomNumber(5, true);
	}

	public static String generateFirstName() {
		Faker faker = new Faker();
		return faker.name().firstName();
	}

	public String generateLastName() {
		Faker faker = new Faker();
		return faker.name().lastName();
	}

    public static String generateEmail(){
        Faker faker = new Faker();
        String firstName = faker.name().firstName().toLowerCase(Locale.ROOT);
        String lastName = faker.name().lastName().toLowerCase(Locale.ROOT);
        int randomNumber = faker.number().numberBetween(1000, 9999);

        return firstName + "." + lastName + randomNumber + "@gmail.com";

    }

    public static String generatePassword(){
        Faker faker = new Faker();
        return faker.internet().password();

    }
}

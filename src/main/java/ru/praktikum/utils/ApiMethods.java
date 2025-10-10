package ru.praktikum.utils;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import static ru.praktikum.utils.EnvConfig.*;

public class ApiMethods {

    @Step("Create user API method")
    public static void createUser(UserPojo userPojo) {
        RestAssured.given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .body(userPojo)
                .when()
                .post(CREATE_USER_ENDPOINT)
                .then();
    }

    @Step("Login user API method")
    public static ValidatableResponse loginUser(UserPojo userPojo) {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .body(userPojo)
                .when()
                .post(LOGIN_USER_ENDPOINT)
                .then();
    }

    @Step("Delete user API method")
    public static ValidatableResponse deleteUser(UserPojo userPojo) {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .header("Authorization", userPojo.getAccessToken())
                .when()
                .delete(STATUS_USER_ENDPOINT)
                .then();
    }
}
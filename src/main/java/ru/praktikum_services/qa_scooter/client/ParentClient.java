package ru.praktikum_services.qa_scooter.client;
//Класс базовых спецификаций
//Импорт
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
//
public class ParentClient {

    protected static final String HOME_URL = "http://qa-scooter.praktikum-services.ru"; //Базовый URL
    protected RequestSpecification getBaseSpecification() {
        return new RequestSpecBuilder()
                .setBaseUri(HOME_URL) //Подставляем базовый url
                .setContentType(ContentType.JSON) //Добавляем в запрос Content-Type: application/json
                .addFilter(new AllureRestAssured()) //Прикрепляем запросы и ответы к Allure отчёту
                .build();
    }
}

package ru.praktikum_services.qa_scooter.client;

//Импорты
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.praktikum_services.qa_scooter.pojo.courier.CreateCourier;
import ru.praktikum_services.qa_scooter.pojo.courier.LoginCourier;
import static io.restassured.RestAssured.given;
//

public class CourierClient extends ParentClient {
    //Поля
    private static final String TOP_COURIER_API = "/api/v1/courier";
    //

    //Методы
    @Step("Создание курьера")
    public ValidatableResponse create(CreateCourier courier) {
        return given()
                .spec(getBaseSpecification())
                .body(courier)
                .when()
                .post(TOP_COURIER_API)
                .then();
    }

    @Step("Авторизация курьера")
    public ValidatableResponse authorization(LoginCourier courier) {
        return given()
                .spec(getBaseSpecification())
                .body(courier)
                .when()
                .post(TOP_COURIER_API + "/login")
                .then();
    }

    @Step("Удаление курьера")
    public ValidatableResponse removeCourier(int courierId) {
        return given()
                .spec(getBaseSpecification())
                .when()
                .delete(TOP_COURIER_API + "/" + courierId)
                .then();
    }
    //
}

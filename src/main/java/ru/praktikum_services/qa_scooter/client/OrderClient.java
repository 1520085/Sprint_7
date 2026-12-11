package ru.praktikum_services.qa_scooter.client;

//Импорт
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.praktikum_services.qa_scooter.pojo.order.CreateOrder;
import static io.restassured.RestAssured.given;
//

public class OrderClient extends ParentClient {
    //Поля
    private static final String TOP_ORDERS_API = "/api/v1/orders";
    //

    @Step("Создание заказа")
    public ValidatableResponse CreateOrder(CreateOrder createOrder){
        return given()
                .spec(getBaseSpecification())
                .body(createOrder)
                .when()
                .post(TOP_ORDERS_API)
                .then();
    }
    @Step("Получение списка заказов")
    public ValidatableResponse GetOrderList(){
        return given()
                .spec(getBaseSpecification())
                .when()
                .get(TOP_ORDERS_API)
                .then();
    }

}

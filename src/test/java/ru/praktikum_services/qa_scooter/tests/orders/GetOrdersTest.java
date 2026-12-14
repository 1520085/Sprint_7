package ru.praktikum_services.qa_scooter.tests.orders;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import ru.praktikum_services.qa_scooter.client.OrderClient;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.*;

public class GetOrdersTest {
    @Test
    @DisplayName("Получение списка заказов")
    public void getOrdersTest(){
        OrderClient orderClient = new OrderClient();
        orderClient.GetOrderList()
                .statusCode(SC_OK)
                .body("orders",notNullValue())
                .body("orders", not(empty()));
    }
}

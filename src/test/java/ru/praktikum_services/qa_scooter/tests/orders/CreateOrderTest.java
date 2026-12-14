package ru.praktikum_services.qa_scooter.tests.orders;
//Класс проверки создания заказа

//Импорт
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.praktikum_services.qa_scooter.client.OrderClient;
import ru.praktikum_services.qa_scooter.pojo.order.CreateOrder;

import java.util.List;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.Matchers.notNullValue;
//

@RunWith(Parameterized.class)
public class CreateOrderTest {
    //Поля
    private final List<String> color;
    //
    //Конструкторы
    public CreateOrderTest(List<String> color){
        this.color=color;
    }
    //
    //Параметризованный метод
    @Parameterized.Parameters(name="Цвет: {0}")
    public static Object[][] getOrderData() {
        return new Object[][]{
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of("BLACK","GREY")},
                {List.of()}
        };
    }
    //
    @Test
    @DisplayName("Создание заказа с разными цветами самоката")
    public void createOrderTest(){
        OrderClient orderClient = new OrderClient();
        CreateOrder order = new CreateOrder(
                "Клара",
                "Булочкина",
                "Ватутина, 18",
                "+79990009999",
                "2026-12-30",
                "Хочу розовый!",
                2,
                5,
                color
        );
        orderClient.CreateOrder(order)
                .statusCode(SC_CREATED)
                .body("track", notNullValue());
    }
}

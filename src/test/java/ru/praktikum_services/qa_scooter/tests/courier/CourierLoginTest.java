package ru.praktikum_services.qa_scooter.tests.courier;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum_services.qa_scooter.client.CourierClient;
import ru.praktikum_services.qa_scooter.pojo.courier.CreateCourier;
import ru.praktikum_services.qa_scooter.pojo.courier.LoginCourier;

import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest {
    //Поля
    private CourierClient courierClient;
    private CreateCourier createCourier;
    String uniqueCourierLogin = "Klimova_"+(""+System.currentTimeMillis()).substring(9,13);
    String uniquePassword = java.util.UUID.randomUUID().toString().replace("-","").substring(3,15);
    String firstName = "Natali";
    //
    @Before
    public void createCourier(){
        courierClient = new CourierClient();
        createCourier = new CreateCourier(uniqueCourierLogin, uniquePassword, firstName);
        System.out.print("\nЛогин: "+uniqueCourierLogin+" "+"Пароль: "+uniquePassword);
        courierClient.create(createCourier);
    }
    @After
    public void removeCourier() {
        Integer courierID;
        courierID = courierClient.authorization(new LoginCourier(createCourier.getLogin(),
                        createCourier.getPassword()))
                .extract()
                .path("id");
        System.out.println(" ID: " + courierID);
        if (courierID != null) {
            courierClient
                    .removeCourier(courierID);
            System.out.println("Пользователь удалён");
        }
    }
    @Test
    @DisplayName("Курьер может авторизоваться")
    public void courierCanLoginTest(){
            LoginCourier loginCourier = new LoginCourier(createCourier.getLogin(),createCourier.getPassword());
            courierClient.authorization(loginCourier)
                    .statusCode(200)
                    .body("id", notNullValue());
        }
}

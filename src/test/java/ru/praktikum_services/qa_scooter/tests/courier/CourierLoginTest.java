package ru.praktikum_services.qa_scooter.tests.courier;

import groovy.util.logging.Log;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum_services.qa_scooter.client.CourierClient;
import ru.praktikum_services.qa_scooter.pojo.courier.CreateCourier;
import ru.praktikum_services.qa_scooter.pojo.courier.LoginCourier;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;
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
                    .statusCode(SC_OK)
                    .body("id", notNullValue());
    }

    @Test
    @DisplayName("Для авторизации необходимо передать обязательное поле: Логин")
    public void noLoginAuthTest(){
        LoginCourier loginCourier = new LoginCourier(null, createCourier.getPassword());
        courierClient.authorization(loginCourier)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }
    @Test
    @DisplayName("Для авторизации необходимо передать обязательное поле: Пароль")
    public void noPasswordAuthTest(){
        LoginCourier loginCourier = new LoginCourier(createCourier.getLogin(),null);
        courierClient.authorization(loginCourier)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }
    @Test
    @DisplayName("Возврат ошибки при неверном логине")
    public void getErrorWrongLoginTest(){
        LoginCourier loginCourier = new LoginCourier("QwerTeen",createCourier.getPassword());
        courierClient.authorization(loginCourier)
                .statusCode(SC_NOT_FOUND)
                .body("message",equalTo("Учетная запись не найдена"));
    }
    @Test
    @DisplayName("Возврат ошибки при неверном пароле")
    public void getErrorWrongPasswordTest(){
        LoginCourier loginCourier = new LoginCourier(createCourier.getLogin(),"00005556");
        courierClient.authorization(loginCourier)
                .statusCode(SC_NOT_FOUND)
                .body("message",equalTo("Учетная запись не найдена"));
    }
}

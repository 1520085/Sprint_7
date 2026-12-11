package ru.praktikum_services.qa_scooter.tests.courier;
//Импорты
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum_services.qa_scooter.client.CourierClient;
import ru.praktikum_services.qa_scooter.pojo.courier.CreateCourier;
import ru.praktikum_services.qa_scooter.pojo.courier.LoginCourier;
import static org.hamcrest.Matchers.equalTo;
//
public class CourierCreateTest {
    //Поля
    //private int courierId;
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
    }
    @After
    public void removeCourier(){
        Integer courierID;
        courierID = courierClient.authorization(new LoginCourier(createCourier.getLogin(),
                createCourier.getPassword()))
                .extract()
                .path("id");
        System.out.println(" ID: "+courierID);
        if (courierID != null){
            courierClient
                    .removeCourier(courierID);
            System.out.println("Пользователь удалён");
        }
    }

    //Тесты
    @Test
    @DisplayName("Успешное создание курика с ответом 201")
    public void courierCanBeCreatedTest(){
        ValidatableResponse response = courierClient.create(createCourier);
        response.statusCode(201);
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    public void duplicateCourierNoCreatedTest(){
        courierClient.create(createCourier);
        ValidatableResponse response = courierClient.create(createCourier);
        response.statusCode(409);
    }

    @Test
    @DisplayName("Проверка обязательности наличия полей: login")
    public void noLoginTest(){
        CreateCourier notLoginCourier=new CreateCourier(null, uniquePassword, firstName);
        ValidatableResponse response = courierClient.create(notLoginCourier);
        response.statusCode(400);
    }

    @Test
    @DisplayName("Проверка обязательности наличия полей: password")
    public void noPasswordTest(){
        CreateCourier notPasswordCourier=new CreateCourier(uniqueCourierLogin, null, firstName);
        ValidatableResponse response = courierClient.create(notPasswordCourier);
        response.statusCode(400);
    }

    @Test
    @DisplayName("Успешное создание курьера с ответом ok: true")
    public void courierCreatedStatusOkTest(){
        ValidatableResponse response = courierClient.create(createCourier);
        response.body("ok",equalTo(true));
}
    @Test
    @DisplayName("Проверка вывода ошибки при отсутствии обязательного поля")
    public void getErrorWithoutLoginTest(){
        CreateCourier notLoginCourier = new CreateCourier(null, uniquePassword, firstName);
        ValidatableResponse response = courierClient.create(notLoginCourier);
        response.body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
    @Test
    @DisplayName("Проверка вывода ошибки при повторном создании учётной записи")
    public void getErrorWhenLoginTaken(){
        courierClient.create(createCourier);
        ValidatableResponse response = courierClient.create(createCourier);
        response.body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }
}

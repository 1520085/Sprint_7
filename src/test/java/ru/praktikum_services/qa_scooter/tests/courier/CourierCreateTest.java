package ru.praktikum_services.qa_scooter.tests.courier;
//Импорты
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum_services.qa_scooter.client.CourierClient;
import ru.praktikum_services.qa_scooter.pojo.courier.CreateCourier;
import ru.praktikum_services.qa_scooter.pojo.courier.LoginCourier;
//HTTP коды
//
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;
//
public class CourierCreateTest {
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
    @DisplayName("Успешное создание курьера с ответом 201")
    public void courierCanBeCreatedTest(){
        ValidatableResponse response = courierClient.create(createCourier);
        response.statusCode(SC_CREATED);
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    @Description("Так же проверка вывода ошибки")
    public void duplicateCourierNoCreatedTest(){
        courierClient.create(createCourier);
        ValidatableResponse response = courierClient.create(createCourier);
        response.statusCode(SC_CONFLICT)
                .body("message",equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Test
    @DisplayName("Проверка обязательности наличия полей: login")
    @Description("Так же проверка вывода ошибки")
    public void noLoginTest(){
        CreateCourier notLoginCourier=new CreateCourier(null, uniquePassword, firstName);
        ValidatableResponse response = courierClient.create(notLoginCourier);
        response.statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));;
    }

    @Test
    @DisplayName("Проверка обязательности наличия полей: password")
    @Description("Так же проверка вывода ошибки")
    public void noPasswordTest(){
        CreateCourier notPasswordCourier=new CreateCourier(uniqueCourierLogin, null, firstName);
        ValidatableResponse response = courierClient.create(notPasswordCourier);
        response.statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));;
    }

    @Test
    @DisplayName("Успешное создание курьера с ответом ok: true")
    public void courierCreatedStatusOkTest(){
        ValidatableResponse response = courierClient.create(createCourier);
        response.body("ok",equalTo(true));
}
}

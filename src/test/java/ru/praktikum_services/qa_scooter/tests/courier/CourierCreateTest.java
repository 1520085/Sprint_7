package ru.praktikum_services.qa_scooter.tests.courier;

import org.junit.After;
import org.junit.Before;
import ru.praktikum_services.qa_scooter.client.CourierClient;
import ru.praktikum_services.qa_scooter.pojo.courier.CreateCourier;
import ru.praktikum_services.qa_scooter.pojo.courier.LoginCourier;

public class CourierCreateTest {
    //Поля
    private int courierId;
    private CourierClient courierClient;
    private CreateCourier createCourier;
    //
    @Before
    public void createCourier(){
        courierClient = new CourierClient();
        String uniqueCourierLogin = "Klimova_"+System.currentTimeMillis();
        String uniquePassword = java.util.UUID.randomUUID().toString().replace("-","").substring(3,15);
        createCourier = new CreateCourier(uniqueCourierLogin, uniquePassword, "Nataha")
    }
    @After
    public void removeCourier(){
        Integer courierID;
        courierID = courierClient.authorization(new LoginCourier(createCourier.getLogin(),
                createCourier.getPassword()))
                .extract()
                .path("id");
        if (courierID != null){
            courierClient
                    .removeCourier(courierID);
        }
    }
}

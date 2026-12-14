package ru.praktikum_services.qa_scooter.pojo.courier;

import groovy.util.logging.Log;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Класс авторицзации курьера
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginCourier {
    //Поля
    private String login;
    private String password;
}

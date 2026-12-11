package ru.praktikum_services.qa_scooter.pojo.courier;

import groovy.util.logging.Log;

//Класс авторицзации курьера
public class LoginCourier {
    //Поля

    private String login;
    private String password;
    //
    //Геттеры, сеттеры
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    //

    //Конструкторы
    public LoginCourier() {} //для gson
    public LoginCourier(String login, String password) {
        this.login = login;
        this.password = password;
    }
}

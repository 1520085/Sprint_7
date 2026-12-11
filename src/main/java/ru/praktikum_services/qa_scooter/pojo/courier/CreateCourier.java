package ru.praktikum_services.qa_scooter.pojo.courier;
//Класс создания курьера
public class CreateCourier {
    private String login;
    private String password;
    private String firstName;

    //Геттеры,сеттеры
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    //
    //Конструкторы
    public CreateCourier(){} //для Gson

    /**
     *
     * @param login Логин
     * @param password Пароль
     * @param firstName Имя
     */
    public CreateCourier(String login, String password, String firstName) {
        this.login = login;
        this.password = password;
        this.firstName = firstName;
    }
    //
}

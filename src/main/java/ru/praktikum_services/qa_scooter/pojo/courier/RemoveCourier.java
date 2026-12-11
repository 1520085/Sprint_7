package ru.praktikum_services.qa_scooter.pojo.courier;
//Класс удаления курьера
public class RemoveCourier {
    //Поля
    private int id;
    //

    //Геттеры, сеттеры
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    //

    //Конструкторы
    public RemoveCourier() {}
    public RemoveCourier(int id) {
        this.id = id;
    }
    //
}

package ru.praktikum_services.qa_scooter.pojo.order;
//Класс создания заказа
//Импорты
import java.util.List;
//
public class CreateOrder {
    //Поля
    private String firstName;    //Имя заказчика, записывается в поле firstName таблицы Orders
    private String lastName;     //Фамилия заказчика, записывается в поле lastName таблицы Orders
    private String adress;       //Адрес заказчика, записывается в поле adress таблицы Orders
    private String phone;        //Телефон заказчика, записывается в поле phone таблицы Orders
    private String deliveryDate; //Дата доставки, записывается в поле deliveryDate таблицы Orders
    private String comment;      //Комментарий от заказчика, записывается в поле comment таблицы Orders
    private int metroStation;    //Ближайшая к заказчику станция метро, записывается в поле metroStation таблицы Orders
    private int rentTime;        //Количество дней аренды, записывается в поле rentTime таблицы Orders
    private List<String> color;  //Предпочитаемые цвета, записываются в поле color таблицы Orders
    //
    //Геттеры, сеттеры
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getMetroStation() {
        return metroStation;
    }

    public void setMetroStation(int metroStation) {
        this.metroStation = metroStation;
    }

    public int getRentTime() {
        return rentTime;
    }

    public void setRentTime(int rentTime) {
        this.rentTime = rentTime;
    }

    public List<String> getColor() {
        return color;
    }

    public void setColor(List<String> color) {
        this.color = color;
    }
    //

    //Конструкторы
    public CreateOrder(){} //Для gson
    /**
     *
     * @param firstName Имя
     * @param lastName Фамилия
     * @param adress Адрес
     * @param phone Телефон
     * @param deliveryDate Дата доставки
     * @param comment Комментарий заказчика
     * @param metroStation Ближайшая станция Метро
     * @param rentTime Количество дней аренды
     * @param color Предпочтительный цвет (BLACK или GREY)
     */
    public CreateOrder(
            String firstName,
            String lastName,
            String adress,
            String phone,
            String deliveryDate,
            String comment,
            int metroStation,
            int rentTime,
            List<String> color) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.adress = adress;
        this.phone = phone;
        this.deliveryDate = deliveryDate;
        this.comment = comment;
        this.metroStation = metroStation;
        this.rentTime = rentTime;
        this.color = color;
    }
    //
}

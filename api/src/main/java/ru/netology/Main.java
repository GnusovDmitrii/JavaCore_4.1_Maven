package ru.netology;

public class Main {

    public static void main(String[] args) {
        ru.netology.service.MyService myService = new ru.netology.service.MyService();
        System.out.println(myService.getMyEntity());
        System.out.println(myService.setMyEntity(new ru.netology.db.MyEntity("second")));
        System.out.println(myService.getMyEntity());
    }
}
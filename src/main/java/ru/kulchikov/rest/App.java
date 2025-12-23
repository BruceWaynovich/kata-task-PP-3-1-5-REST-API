package ru.kulchikov.rest;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.kulchikov.rest.configuration.MyConfig;
import ru.kulchikov.rest.entity.User;


public class App {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(MyConfig.class);
        Communication communication = context.getBean("communication", Communication.class);

        try {
            // Получаем всех пользователей
            System.out.println(communication.getAllUsers());

            // Добавляем нового пользователя//
            User newUser = new User();
            newUser.setId(3L);
            newUser.setName("James");
            newUser.setLastName("Brown");
            newUser.setAge((byte) 25);
            System.out.println(newUser);
            String firstResult = communication.saveUser(newUser);
            System.out.println(firstResult);

            // Обновляем пользователя
            newUser.setName("Thomas");
            newUser.setLastName("Shelby");
            String secondResult = communication.updateUser(newUser);
            System.out.println(secondResult);

            // Удаляем пользователя
            String thirdResult = communication.deleteUser(3L);
            System.out.println(thirdResult);
            System.out.println(firstResult + secondResult + thirdResult);

        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        } finally {
            context.close();
        }
    }
}



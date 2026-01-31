package app;

public class Main {

    public static void main(String[] args) {

        UserManager manager = new UserManager();

        User u1 = new User("Kenji", "kenji@mail.com", "Admin");
        User u2 = new User("Era", "hqnters@mail.com", "User");

        manager.addUser(u1);
        manager.addUser(u2);

        System.out.println("После добавления:");
        manager.printUsers();

        manager.updateUser("hqnters@mail.com", "Erazamat", "Admin");

        System.out.println("\nПосле обновления:");
        manager.printUsers();

        manager.removeUser("kenji@mail.com");

        System.out.println("\nПосле удаления:");
        manager.printUsers();
    }
}

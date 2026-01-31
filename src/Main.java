import java.util.List;
import java.util.ArrayList;

class User {
    String name;
    String email;
    String role;
    public User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getRole() {
        return role;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setRole(String role) {
        this.role = role;
    }
}

class UserManager {
    List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }
    public void removeUser(User user) {
        users.remove(user);
    }
    public void updateUser(User user, String name, String role) {
        user.setName(name);
        user.setRole(role);
    }
    public void info() {
        for (User user : users) {
            System.out.println(user.getName() + " " + user.getEmail() + " " + user.getRole());
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();
        User dilshut = new User("дильшут", "sembaew2014@gmail.com", "админ");
        User demid = new User("димдемидыч", "takingover@gmail.com", "юзер");
        User epstein = new User("эпштейн", "files@gmail.com", "засекречено");

        manager.addUser(dilshut);
        manager.addUser(demid);
        manager.addUser(epstein);
        manager.info();

        manager.updateUser(demid, "демид", "админ");
        manager.info();

        manager.removeUser(epstein);
        manager.info();
    }
}
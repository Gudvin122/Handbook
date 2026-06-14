import java.util.List;

public class Main {
    public static void main(String[] args) {
        Address addressOne = new Address("Москва", "Ленина",
                "20");
        User one = new User("Иванов Иван", addressOne);
        System.out.println(one);

        addressOne.setCity("Ижевск");
        System.out.println(one.getAddress());

    }
}

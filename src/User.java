import java.util.List;

public final class User {
    private final String userName;
    private final Address address;

    public User(String userName, Address address) {
        this.userName = userName;
        this.address = new Address(address.getCity(), address.getStreet(), address.getHome());
    }

    public Address getAddress() {
        return new Address(address.getCity(), address.getStreet(), address.getHome());
    }

    public String getUserName() {
        return userName;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Абонент: ").append(getUserName()).append(System.lineSeparator())
                .append("Домашний адрес").append(System.lineSeparator())
                .append(getAddress());
        return stringBuilder.toString();
    }
}

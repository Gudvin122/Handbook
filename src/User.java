import java.util.List;
import java.util.Objects;

public final class User {
    private final String userName;
    private final Address address;

    public User(String userName, Address address) {
        this.userName = userName;
        this.address = Objects.requireNonNull(address,
                "address must not be null").clone();

    }

    public Address getAddress() {
        return address.clone();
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

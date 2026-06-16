public class Address implements Cloneable{
    private String city;
    private String street;
    private String home;

    public Address(String city, String street, String home) {
        this.city = city;
        this.street = street;
        this.home = home;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getHome() {
        return home;
    }

    public void setHome(String home) {
        this.home = home;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public Address clone(){
        try{
            return (Address) super.clone();
        }catch (CloneNotSupportedException e){
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Город: ").append(getCity()).append(System.lineSeparator())
                .append("Улица: ").append(getStreet()).append(System.lineSeparator())
                .append("Дом: ").append(getHome()).append(System.lineSeparator());
        return stringBuilder.toString();
    }
}

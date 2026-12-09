public class Manufacturer {
    private String name;
    private String country;

    Manufacturer(String name, String country) {
        this.name = name;
        this.country = country;
    }

    String getName() { return name; }
    String getCountry() { return country; }

    void setName(String name) { this.name = name; }
    void setCountry(String country) { this.country = country; }

    Manufacturer copy() {
        return new Manufacturer(name, country);
    }

    @Override
    public String toString() {
        return name + " (" + country + ")";
    }
}

class TrainingProvider {
    private String name;
    private String city;
    private String contact;

    public TrainingProvider(String name, String city, String contact) {
        this.name = name;
        this.city = city;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getContact() {
        return contact;
    }
}
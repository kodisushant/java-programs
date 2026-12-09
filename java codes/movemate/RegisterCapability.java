class RegisterCapability implements Capability {
    private final Offering offering;

    public RegisterCapability(Offering offering) {
        this.offering = offering;
    }

    @Override
    public void execute() {
        System.out.println("registering for " + offering.getTitle());
    }
}
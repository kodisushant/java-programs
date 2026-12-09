class CancelCapability implements Capability {
    private final Offering offering;
    public CancelCapability(Offering offering) {
        this.offering = offering;
    }

    @Override
    public void execute() {
        System.out.println("canceling " + offering.getTitle());
    }
}


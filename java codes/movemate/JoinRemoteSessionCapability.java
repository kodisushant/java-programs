class JoinRemoteSessionCapability implements Capability {
    private final Offering offering;
    public JoinRemoteSessionCapability(Offering offering) {
        this.offering = offering;
    }
    @Override
    public void execute() {
        System.out.println("joining " + offering.getTitle() + " remote session");
    }
}



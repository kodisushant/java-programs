interface Expirable {
    boolean isExpired();
    String getExpirationDate();
    void checkExpiration();
}
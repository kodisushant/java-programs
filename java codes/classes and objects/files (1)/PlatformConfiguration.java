// final class: cannot be subclassed (Requirement 3)
public final class PlatformConfiguration {
    private String platformName;
    private String supportEmail;
    private int maxLoginAttempts;
    private double defaultQuizPassPercentage;

    public PlatformConfiguration(String platformName, String supportEmail,
                                  int maxLoginAttempts, double defaultQuizPassPercentage) {
        this.platformName = platformName;
        this.supportEmail = supportEmail;
        this.maxLoginAttempts = maxLoginAttempts;
        this.defaultQuizPassPercentage = defaultQuizPassPercentage;
    }

    public String getPlatformName() {
        return platformName;
    }

    public String getSupportEmail() {
        return supportEmail;
    }

    public int getMaxLoginAttempts() {
        return maxLoginAttempts;
    }

    public double getDefaultQuizPassPercentage() {
        return defaultQuizPassPercentage;
    }

    @Override
    public String toString() {
        return "PlatformConfiguration [Name=" + platformName + ", SupportEmail=" + supportEmail
                + ", MaxLoginAttempts=" + maxLoginAttempts + ", DefaultPassPercentage="
                + defaultQuizPassPercentage + "%]";
    }
}

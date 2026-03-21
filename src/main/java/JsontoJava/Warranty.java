package JsontoJava;

public class Warranty {

    private String period;
    private String provider;

    public Warranty() {}

    public Warranty(String period, String provider) {
        this.period = period;
        this.provider = provider;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }
}

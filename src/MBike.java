public class MBike extends Bike implements MountainParts {
    private String suspension;
    private String type;

    public MBike() {
        super();
        this.suspension = "Front";
        this.type = "Downhill";
    }

    public MBike(String handleBars, String tyres, String seatType, String suspencion, String type) {
        super(handleBars, tyres, seatType);
        this.suspension = suspencion;
        this.type = type;
    }

    public String getSuspension() {
        return suspension;
    }

    public void setSuspension(String newValue) {
        this.suspension = newValue;
    }

    public String getType() {
        return type;
    }

    public void setType(String newValue) {
        this.type = newValue;
    }
    @Override
    public String toString() {
        return "Mountain Bike{" +
                "manufacturer='" + MANUFACTURER + '\'' +
                ", handleBars='" + getHandleBars() + '\'' +
                ", tyres='" + getTyres() + '\'' +
                ", seatType='" + getSeatType() + '\'' +
                ", suspension='" + suspension + '\'' +
                ", type='" + type + '\'' +
                ", terrain='" + TERRAIN + '\'' +
                '}';
    }

}


public class Bike implements BikeParts {
    private String handleBars;
    private String tyres;
    private String seatType;

    public Bike(String handleBars, String tyres, String seatType) {
        this.handleBars = handleBars;
        this.tyres = tyres;
        this.seatType = seatType;
    }

    public Bike() {
        this.handleBars = "Standard";
        this.tyres = "Standard";
        this.seatType = "Standard";
    }

    // Реализация методов BikeParts
    public String getHandleBars() {
        return handleBars;
    }

    public void setHandleBars(String newValue) {
        this.handleBars = newValue;
    }

    public String getTyres() {
        return tyres;
    }

    public void setTyres(String newValue) {
        this.tyres = newValue;
    }

    public String getSeatType() {
        return seatType;
    }

    public void setSeatType(String newValue) {
        this.seatType = newValue;
    }
    @Override
    public String toString() {
        return "Bike{" +
                "manufacturer='" + MANUFACTURER + '\'' +
                ", handleBars='" + handleBars + '\'' +
                ", tyres='" + tyres + '\'' +
                ", seatType='" + seatType + '\'' +
                '}';
    }
}
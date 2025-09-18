public class RBike extends Bike implements RoadParts {
    private String tyreWidth;
    private String postHeight;

    public RBike() {
        super();
        this.postHeight = "22";
        this.tyreWidth = "23mm";
    }

    public RBike(String handleBars, String tyres, String seatType, String tyreWidth, String postHeight) {
        super(handleBars, tyres, seatType);
        this.tyreWidth = tyreWidth;
        this.postHeight = postHeight;

    }

    public String getTyreWidth() {
        return tyreWidth;
    }

    public void setTyreWidth(String newValue) {
        this.tyreWidth = newValue;
    }

    public String getPostHeight() {
        return postHeight;
    }

    public void setPostHeight(String newValue) {
        this.postHeight = newValue;
    }

    public String toString() {
        return "Road Bike{" +
                "manufacturer='" + MANUFACTURER + '\'' +
                ", handleBars='" + getHandleBars() + '\'' +
                ", tyres='" + getTyres() + '\'' +
                ", seatType='" + getSeatType() + '\'' +
                ", postHeight='" + postHeight + '\'' +
                ", tyreWidth='" + tyreWidth + '\'' +
                ", terrain='" + TERRAIN + '\'' +
                '}';
    }

}

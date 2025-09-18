public class Driver {
    public static void main(String[] args) {
        Bike bike = new Bike();
        MBike mbike = new MBike();
        RBike rbike = new RBike();

        bike.setHandleBars("not a Standard");
        mbike.setSuspension("Full");
        rbike.setTyreWidth("25mm");

        System.out.println(bike.toString());
        System.out.println(mbike.toString());
        System.out.println(rbike.toString());
    }
}

public class Main {
    public static void main(String[] args) {
        KiaPicanto VibrantMT = new VibrantMT();

        System.out.println(VibrantMT.getDescription() + " $" + VibrantMT.costo());

        KiaPicanto zenithMT = new ZenithMT();
        zenithMT = new StartButton(zenithMT);
        zenithMT = new ParkSensor(zenithMT);
        zenithMT = new CargoMesh(zenithMT);

        System.out.println(zenithMT.getDescription() + " $" + zenithMT.costo());

        KiaPicanto gtline = new GTlineAT();
        gtline = new BlackAlluminumRin14(gtline);
        gtline = new Alarm(gtline);
        gtline = new BikeRackx2(gtline);
        gtline = new CargoMesh(gtline);
        gtline = new DragShot(gtline);
        gtline = new Starlock(gtline);
        gtline = new StartButton(gtline);
        
        System.out.println(gtline.getDescription() + " $" + gtline.costo());
    }
}

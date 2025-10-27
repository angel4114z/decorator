public class ParkSensor extends CarDecorator{

    public ParkSensor(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con sesor de parqueo";
    }

    @Override
    public long costo() {
        return 150000 + this.kiaPicanto.costo();
    }
}

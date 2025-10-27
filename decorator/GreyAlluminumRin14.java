public class GreyAlluminumRin14 extends CarDecorator{

    public GreyAlluminumRin14(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con rueda en aluminio de 14 pulgadas gris";
    }

    @Override
    public long costo() {
        return 500000 + this.kiaPicanto.costo();
    }
}

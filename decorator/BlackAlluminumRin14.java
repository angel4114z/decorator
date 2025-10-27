public class BlackAlluminumRin14 extends CarDecorator{

    public BlackAlluminumRin14(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con rueda en aluminio de 14 pulgadas negra";
    }

    @Override
    public long costo() {
        return 500000 + this.kiaPicanto.costo();
    }
}

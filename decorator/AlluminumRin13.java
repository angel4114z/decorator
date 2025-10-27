public class AlluminumRin13 extends CarDecorator{

    public AlluminumRin13(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con rines de 13 pulgadas en aluminio";
    }

    @Override
    public long costo() {
        return  305000 + this.kiaPicanto.costo();
    }
}

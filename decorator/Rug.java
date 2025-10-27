public class Rug extends CarDecorator{

    public Rug(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con tapete tres piezas adicional";
    }

    @Override
    public long costo() {
        return 92000 + this.kiaPicanto.costo();
    }
}

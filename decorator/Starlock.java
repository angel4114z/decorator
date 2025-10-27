public class Starlock extends CarDecorator{

    public Starlock(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con pernos de seguridad adicional";
    }

    @Override
    public long costo() {
        return  156100+ this.kiaPicanto.costo();
    }
}

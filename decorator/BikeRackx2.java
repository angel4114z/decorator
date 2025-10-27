public class BikeRackx2 extends CarDecorator{

    public BikeRackx2(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con portabicicletas de dos puestos";
    }

    @Override
    public long costo() {
        return  910000 + this.kiaPicanto.costo();
    }
}

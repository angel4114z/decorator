public class CargoMesh extends CarDecorator{

    public CargoMesh(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con malla de carga adicional";
    }

    @Override
    public long costo() {
        return 110000 + this.kiaPicanto.costo();
    }
}

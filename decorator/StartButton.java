public class StartButton extends CarDecorator{

    public StartButton(KiaPicanto kiaPicanto){
       super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con boton de arranque adicional";
    }

    @Override
    public long costo() {
        return 1500000 + this.kiaPicanto.costo();
    }
    
}

public class DragShot extends CarDecorator{

    public DragShot(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con tiro de arrastre";
    }

    @Override
    public long costo() {
        return 810000 + this.kiaPicanto.costo();
    }
}

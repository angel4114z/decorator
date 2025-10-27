public class Alarm extends CarDecorator{

    public Alarm(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    public String getDescription() {
        return this.kiaPicanto.getDescription() + ", con alarma y dos controles adicional";
    }

    @Override
    public long costo() {
        return  205000 + this.kiaPicanto.costo();
    }
}

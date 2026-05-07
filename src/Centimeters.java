public class Centimeters extends Length{
    public Centimeters (double value){
        super(value);
    }
    @Override
    public double toMeters(){
        return getValue() / 100;
    }
    @Override
    public double toCentimeters(){
        return getValue();
    }
    @Override
    public double toInches(){
        return getValue() / 2.54;
    }
}

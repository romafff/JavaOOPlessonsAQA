public class Meters extends Length {
    public Meters(double value){
        super(value);
    }
    @Override
    public double toMeters(){
        return getValue();
    }
    @Override
    public double toCentimeters(){
        return getValue() * 100;
    }
    @Override
    public double toInches(){
        return getValue() * 39.37;
    }

}

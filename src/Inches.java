public class Inches extends Length {
    public Inches (double value){
        super(value);
    }
    @Override
    public double toMeters(){
        return getValue() / 39.37;
    }
    @Override
    public double toCentimeters(){
        return getValue() * 2.54;
    }
    @Override
    public double toInches(){
        return getValue();
    }
}

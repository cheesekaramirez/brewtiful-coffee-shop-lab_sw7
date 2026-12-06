public class Sugar extends CoffeeDecorator{
    public Sugar(Coffee wrappedCoffee){
        super(wrappedCoffee);
    }
    
    @Override
    public String getDescription() {
        return super.getDescription()+", Sugar";
    }

    @Override
    public double getCost() {
        return super.getCost()+10;
    }

}
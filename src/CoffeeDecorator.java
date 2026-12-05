public abstract class CoffeeDecorator implements Coffee{
	private Coffee decoratedCoffee;
	public CoffeeDecorator(Coffee decoratedCoffee){
		this.decoratedCoffee = decoratedCoffee;
		}
}
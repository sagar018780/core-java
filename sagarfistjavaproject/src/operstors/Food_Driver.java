package operstors;


public class Food_Driver {
	public static void main(String[] args) {
		Food_Driver pizza = new PizzaOrder();
		Food_Driver burger = new BurgerOrder();
		Food_Driver biryani = new BiryaniOrder();
		
		System.out.println(" --pizza order --");
		((PizzaOrder) pizza).calCulatebill();
		((PizzaOrder) pizza).prepareorder();
		System.out.println(" --burger order --");
	}
}
    abstract class FoodOrder extends Food_Driver{

	abstract void calCulatebill();

	abstract void prepareorder();
	}

	 class PizzaOrder extends FoodOrder {

		void calCulatebill() {
			int price = 120;
			int quantity = 2;
			int total = price * quantity;
			System.out.println("total bill:" + total);

		}

		void prepareorder() {
			System.out.println("preparing pizza");
		}
	}

	 class BurgerOrder extends FoodOrder {

		@Override
		void calCulatebill() {
			int price = 100;
			int quantity = 2;
			int total = price * quantity;
			System.out.println(" total Burger bill :" + total);

		}

		@Override
		void prepareorder() {
			System.out.println("preparing burger");

		}

	}

	class BiryaniOrder extends FoodOrder {

		@Override
		void calCulatebill() {
			int price = 200;
			int quanity = 2;
			int total = price * quanity;
			System.out.println("total biryani bill :" + total);

		}

		@Override
		void prepareorder() {
			System.out.println("preparing biryani");

		}

	}

	



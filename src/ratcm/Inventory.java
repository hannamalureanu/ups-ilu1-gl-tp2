package ratcm;

public class Inventory {


	private static final int MAX_DOSE = 15;
	private int coffee = MAX_DOSE;
	private int milk = MAX_DOSE;
	private int sugar = MAX_DOSE;
	private int chocolate = MAX_DOSE;

	/**
	 * Creates a coffee maker inventory object and
	 * fills each item in the inventory with 15 units.
	 */

	/**
	 * Returns the current number of chocolate units in
	 * the inventory.
	 * @return int
	 */
	public int getChocolate() {
		return chocolate;
	}

	/**
	 * Sets the number of chocolate units in the inventory
	 * to the specified amount.
	 * @param chocolate
	 */

	/**
	 * Add the number of chocolate units in the inventory
	 * to the current amount of chocolate units.
	 * @param chocolate
	 * @return true if the amount is changed; false otherwise
	 */
	public boolean addChocolate(int amtChocolate) {
        if (amtChocolate < 0) {
            return false;
        }
        chocolate = Math.min(MAX_DOSE, chocolate + amtChocolate);
        return true;
    }

	/**
	 * Returns the current number of coffee units in
	 * the inventory.
	 * @return int
	 */
	public int getCoffee() {
		return coffee;
	}

	/**
	 * Sets the number of coffee units in the inventory
	 * to the specified amount.
	 * @param coffee
	 */
	
	/**
	 * Add the number of coffee units in the inventory
	 * to the current amount of coffee units.
	 * @param coffee
	 * @return true if the amount is changed; false otherwise
	 */
	public boolean addCoffee(int amtCoffee) {
        if (amtCoffee < 0) {
            return false;
        }
        coffee = Math.min(MAX_DOSE, coffee + amtCoffee);
        return true;
    }

	/**
	 * Returns the current number of milk units in
	 * the inventory.
	 * @return int
	 */
	public int getMilk() {
		return milk;
	}

	/**
	 * Sets the number of milk units in the inventory
	 * to the specified amount.
	 * @param milk
	 */

	/**
	 * Add the number of milk units in the inventory
	 * to the current amount of milk units.
	 * @param milk
	 * @return true if the amount is changed; false otherwise
	 */
	public boolean addMilk(int amtMilk) {
        if (amtMilk < 0) {
            return false;
        }
        milk = Math.min(MAX_DOSE, milk + amtMilk);
        return true;
    }

	/**
	 * Returns the current number of sugar units in
	 * the inventory.
	 * @return int
	 */
	public int getSugar() {
		return sugar;
	}

	/**
	 * Sets the number of sugar units in the inventory
	 * to the specified amount.
	 * @param sugar
	 */

	/**
	 * Add the number of sugar units in the inventory
	 * to the current amount of sugar units.
	 * @param sugar
	 * @return true if the amount is changed; false otherwise
	 */
	public boolean addSugar(int amtSugar) {
        if (amtSugar < 0) {
            return false;
        }
        sugar = Math.min(MAX_DOSE, sugar + amtSugar);
        return true;
    }

	/**
	 * Returns true if there are enough ingredients to make
	 * the beverage.
	 * @param r
	 * @return boolean
	 */
	public boolean enoughIngredients(Recipe r) {
		boolean isEnough = true;
		if(this.coffee < r.getAmtCoffee()) {
			isEnough = false;
		}
		if(this.milk < r.getAmtMilk()) {
			isEnough = false;
		}
		if(this.sugar < r.getAmtSugar()) {
			isEnough = false;
		}
		if(this.chocolate < r.getAmtChocolate()) {
			isEnough = false;
		}
		return isEnough;
	}

	/**
	 * Removes the ingredients used to make the specified
	 * recipe.  Assumes that the user has checked that there
	 * are enough ingredients to make
	 * @param r
	 */
	public boolean useIngredients(Recipe r) {
		if (enoughIngredients(r)) {
			this.coffee -= r.getAmtCoffee();
			this.milk -= r.getAmtMilk();
			this.sugar -= r.getAmtSugar();
			this.chocolate -= r.getAmtChocolate();
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Returns a string describing the current contents
	 * of the inventory.
	 * @return String
	 */
	@Override
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("Coffee: ").append(coffee).append("\n");
		buf.append("Milk: ").append(milk).append("\n");
		buf.append("Sugar: ").append(sugar).append("\n");
		buf.append("Chocolate: ").append(chocolate).append("\n");
		return buf.toString();
	}
}

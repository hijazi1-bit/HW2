package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collectibles ;
	private int counter;

	public NaiveInventory() {
		collectibles = new Collectible[INITIAL_CAPACITY];
		counter = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if(counter==collectibles.length){
			Collectible []x = new Collectible[collectibles.length*2];
			for(int i=0; i<collectibles.length;i++){
				x[i]=collectibles[i];
			}
			collectibles = x;
		}
		collectibles[counter]=collectible;
		counter+=1;
	}

	@Override
	public float getTotalWeight() {
		float sum =0 ;
		for(int i=0; i<counter;i++){
			sum += collectibles[i].getWeight();
		}
		return sum;
	}

	@Override
	public int getCurrentCount() {
		
		return counter;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		
		return collectibles;
	}
}

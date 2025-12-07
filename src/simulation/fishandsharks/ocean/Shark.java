// ============================
// No modifiqueu aquesta classe
// ============================

package simulation.fishandsharks.ocean;

import java.awt.Point;

public class Shark extends Cell {

	// The energy received by sharks each time they eat a fish.
	static final int D_FISH_ENERGY = 2;

	private int lifeIndex = 2;

	public Shark(int randomSeed) {
		super(randomSeed);
	}

	// Implements shark simulation rules
	@Override
	protected void internalUpdate(Ocean o, int x, int y, int generation,
			int fishCycle, int sharkCycle) {
		Point[] fishNeighbors;
		Point[] freeNeighbors;

		// Rule 1:
		// A shark eats all fishes in neighborhood
		fishNeighbors = o.getFishNeighbours(x, y);
		for (Point fish : fishNeighbors)
			if (o.getField(fish.x, fish.y) instanceof Fish) {
				lifeIndex += D_FISH_ENERGY;
				o.setField(fish.x, fish.y, null);
				o.setField(x, y, null);
				x = fish.x;
				y = fish.y;
				o.setField(x, y, this);
				break;
			}

		// Rule 2:
		// If the shark eats nothing it moves to a free cell
		freeNeighbors = o.getFreeNeighbours(x, y);
		if (fishNeighbors.length < 1 && freeNeighbors.length > 0) {
			// Get the new cell
			Point newCell = getRandomly(freeNeighbors);

			// Move this object to the new position
			o.setField(x, y, null);
			x = newCell.x;
			y = newCell.y;
			o.setField(x, y, this);
		}

		// Rule 3:
		// On a neighbor field which is empty a new shark is born after
		// regeneration
		freeNeighbors = o.getFreeNeighbours(x, y);
		if (freeNeighbors.length > 0 && generation % sharkCycle == 0) {
			// Get the new cell
			Point newCell = getRandomly(freeNeighbors);

			// Create the new shark
			Shark newShark = new Shark(randomSeed);
			newShark.time = super.time + 1;
			o.setField(newCell.x, newCell.y, newShark);

			// Create a children consume energy
			lifeIndex--;
		}

		// Rule 4:
		// A shark dies if he has nothing to eat two times
		if (fishNeighbors.length < 1)
			lifeIndex--;
		if (lifeIndex < 1) {
			// Remove this shark
			o.setField(x, y, null);
		}
	}

	@Override
	public String toString() {
		return lifeIndex >= 2 ? "S" : (lifeIndex == 1 ? "s" : "-");
	}

	@Override
	public CellType getType() {
		return CellType.SHARK;
	}

}

// ============================
// No modifiqueu aquesta classe
// ============================

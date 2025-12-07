// ============================
// No modifiqueu aquesta classe
// ============================

package simulation.fishandsharks.ocean;

import java.awt.Point;

public class Fish extends Cell {

	public Fish(int randomSeed) {
		super(randomSeed);
	}

	// Implements fish simulation rules
	@Override
	protected void internalUpdate(Ocean o, int x, int y, int generation,
			int fishCycle, int sharkCycle) {
		Point[] freeNeighbors;

		// Rule 1:
		// A fish moves randomly to a neighbor field if it's free and
		// he has regenerated from the last time
		freeNeighbors = o.getFreeNeighbours(x, y);
		if (freeNeighbors.length > 0) {
			// Get the new cell
			Point newCell = getRandomly(freeNeighbors);

			// Move this object to the new position
			o.setField(x, y, null);
			x = newCell.x;
			y = newCell.y;
			o.setField(x, y, this);
		}

		// Rule 2:
		// On a neighbor field which is empty a new fish is born
		freeNeighbors = o.getFreeNeighbours(x, y);
		if (freeNeighbors.length > 0 && generation % fishCycle == 0) {
			// Get the new cell
			Point newCell = getRandomly(freeNeighbors);

			// Create the new fish
			Fish newFish = new Fish(randomSeed);
			newFish.time = super.time + 1;
			o.setField(newCell.x, newCell.y, newFish);
		}
	}

	@Override
	public String toString() {
		return "f";
	}

	@Override
	public CellType getType() {
		return CellType.FISH;
	}

}

// ============================
// No modifiqueu aquesta classe
// ============================

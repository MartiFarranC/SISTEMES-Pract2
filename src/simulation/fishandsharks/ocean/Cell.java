// ============================
// No modifiqueu aquesta classe
// ============================

package simulation.fishandsharks.ocean;

import java.util.Arrays;

public abstract class Cell {

	protected int time;
	protected int age;
	protected final int randomSeed;

	protected Cell(int randomSeed) {
		time = 0;
		age = 0;
		this.randomSeed = randomSeed;
	}

	public void update(Ocean o, int x, int y, int generation,
			int fishCycle, int sharkCycle) {
		internalUpdate(o, x, y, generation, fishCycle, sharkCycle);
		time++;
		age++;
	}

	public void setGeneration(int time) {
		this.time = time;
	}

	public boolean isPending(int generation) {
		return generation == time;
	}

	public int getAge() {
		return age;
	}

	protected <T> T getRandomly(T[] arr) {
		int arrHash = Arrays.hashCode(arr) + randomSeed;
		int randomInt = (arrHash * 9301 + 49297) % 233280;
		return arr[Math.abs(randomInt) % arr.length];
	}

	protected abstract void internalUpdate(Ocean o, int x, int y,
			int generation, int fishCycle, int sharkCycle);

	public abstract CellType getType();
}

// ============================
// No modifiqueu aquesta classe
// ============================

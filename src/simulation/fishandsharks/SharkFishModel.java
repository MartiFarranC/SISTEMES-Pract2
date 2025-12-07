/*
 * Copyright 2013 maxstrauch
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package simulation.fishandsharks;

import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

import simulation.fishandsharks.ocean.Cell;
import simulation.fishandsharks.ocean.CellType;
import simulation.fishandsharks.ocean.Fish;
import simulation.fishandsharks.ocean.Ocean;
import simulation.fishandsharks.ocean.Shark;

public class SharkFishModel {

	private final int randomSeed;
	private boolean verbosePrint = false;

	// Mapa del Oceano
	private Ocean ocean;

	// Simulation time = generation number.
	private int generation;

	// Simulation Statistcs.
	private int fishCnt;
	private int sharkCnt;
	private int emptyCnt;

	// Duración de ciclo de reproducción de los peces y tiburones
	private int fishRebornCycle;
	private int sharkRebornCycle;

	private Map<Integer, int[]> ageDistribution;

	public SharkFishModel(int width, int height, int seed, int numThreads) {
		ocean = new Ocean(width, height, seed);
		this.randomSeed = seed;
		generation = fishCnt = sharkCnt = 0;
		emptyCnt = width * height;

		fishRebornCycle = 2;
		sharkRebornCycle = 3;

		ageDistribution = new TreeMap<>();
	}

	public void enableVerbosePrint() {
		this.verbosePrint = true;
	}

	public int getGeneration() {
		return generation;
	}

	public int getFishCount() {
		return fishCnt;
	}

	public int getSharkCount() {
		return sharkCnt;
	}

	public int getEmptyCount() {
		return emptyCnt;
	}

	public int getWidth() {
		return ocean.getWidth();
	}

	public int getHeight() {
		return ocean.getHeight();
	}

	public void place(int x, int y, CellType c) {
		ocean.setField(x, y, getNewCellInstance(c));
	}

	public Map<Integer, int[]> getAgeDistribution() {
		return ageDistribution;
	}

	public void notifyRecycleChanged(int fishCycle, int sharkCycle) {
		this.fishRebornCycle = fishCycle;
		this.sharkRebornCycle = sharkCycle;
	}

	public void fillOceanRandomly(double fishes, double sharks) {
		Random r = new Random(randomSeed);
		int w = ocean.getWidth();
		int h = ocean.getHeight();

		// Create random fishes
		for (int i = 0; i < Math.round(w * h * fishes); i++)
			ocean.setField(r.nextInt(w), r.nextInt(h), getNewCellInstance(CellType.FISH));

		// Create random sharks
		for (int i = 0; i < Math.round(w * h * sharks); i++)
			ocean.setField(r.nextInt(w), r.nextInt(h), getNewCellInstance(CellType.SHARK));
	}

	public CellType getField(int x, int y) {
		Cell c = ocean.getField(x, y);
		if (c == null)
			return null;
		return c.getType();
	}

	private Cell getNewCellInstance(CellType newType) {
		if (newType == null) {
			return null;
		}
		Cell c = switch (newType) {
			case FISH -> new Fish(randomSeed);
			case SHARK -> new Shark(randomSeed);
		};
		c.setGeneration(generation);
		return c;
	}

	public void step() {
		long start = System.nanoTime();

		// Simular comportamiento de todas las celdas no nulas del mapa/oceano.
		for (int y = 0; y < ocean.getHeight(); y++) {
			for (int x = 0; x < ocean.getWidth(); x++) {
				// Get ocean cell
				Cell c = ocean.getField(x, y);
				if (c != null && c.isPending(generation))
					c.update(ocean, x, y, generation,
							fishRebornCycle, sharkRebornCycle);
			}
		}

		// Update Statistics
		emptyCnt = fishCnt = sharkCnt = 0;
		ageDistribution.clear();

		for (int y = 0; y < ocean.getHeight(); y++) {
			for (int x = 0; x < ocean.getWidth(); x++) {

				Cell c = ocean.getField(x, y);

				if (c == null)
					emptyCnt++;
				else if (c instanceof Fish)
					fishCnt++;
				else if (c instanceof Shark)
					sharkCnt++;

				if (c != null) {
					int[] spAge = ageDistribution.get(c.getAge());

					if (spAge == null)
						spAge = new int[2];

					if (c instanceof Fish)
						spAge[0]++;
					else
						spAge[1]++;

					ageDistribution.put(c.getAge(), spAge);

				}

			}
		}

		generation++;

		if (verbosePrint) {
			long elapsed = System.nanoTime() - start;
			System.out.println("Step: " + elapsed + " ns = " + (elapsed * 1e-9));
		}
	}

	@Override
	public String toString() {
		return ocean.toString();
	}

}

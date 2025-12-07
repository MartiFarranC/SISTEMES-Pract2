// ============================
// No modifiqueu aquesta classe
// ============================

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
package simulation.fishandsharks.ocean;

import java.awt.Point;
import java.util.Arrays;

public class Ocean {

	private final int randomSeed;

	public static final Point[] NEIGHBOUR_MASK = {
			new Point(0, -1), new Point(1, 0), new Point(0, 1), new Point(-1, 0)
	};

	// Ocean/map cell matrix
	private Cell[][] ocean;
	private int width;
	private int height;

	public Ocean(int width, int height, int seed) {
		if (width < 1 || height < 1)
			throw new IllegalArgumentException();

		this.ocean = new Cell[height][width];
		this.width = width;
		this.height = height;
		this.randomSeed = seed;

		for (int j = 0; j < ocean.length; j++) {
			for (int i = 0; i < ocean[j].length; i++) {
				ocean[j][i] = null;
			}
		}
	}

	public void setField(int x, int y, Cell value) {
		ocean[(height + (y % height)) % height][(width + (x % width)) % width] = value;
	}

	public Cell getField(int x, int y) {
		return ocean[(height + (y % height)) % height][(width + (x % width)) % width];
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	@Override
	public String toString() {
		StringBuilder buf = new StringBuilder();

		for (int j = 0; j < ocean.length; j++) {
			for (int i = 0; i < ocean[j].length; i++)
				buf.append(ocean[j][i] == null ? "." : ocean[j][i]);
			buf.append('\n');
		}

		return buf.toString();
	}

	// Obtain the free neighbour cells from x,y position.
	public Point[] getFreeNeighbours(int x, int y) {
		Point[] freeCells = {};
		Cell cell;

		for (int i = 0; i < NEIGHBOUR_MASK.length; i++) {
			Point mask = NEIGHBOUR_MASK[i];
			Point neighbourPos = new Point(x + mask.x, y + mask.y);
			checkPointBorders(neighbourPos);
			cell = getField(neighbourPos.x, neighbourPos.y);
			if (cell == null) {
				freeCells = Arrays.copyOf(freeCells, freeCells.length + 1);
				freeCells[freeCells.length - 1] = neighbourPos;
			}
			if (neighbourPos.x < 0 || neighbourPos.x >= getWidth() || neighbourPos.y < 0
					|| neighbourPos.y >= getHeight())
				System.err.println("Error coordenadas");
		}

		return freeCells;
	}

	// Obtain the shark occupied neighbour cells from x,y position.
	public Point[] getSharkNeighbours(int x, int y) {
		Point[] freeCells = {};
		Cell cell;

		for (int i = 0; i < NEIGHBOUR_MASK.length; i++) {
			Point mask = NEIGHBOUR_MASK[i];
			Point neighbourPos = new Point(x + mask.x, y + mask.y);
			checkPointBorders(neighbourPos);
			cell = getField(neighbourPos.x, neighbourPos.y);
			if (cell instanceof Shark) {
				freeCells = Arrays.copyOf(freeCells, freeCells.length + 1);
				freeCells[freeCells.length - 1] = neighbourPos;
			}
			if (neighbourPos.x < 0 || neighbourPos.x >= getWidth() || neighbourPos.y < 0
					|| neighbourPos.y >= getHeight())
				System.err.println("Error coordenadas");
		}

		return freeCells;
	}

	// Obtain the fish occupied neighbour cells from x,y position.
	public Point[] getFishNeighbours(int x, int y) {
		Point[] freeCells = {};
		Cell cell;

		for (int i = 0; i < NEIGHBOUR_MASK.length; i++) {
			Point mask = NEIGHBOUR_MASK[i];
			Point neighbourPos = new Point(x + mask.x, y + mask.y);
			checkPointBorders(neighbourPos);
			cell = getField(neighbourPos.x, neighbourPos.y);
			if (cell instanceof Fish) {
				freeCells = Arrays.copyOf(freeCells, freeCells.length + 1);
				freeCells[freeCells.length - 1] = neighbourPos;
			}
			if (neighbourPos.x < 0 || neighbourPos.x >= getWidth() || neighbourPos.y < 0
					|| neighbourPos.y >= getHeight())
				System.err.println("Error coordenadas");
		}

		return freeCells;
	}

	private void checkPointBorders(Point pos) {
		if (pos.x < 0)
			pos.x = getWidth() - 1;
		if (pos.x >= getWidth())
			pos.x = 0;
		if (pos.y < 0)
			pos.y = getHeight() - 1;
		if (pos.y >= getWidth())
			pos.y = 0;
	}

}

// ============================
// No modifiqueu aquesta classe
// ============================

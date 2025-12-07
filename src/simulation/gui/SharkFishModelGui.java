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
package simulation.gui;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Map;

import javax.swing.JComponent;

import simulation.fishandsharks.SharkFishModel;
import simulation.fishandsharks.ocean.CellType;

public class SharkFishModelGui extends JComponent implements MouseListener {

	private static final long serialVersionUID = 1L;

	private static final int BOX_SIZE = 10;

	private final int randomSeed;

	private SharkFishModel model;

	private int x0;
	private int y0;

	private CellType selectedType;

	public SharkFishModelGui(int width, int height, int seed, int numThreads) {
		this.randomSeed = seed;
		this.model = new SharkFishModel(width, height, randomSeed, numThreads);
		this.model.enableVerbosePrint();
		setPreferredSize(new Dimension(BOX_SIZE * width, BOX_SIZE * height));
		setMinimumSize(getPreferredSize());
		setMaximumSize(getPreferredSize());
		addMouseListener(this);
	}

	public int getGeneration() {
		return model.getGeneration();
	}

	public int getFishCount() {
		return model.getFishCount();
	}

	public int getSharkCount() {
		return model.getSharkCount();
	}

	public int getEmptyCount() {
		return model.getEmptyCount();
	}

	public Map<Integer, int[]> getAgeDistribution() {
		return model.getAgeDistribution();
	}

	public void notifyPlaceModeChanged(CellType type) {
		this.selectedType = type;
	}

	public void notifyRecycleChanged(int fishCycle, int sharkCycle) {
		model.notifyRecycleChanged(fishCycle, sharkCycle);
	}

	public void fillOceanRandomly(double fishes, double sharks) {
		model.fillOceanRandomly(fishes, sharks);
		repaint();
	}

	public void step() {
		model.step();
		repaint();
	}

	@Override
	public String toString() {
		return model.toString();
	}

	@Override
	public void paint(Graphics g) {
		// Set the base offset so that the ocean is displayed
		// in the middle of the view port
		x0 = (getWidth() - model.getWidth() * BOX_SIZE) / 2;
		y0 = (getHeight() - model.getHeight() * BOX_SIZE) / 2;
		x0 = x0 < 0 ? 0 : x0;
		y0 = y0 < 0 ? 0 : y0;

		// Paint the ocean
		g.setColor(CellColors.OCEAN_DARK);
		g.fillRect(0, 0, getWidth(), getHeight());

		// Paint all cells
		for (int y = 0; y < model.getHeight(); y++) {
			for (int x = 0; x < model.getWidth(); x++) {
				CellType c = model.getField(x, y);

				if (c == null) {
					// The empty cell
					g.setColor(CellColors.OCEAN_LIGHT);
					g.fillRect(x0 + x * BOX_SIZE + 2, y0 + y * BOX_SIZE + 2,
							BOX_SIZE - 4, BOX_SIZE - 4);
				} else {
					// A fish or a shark
					g.setColor(CellColors.getColorForCellType(c));

					if (c == CellType.SHARK)
						g.fillRect(x0 + x * BOX_SIZE + 1, y0 + y * BOX_SIZE + 1,
								BOX_SIZE - 2, BOX_SIZE - 2);
					else
						g.fillRect(x0 + x * BOX_SIZE + 2, y0 + y * BOX_SIZE + 2,
								BOX_SIZE - 4, BOX_SIZE - 4);
				}
			}
		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if (!isEnabled())
			return;

		// Get coordinates on field
		int x = (e.getX() - x0) / BOX_SIZE;
		int y = (e.getY() - y0) / BOX_SIZE;
		if (x < 0 || y < 0 || x >= model.getWidth() || y >= model.getHeight())
			return;

		// Place a new object and repaint
		model.place(x, y, selectedType);
		repaint();
	}

	@Override
	public void mousePressed(MouseEvent e) {
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}

}

// ============================
// No modifiqueu aquesta classe
// ============================

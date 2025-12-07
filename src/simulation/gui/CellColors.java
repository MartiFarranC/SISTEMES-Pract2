// ============================
// No modifiqueu aquesta classe
// ============================

package simulation.gui;

import java.awt.Color;

import simulation.fishandsharks.ocean.CellType;

public interface CellColors {

	public static final Color OCEAN_LIGHT = new Color(0xE5F9FF);
	public static final Color OCEAN_DARK = new Color(0xB3ECFF);
	public static final Color FISH = new Color(0x3BEB00);
	public static final Color SHARK = new Color(0xFF571F);

	public static Color getColorForCellType(CellType type) {
		if (type == null)
			return OCEAN_LIGHT;
		return switch (type) {
			case FISH -> FISH;
			case SHARK -> SHARK;
		};
	}
}

// ============================
// No modifiqueu aquesta classe
// ============================

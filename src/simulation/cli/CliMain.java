// ============================
// No modifiqueu aquesta classe
// ============================

package simulation.cli;

import simulation.fishandsharks.SharkFishModel;

public class CliMain {
	public static void main(String[] args) {
		Settings settings = getSettings(args);
		SharkFishModel model = new SharkFishModel(settings.width(), settings.height(), settings.randomSeed(),
				settings.numThreads());
		model.fillOceanRandomly(settings.fishProbability(), settings.sharkProbability());

		System.out.println("Running with settings: " + settings);
		System.out.println("Initial state:");
		System.out.println(model);
		long start = System.nanoTime();
		for (long step = 0; step < settings.steps(); step++) {
			model.step();
		}
		long end = System.nanoTime();
		System.out.println("After " + settings.steps() + " steps:");
		System.out.println(model);
		System.out.println("Total time: " + ((end - start) * 1e-9) + " s");
	}

	private static void printUsage() {
		System.out.println(
				"Usage: <width> <height> <steps> [numThreads] [randomSeed] [fishProbability] [sharkProbability]");
	}

	private static Settings getSettings(String[] args) {
		try {
			return Settings.parseArgs(args);
		} catch (Exception e) {
			System.err.println("Error: " + e.getMessage());
			printUsage();
			System.exit(1);
			throw new IllegalStateException("Unreachable code");
		}
	}

}

// ============================
// No modifiqueu aquesta classe
// ============================

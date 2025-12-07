// ============================
// No modifiqueu aquesta classe
// ============================

package simulation.cli;

public record Settings(
		int width,
		int height,
		long steps,
		int numThreads,
		int randomSeed,
		double fishProbability,
		double sharkProbability) {

	@Override
	public String toString() {
		return String.format(
				"Settings[width=%d, height=%d, steps=%d, numThreads=%d, randomSeed=%d, fishProbability=%.2f, sharkProbability=%.2f]",
				width, height, steps, numThreads, randomSeed, fishProbability, sharkProbability);
	}

	public static Settings parseArgs(String[] args) {
		if (args.length < 3 || args.length > 7) {
			throw new IllegalArgumentException("Invalid number of arguments.");
		}
		try {
			int width = Integer.parseInt(args[0]);
			int height = Integer.parseInt(args[1]);
			long steps = Long.parseLong(args[2]);
			int numThreads = args.length > 3 ? Integer.parseInt(args[3]) : 1;
			int randomSeed = args.length > 4 ? Integer.parseInt(args[4]) : (int) System.currentTimeMillis();
			double fishProb = args.length > 5 ? Double.parseDouble(args[5]) : 0.1;
			double sharkProb = args.length > 6 ? Double.parseDouble(args[6]) : 0.05;

			if (width <= 0 || height <= 0 || fishProb < 0 || fishProb > 1 || sharkProb < 0 || sharkProb > 1
					|| steps < 0) {
				throw new IllegalArgumentException("Invalid simulation parameters.");
			}

			return new Settings(width, height, steps, numThreads, randomSeed, fishProb, sharkProb);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid argument format: " + e.getMessage());
		}
	}
}

// ============================
// No modifiqueu aquesta classe
// ============================

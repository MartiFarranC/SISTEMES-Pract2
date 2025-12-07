# Pràctica 2 SCP

## Interfície gràfica (GUI)

1. Anar al fitxer [SimulationMain.java](src/simulation/gui/SimulationMain.java)
2. Fer click al botó "Run" del mètode `main`.


## Programa de proves (CLI)

#### Des de la terminal (Linux):

```sh
make                         # Compile the Java files
make run ARGS="50 50 200 4"  # Run the program with specified arguments
make clean                   # Clean the compiled files
```

#### Des de Visual Studio Code:

1. Anar al fitxer [CliMain.java](src/simulation/cli/CliMain.java)
2. Fer click al botó "Run" del mètode `main`.

#### Arguments:

```
<width> <height> <steps> [numThreads] [randomSeed] [fishProbability] [sharkProbability]
```

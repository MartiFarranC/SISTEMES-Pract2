# USAGE:
# make                      # Compile the Java files
# make run ARGS="-n 123"    # Run the program with specified arguments
# make clean                # Clean the compiled files

MAIN_CLASS = simulation.cli.CliMain

SRC_DIR = src
BIN_DIR = bin
LIB_DIR = lib
CLASSPATH = $(BIN_DIR):$(LIB_DIR)/*
CLASSES = $(shell find $(SRC_DIR) -name "*.java")
.PHONY: build clean run

build: $(BIN_DIR) $(CLASSES)
	javac -d $(BIN_DIR) -cp "$(CLASSPATH)" $(CLASSES)

$(BIN_DIR):
	mkdir -p $(BIN_DIR)

run:
	@java -cp "$(CLASSPATH)" $(MAIN_CLASS) $(ARGS)

clean:
	rm -rf $(BIN_DIR)

# You can ignore the targets below, they are used for automated testing

concat:
	@cat $(CLASSES)
	
prepare:
	@java -jar /static/formatter.jar -r $(CLASSES)

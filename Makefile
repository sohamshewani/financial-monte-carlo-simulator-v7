# Makefile for the financial-monte-carlo-simulator project

APP_NAME := financial-monte-carlo-simulator
APP_JAR := target/$(APP_NAME).jar

all: build

build: pom.xml
	@echo 'Building the project using Maven'
	mvn clean install

run: build
	java -jar $(APP_JAR)

integration-test: build
	mvn test

clean:
	@echo 'Cleaning the project'
	mvn clean

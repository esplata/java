start: prg01
	echo "END"

prg01: test.class Persona.class
	jar cfm prg01.jar Manifest.txt *.class
	echo "termine compilazione..."
	
test.class: test.java
	javac test.java

Persona.class: Persona.java
	javac Persona.java
	
clean:
	rm *.class
	rm *.jar
	

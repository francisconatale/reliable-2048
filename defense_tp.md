grammar fuzzer:
uv run --directory assignments/assignment-5/grammar-based python main.py

run jacoco:
mvn clean test-compile
mvn jacoco:prepare-agent surefire:test jacoco:report -Pmanual-tests

run pitest: 
mvn pitest:mutationCoverage -Pmanual-tests

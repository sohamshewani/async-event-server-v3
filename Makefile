clean:
	rm -rf target/
	find . -name '*.class' -delete
	find . -name '__pycache__' -exec rm -rf {} \;
	find . -name '*.pyc' -delete

build:
	python3 -m build

run-tests:
	python3 -m unittest discover -p '*Test.py'
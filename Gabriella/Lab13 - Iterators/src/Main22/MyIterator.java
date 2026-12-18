/*
 * MyIterator - Lab Practice 13: my own version of java.util.Iterator. It has the same four methods:
 * hasNext(), next(), remove() (optional, so by default it throws UnsupportedOperationException) and
 * forEachRemaining(). MyList provides one. No main() here: run IteratorPractice.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab13 - Iterators"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main22.IteratorPractice
 */
package Main22;

import java.util.function.Consumer;

public interface MyIterator<E> {
	// True if next() has another element to give.
	boolean hasNext();

	// The next element. Throws NoSuchElementException when there are none left.
	E next();

	// Removes the element the last next() returned. Optional: an iterator that can't remove keeps this default.
	default void remove() {
		throw new UnsupportedOperationException("remove");
	}

	// Runs the action on every element that is left, e.g. it.forEachRemaining(x -> System.out.println(x)).
	default void forEachRemaining(Consumer<? super E> action) {
		if (action == null) {
			throw new NullPointerException();
		}
		while (hasNext()) {
			action.accept(next());
		}
	}
}

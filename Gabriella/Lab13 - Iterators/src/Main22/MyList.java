/*
 * MyList - Lab Practice 13: a small array-backed list (add, get, size) that hands out a MyIterator.
 * The iterator works like Java's: next() throws NoSuchElementException at the end, remove() throws
 * IllegalStateException unless next() was just called, and changing the list some other way while
 * iterating throws ConcurrentModificationException ("fail-fast"). MyList is also Iterable, so a for-each
 * loop works on it. No main() here: run IteratorPractice.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab13 - Iterators"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main22.IteratorPractice
 */
package Main22;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyList<E> implements Iterable<E> {
	private Object[] data = new Object[4];
	private int size = 0;
	private int modCount = 0;                    // goes up on every change, so iterators can spot changes

	public void add(E value) {
		if (size == data.length) {
			Object[] bigger = new Object[data.length * 2];     // full: double the array
			System.arraycopy(data, 0, bigger, 0, size);
			data = bigger;
		}
		data[size++] = value;
		modCount++;
	}

	@SuppressWarnings("unchecked")
	public E get(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("index " + index + ", size " + size);
		}
		return (E) data[index];
	}

	public E removeAt(int index) {
		E old = get(index);
		System.arraycopy(data, index + 1, data, index, size - index - 1);   // shift the rest left
		data[--size] = null;
		modCount++;
		return old;
	}

	public int size() {
		return size;
	}

	// My iterator for this list.
	public MyIterator<E> myIterator() {
		return new Itr();
	}

	// For for-each loops: Java's Iterator, backed by my iterator.
	@Override
	public Iterator<E> iterator() {
		MyIterator<E> mine = myIterator();
		return new Iterator<E>() {
			public boolean hasNext() { return mine.hasNext(); }
			public E next() { return mine.next(); }
			public void remove() { mine.remove(); }
		};
	}

	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		for (int i = 0; i < size; i++) {
			sb.append(i > 0 ? ", " : "").append(data[i]);
		}
		return sb.append("]").toString();
	}

	// The iterator: 'cursor' is the index of the next element to return.
	private class Itr implements MyIterator<E> {
		private int cursor = 0;
		private int lastReturned = -1;           // -1 = next() not called yet, or remove() already used
		private int expectedModCount = modCount;

		public boolean hasNext() {
			return cursor < size;
		}

		public E next() {
			checkForChanges();
			if (!hasNext()) {
				throw new NoSuchElementException();
			}
			lastReturned = cursor;
			cursor++;
			return get(lastReturned);
		}

		public void remove() {
			if (lastReturned < 0) {
				throw new IllegalStateException("call next() before remove()");
			}
			checkForChanges();
			removeAt(lastReturned);
			cursor = lastReturned;               // the next element slid into this spot
			lastReturned = -1;                   // can't remove twice in a row
			expectedModCount = modCount;         // this change was ours, so it's fine
		}

		private void checkForChanges() {
			if (modCount != expectedModCount) {
				throw new ConcurrentModificationException();
			}
		}
	}
}

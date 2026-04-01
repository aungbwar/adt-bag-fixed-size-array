public class ArrayBag<T> implements BagInterface<T> {

  private final T[] bag;
  private static final int DEFAULT_CAPACITY = 25;
  private int numberOfEntries = 0;
  private static final int MAX_CAPACITY = 10000;
  private boolean integrityOK = false;
  
  private void checkIntegrity() {
    if (!integrityOK) {
      throw new SecurityException("ArrayBag object is corrupt.");
    }
  }

  public ArrayBag() { 
    this(DEFAULT_CAPACITY); 
  }

  public ArrayBag (int desiredCapacity) {

    if (desiredCapacity <= MAX_CAPACITY) {
      numberOfEntries = 0;
      @SuppressWarnings("unchecked")
      T[] tempBag = (T[]) new Object[desiredCapacity];
      bag = tempBag;
      integrityOK = true;
    }
    else {
      throw new IllegalStateException("Attempt to create a bag whose" +
        " capacity exceeds allowed maximum)"
      );
    }
  }

  public boolean add(T anEntry) {

    boolean result = true;
    if(isFull()) {
      result = false;
    } 
    else {
      bag[numberOfEntries] = anEntry;
      numberOfEntries++;
    }
    return result;
  }

  public T[] toArray() {

    @SuppressWarnings("unchecked")
    T[] result = (T[]) new Object[numberOfEntries];

    for (int index = 0; index < numberOfEntries; index++) {
        result[index] = bag[index];
    }

    return result;
  }

  public boolean isFull() {
    return numberOfEntries == bag.length;
  }

  public boolean isEmpty() {
    return numberOfEntries == 0;
  }
  
  public int getCurrentSize() {
    return numberOfEntries;
  }
  
  public int getFrequencyOf(T anEntry) {

    checkIntegrity();
    int count = 0;

    for (int index = 0; index < numberOfEntries; index++) {
      if (bag[index].equals(anEntry)) {
        count++;
      }
    }
    return count;
  }

  private int getIndexOf(T anEntry) {
    for (int i = 0; i < numberOfEntries; i++) {
      if (bag[i].equals(anEntry)) {
        return i;
      }
    }

    return -1;
  }

  private T removeEntry(int givenIndex) {

    T result = null;
    if (!isEmpty() && (numberOfEntries >= 0)) {
      result = bag[givenIndex];
      bag[givenIndex] = bag[numberOfEntries - 1];
      bag[numberOfEntries - 1] = null;
      numberOfEntries--;
    }
    return result;
  }

  public boolean remove (T anEntry) {                 // question
    checkIntegrity();
    T result = removeEntry(getIndexOf(anEntry));
    return anEntry.equals(result);
  }

  public T remove () {                               // question 
    checkIntegrity();
    T result = removeEntry(numberOfEntries - 1);
    return result;
  }
  
  public boolean contains(T anEntry) { // --
     return getIndexOf(anEntry) >= 0;
  }

  public void clear () {
    while (!isEmpty()) {
      remove();
    }
  } 
}
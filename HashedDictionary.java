public class HashedDictionary<K,V> implements Dictionary<K,V>{
	private int numberOfEntries;
	private Entry<K,V>[] dictionary;
	public final static int DEFAULT_CAPACITY = 50;
	public static final int MAX_CAPACITY = 10000;

	// private Entry class - 
	private static class Entry<K,V>{
		private K key;
		private V value;
		private boolean removed;

		private Entry(K searchKey, V dataValue){
			this.key = searchKey;
			this.value = dataValue;
			this.removed = false;
		}
	}

	// Constructor - 
	@SuppressWarnings("unchecked")
	public HashedDictionary(){
		dictionary = (Entry<K,V>[]) new Entry[DEFAULT_CAPACITY];
		numberOfEntries = 0;
	}
	// hash helper
	private int getHashIndex(K key){
		return Math.floorMod(key.hashCode(), dictionary.length);	// calculates the hash index and rounds off to prevent negative entries
	}

	@Override
	public V get(K key){
		if(key == null)
			return null;
		
		int index = getHashIndex(key); // gets an index for the dictionary array
		for (int checked = 0; checked < dictionary.length; checked++){
			Entry<K,V> entry = dictionary[index]; // reads the Entry stored at the index
			if(entry == null)
				return null;	// the key isnt present
			if(!entry.removed && entry.key.equals(key))
				return entry.value; // if the key is present, and matches to the key it is compared to, returns the value
			
			index = (index + 1) % dictionary.length; // move forward, wrap around
		}
		return null;
	}
	@Override
	public void put(K key, V value){
		if(key == null)
			throw new IllegalArgumentException("Key cannot be null.");

		int index = getHashIndex(key);
		int firstRemovedIndex = -1;

		for(int checked = 0; checked < dictionary.length; checked++){
			Entry<K,V> entry = dictionary[index];

			if(entry == null){
				// use an earlier deleted slot if there was one
				int insertIndex = (firstRemovedIndex >= 0)? firstRemovedIndex : index;

				dictionary[insertIndex] = new Entry<>(key, value);
				numberOfEntries++;
				return;
			}
			if(entry.removed){
				if(firstRemovedIndex < 0)
					firstRemovedIndex = index;
			} else if(entry.key.equals(key)){
				// key already exists: update its value
				entry.value = value;
				return;
			}
			index = (index + 1) % dictionary.length;
		}
		if(firstRemovedIndex >= 0){
			dictionary[firstRemovedIndex] = new Entry<>(key, value);
			numberOfEntries++;
			return;
		}
		throw new IllegalStateException("Dictionary is full.");
	}
	@Override
	public void remove(K key){
		if(key == null)
			return;

		int index = getHashIndex(key);

		for(int checked = 0; checked <= dictionary.length; checked++){
			Entry<K,V> entry = dictionary[index];
			if(entry == null)
				return;	// never used
			if(!entry.removed && entry.key.equals(key)){
				entry.removed = true;
				numberOfEntries--;
				return;
			}
			index = (index + 1) % dictionary.length;
		}
	}
	@Override
	public boolean isEmpty(){
		return size() == 0;
	}
	@Override
	public int size(){
		return numberOfEntries;
	}
	@SuppressWarnings("unchecked")
	public void resize(int newCapacity){
		Entry<K,V>[] oldDictionary = dictionary;

		dictionary = (Entry<K,V>[]) new Entry[newCapacity];
		numberOfEntries = 0;

		for(Entry<K,V> entry : oldDictionary){
			if(entry != null && !entry.removed)
				put(entry.key, entry.value);
		}
	}
}
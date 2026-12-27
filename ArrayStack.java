public class ArrayStack<T> implements Stack<T>{
	private T[] stack;
	private int size;
	private static final int DEFAULT_CAPACITY = 25;

	@SuppressWarnings("unchecked")
	public ArrayStack(){
		stack = (T[]) new Object[DEFAULT_CAPACITY];
		size = 0;
	}

	@Override
	public void push(T element){
		if(size == stack.length)
			stack = java.util.Arrays.copyOf(stack, stack.length * 2);

		stack[size] = element;
		size++;
	}
	@Override
	public T pop(){
		if(isEmpty())
			throw new java.util.NoSuchElementException("Stack is empty.");

		T topElement = stack[size - 1];
		stack[size - 1] = null;
		size--;
		return topElement;
	}
	@Override
	public T peek(){
		if(isEmpty())
			throw new java.util.NoSuchElementException("Stack is empty.");

		return stack[size - 1];
	}
	@Override
	public boolean isEmpty(){
		return size == 0;
	}
	@Override
	public int size(){
		return size;
	}
}
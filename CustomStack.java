public class CustomStack {
  private Object[] data;
  private int top;
  private int capacity;

  public CustomStack() {
    capacity = 10;
    data = new Object[capacity];
    top = -1;
  }

  public CustomStack(int capacity) {
    this.capacity = capacity;
    data = new Object[capacity];
    top = -1;
  }

  public void push(Object item) {
    if (top == capacity - 1) resize();
    data[++top] = item;
  }

  public Object pop() {
    if (isEmpty()) throw new RuntimeException("Стек пуст.");
    return data[top--];
  }

  public Object peek() {
    if (isEmpty()) throw new RuntimeException("Стек пуст.");
    return data[top];
  }

  public boolean isEmpty() {
    return top == -1;
  }

  private void resize() {
    int newCap = capacity * 2;
    Object[] newData = new Object[newCap];
    System.arraycopy(data, 0, newData, 0, capacity);
    data = newData;
    capacity = newCap;
  }
}

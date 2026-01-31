# Java-Assignment 3 "Implementing a Custom List Framework Using Generics & Exception Handling in Java"

**TASK 1**: Create a MyList<T> Interface
      Create a generic interface named MyList<T> that declares the following methods:
      Required Methods

void add(T element);
void insert(T element, int index);
T get(int index);
void delete(int index);
int size();
boolean isEmpty();
Rules
The interface must be generic
No method implementation inside the interface
This interface represents a contract that all list implementations must follow

Solution:
          public interface MyList<T> {
              void add(T element);
              void insert(T element, int index);
              T get(int index);
              void delete(int index);
              int size();
              boolean isEmpty();
          }


**TASK 2**: Implement MyArrayList<T> (Array-Based List)
              Create a class MyArrayList<T> that:
              Implements MyList<T>
              Uses an array internally
              Grows dynamically when capacity is full
              Functional Requirements
              Initial capacity = 1 (or any small value)
              When the array becomes full, double the capacity
              Elements must maintain insertion order
              Suggested Internal Variables
              Object[] data;
              int size;
              int capacity;
              Mandatory Operations
              Add elements at the end
              Insert elements at a specific index (shift elements)
              Delete elements (shift elements left)
              Access elements using index
              Return current size
              

Solution:
              public class MyArrayList<T> implements MyList<T> {
                  private Object[] data;
                  private int size;
                  private int capacity;
                  public MyArrayList() {
                      this.capacity = 1; 
                      this.data = new Object[capacity];
                      this.size = 0;
                  }
                  @Override
                  public void add(T element) {
                      ensureCapacity();
                      data[size] = element;
                      size++;
                  }
                  @Override
                  public void insert(T element, int index) {
                      if (index < 0 || index > size) {
                          throw new IndexOutOfBoundsException("Index out of range: " + index);
                      }
                      ensureCapacity();
                      // shift elements to the right
                      for (int i = size - 1; i >= index; i--) {
                          data[i + 1] = data[i];
                      }
                      data[index] = element;
                      size++;
                  }
                  @SuppressWarnings("unchecked")
                  @Override
                  public T get(int index) {
                      if (size == 0) {
                          throw new IllegalStateException("List is empty");
                      }
                      if (index < 0 || index >= size) {
                          throw new IndexOutOfBoundsException("Index out of range: " + index);
                      }
                      return (T) data[index];
                  }
                  @Override
                  public void delete(int index) {
                      if (size == 0) {
                          throw new IllegalStateException("Cannot delete from empty list");
                      }
                      if (index < 0 || index >= size) {
                          throw new IndexOutOfBoundsException("Index out of range: " + index);
                      }
                      // shift elements to the left
                      for (int i = index; i < size - 1; i++) {
                          data[i] = data[i + 1];
                      }
                      data[size - 1] = null; // help GC
                      size--;
                  }
                  @Override
                  public int size() {
                      return size;
                  }
                  @Override
                  public boolean isEmpty() {
                      return size == 0;
                  }
                  private void ensureCapacity() {
                      if (size == capacity) {
                          int newCapacity = capacity * 2;
                          Object[] newData = new Object[newCapacity];
                          for (int i = 0; i < size; i++) {
                              newData[i] = data[i];
                          }
                          data = newData;
                          capacity = newCapacity;
                      }
                  }
                  @Override
                  public String toString() {
                      StringBuilder sb = new StringBuilder("[");
                      for (int i = 0; i < size; i++) {
                          sb.append(data[i]);
                          if (i != size - 1) {
                              sb.append(", ");
                          }
                      }
                      sb.append("]");
                      return sb.toString();
                  }
              }


**TASK 3**: Implement MyLinkedList<T> (Linked List Based)
Create a class MyLinkedList<T> that:
Implements MyList<T>
Uses a singly linked list
Requirements
Create a private Node<T> class with:
T data;
Node<T> next;

Maintain a reference to:
head node
size
Mandatory Operations
Add element at the end
Insert element at a specific position
Delete element by index
Retrieve element by index
Return size



Solution: 
          public class MyLinkedList<T> implements MyList<T> {
              private static class Node<T> {
                  T data;
                  Node<T> next;
                  Node(T data) {
                      this.data = data;
                      this.next = null;
                  }
              }
              private Node<T> head;
              private int size;
              public MyLinkedList() {
                  this.head = null;
                  this.size = 0;
              }
              @Override
              public void add(T element) {
                  Node<T> newNode = new Node<>(element);
                  if (head == null) {
                      head = newNode;
                  } else {
                      Node<T> current = head;
                      while (current.next != null) {
                          current = current.next;
                      }
                      current.next = newNode;
                  }
                  size++;
              }
              @Override
              public void insert(T element, int index) {
                  if (index < 0 || index > size) {
                      throw new IndexOutOfBoundsException("Index out of range: " + index);
                  }
                  Node<T> newNode = new Node<>(element);
                  if (index == 0) {
                      newNode.next = head;
                      head = newNode;
                  } else {
                      Node<T> prev = getNode(index - 1);
                      newNode.next = prev.next;
                      prev.next = newNode;
                  }
                  size++;
              }
              @Override
              public T get(int index) {
                  if (size == 0) {
                      throw new IllegalStateException("List is empty");
                  }
                  if (index < 0 || index >= size) {
                      throw new IndexOutOfBoundsException("Index out of range: " + index);
                  }
                  return getNode(index).data;
              }
              @Override
              public void delete(int index) {
                  if (size == 0) {
                      throw new IllegalStateException("Cannot delete from empty list");
                  }
                  if (index < 0 || index >= size) {
                      throw new IndexOutOfBoundsException("Index out of range: " + index);
                  }
                  if (index == 0) {
                      head = head.next;
                  } else {
                      Node<T> prev = getNode(index - 1);
                      prev.next = (prev.next != null) ? prev.next.next : null;
                  }
                  size--;
              }
              private Node<T> getNode(int index) {
                  Node<T> current = head;
                  int i = 0;
                  while (current != null && i < index) {
                      current = current.next;
                      i++;
                  }
                  return current;
              }
              @Override
              public int size() {
                  return size;
              }
              @Override
              public boolean isEmpty() {
                  return size == 0;
              }
              @Override
              public String toString() {
                  StringBuilder sb = new StringBuilder("[");
                  Node<T> current = head;
                  while (current != null) {
                      sb.append(current.data);
                      if (current.next != null) {
                          sb.append(", ");
                      }
                      current = current.next;
                  }
                  sb.append("]");
                  return sb.toString();
              }
          }


**TASK 4**: Use Generics Correctly
Both MyArrayList<T> and MyLinkedList<T> must be generic
The same implementation should work for:
MyList<Integer>
MyList<String>
MyList<Double>


Solution:
        MyList<Integer> intList = new MyArrayList<>();
        MyList<String> strList = new MyLinkedList<>();
        MyList<Double> doubleList = new MyArrayList<>();
        intList.add(1);
        strList.add("Hello");
        doubleList.add(3.14);



**TASK 5**: Exception Handling (MANDATORY)
You must handle invalid scenarios using unchecked exceptions.
Scenarios to Handle
Scenario
Exception to Throw
Access invalid index
IndexOutOfBoundsException
Insert at invalid position
IndexOutOfBoundsException
Delete from empty list
IllegalStateException
Get from empty list
IllegalStateException

Example
if (index < 0 || index >= size) {
    throw new IndexOutOfBoundsException("Index out of range");
}

**TASK 6**: Write a Driver Class (Main) Using Wildcards
Create a Main class to test both implementations (MyArrayList and MyLinkedList) using a single wildcard-based function.
Requirement
Use try–catch–finally
Demonstrate:
Successful operations
Exception generation
Exception handling
Access both list implementations using wildcards
Wildcard Utility Method
Create a method that can access any list implementation using a wildcard:


Solution: for task 5 and 6:
        public class Main {
            public static void printList(MyList<?> list, String label) {
                System.out.print(label + " (size=" + list.size() + "): ");
                System.out.println(list.toString());
            }
            public static void main(String[] args) {
                MyList<Integer> list1 = new MyArrayList<>();
                MyList<String> list2 = new MyLinkedList<>();
                try {
                    list1.add(10);
                    list1.add(20);
                    list1.insert(15, 1);  
                    list2.add("A");
                    list2.add("B");
                    list2.insert("C", 1);  
                    printList(list1, "Integer MyArrayList");
                    printList(list2, "String MyLinkedList");
                    System.out.println("list1 get(1) = " + list1.get(1));
                    System.out.println("list2 get(0) = " + list2.get(0));
                    // Generate some exceptions intentionally
                    // 1) Invalid index access
                    System.out.println("Trying invalid get on list1...");
                    list1.get(10); 
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Caught IndexOutOfBoundsException: " + e.getMessage());
                } catch (IllegalStateException e) {
                    System.out.println("Caught IllegalStateException: " + e.getMessage());
                } finally {
                    System.out.println("First try–catch–finally block complete.\n");
                }
                // Another try–catch to show delete from empty and get from empty
                try {
                    MyList<Double> emptyList = new MyLinkedList<>();
                    // Delete from empty list
                    System.out.println("Trying delete on empty list...");
                    emptyList.delete(0);  
                } catch (IllegalStateException e) {
                    System.out.println("Caught IllegalStateException (empty delete): " + e.getMessage());
                }
                try {
                    MyList<Double> anotherEmpty = new MyArrayList<>();
                    System.out.println("Trying get on empty list...");
                    anotherEmpty.get(0); 
                } catch (IllegalStateException e) {
                    System.out.println("Caught IllegalStateException (empty get): " + e.getMessage());
                } finally {
                    System.out.println("Program finished.");
                }
            }
        }






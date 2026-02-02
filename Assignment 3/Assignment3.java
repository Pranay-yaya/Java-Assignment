// Assignment 3 – Custom List Framework
// All questions implemented in a single file
// Q1, Q2, Q3, Q5, Q6 marked in comments

// Q1: MyList<T> interface
interface MyList<T> {

    void add(T element);

    void insert(T element, int index);

    T get(int index);

    void delete(int index);

    int size();

    boolean isEmpty();
}

// Q2: MyArrayList<T> (Array-based implementation)
class MyArrayList<T> implements MyList<T> {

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

        // Q5: Exception handling – insert at invalid position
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
        // Q5: Exception handling – get from empty list

        if (size == 0) {
            throw new IllegalStateException("List is empty");
        }
        // Q5: Exception handling – access invalid index
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
        return (T) data[index];
    }

    @Override
    public void delete(int index) {
        // Q5: Exception handling – delete from empty list
        if (size == 0) {
            throw new IllegalStateException("Cannot delete from empty list");
        }
        // Q5: Exception handling – invalid index
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[size - 1] = null;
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

// Q3: MyLinkedList<T> (Linked-list-based implementation)
class MyLinkedList<T> implements MyList<T> {

    // singly linked list node
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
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
        // Q5: Exception handling – invalid index for insert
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
        // Q5: Exception handling – get from empty list
        if (size == 0) {
            throw new IllegalStateException("List is empty");
        }
        // Q5: Exception handling – invalid index
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
        return getNode(index).data;
    }

    @Override
    public void delete(int index) {
        // Q5: Exception handling – delete from empty list
        if (size == 0) {
            throw new IllegalStateException("Cannot delete from empty list");
        }
        // Q5: Exception handling – invalid index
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

// Q6: Driver class with wildcards, try–catch–finally
public class Assignment3 {

    public static void printList(MyList<?> list, String label) {
        System.out.println(label + " (size = " + list.size() + "): " + list);
    }

    public static void main(String[] args) {

        MyList<Integer> list1 = new MyArrayList<>();
        MyList<String> list2 = new MyLinkedList<>();

        try {
            list1.add(10);
            list1.add(20);
            list1.insert(15, 1);  // [10, 15, 20]

            list2.add("A");
            list2.add("B");
            list2.insert("C", 1); // ["A", "C", "B"]

            printList(list1, "Q6: Integer MyArrayList");
            printList(list2, "Q6: String MyLinkedList");

            System.out.println("Q6: list1.get(1) = " + list1.get(1));
            System.out.println("Q6: list2.get(0) = " + list2.get(0));

            System.out.println("Q6: Trying invalid get on list1...");
            list1.get(10);

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Q6: Caught IndexOutOfBoundsException: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Q6: Caught IllegalStateException: " + e.getMessage());
        } finally {
            System.out.println("Q6: First try–catch–finally complete.\n");
        }

        try {
            MyList<Double> emptyList = new MyLinkedList<>();
            System.out.println("Q6: Trying delete on empty list...");
            emptyList.delete(0);  // should throw IllegalStateException
        } catch (IllegalStateException e) {
            System.out.println("Q6: Caught IllegalStateException (delete from empty): " + e.getMessage());
        }

        try {
            MyList<Double> anotherEmpty = new MyArrayList<>();
            System.out.println("Q6: Trying get on empty list...");
            anotherEmpty.get(0);  // should throw IllegalStateException
        } catch (IllegalStateException e) {
            System.out.println("Q6: Caught IllegalStateException (get from empty): " + e.getMessage());
        } finally {
            System.out.println("Q6: Program finished.");
        }
    }
}

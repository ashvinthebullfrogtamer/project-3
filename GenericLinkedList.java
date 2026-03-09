import java.util.*;

public class GenericLinkedList<T> implements Iterable<T> {

    private class Node {
        T data;
        Node next;
        Node prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;
/**
 * 
 * @param element
 */
    public void addFirst(T element) {
        Node temp = new Node(element);
        if (isEmpty()) {
            head = temp;
            tail = temp;
        } else {
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;
    }
/**
 * 
 * @param element
 */
    public void addLast(T element) {
        Node temp = new Node(element);
        if (isEmpty()) {
            head = temp;
            tail = temp;
        } else {
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }
/**
 * 
 * @return
 */
    public T getFirst() {
        if (isEmpty()) { 
        	throw new NoSuchElementException();
        }
        return head.data;
    }
/**
 * 
 * @return
 */
    public T getLast() {
        if (isEmpty()) {
        	throw new NoSuchElementException();
        }
        return tail.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
/**
 * 
 * @param element
 * @return
 */
    public boolean contains(T element) {
        Node isContained = head;
        while (isContained != null) {
            if (isContained.data.equals(element)) {
            	return true;
            }
            isContained = isContained.next;
        }
        return false;
    }
/**
 * 
 * @param idx
 * @return
 */
    public T get(int idx) {
        if (idx < 0 || idx >= size) {
        	throw new IndexOutOfBoundsException();
        
        }
        Node toGet = head;
        for (int i = 0; i < idx; i++) {
            toGet = toGet.next;
        }
        return toGet.data;
    }
/**
 * 
 * @return
 */
    public T removeFirst() {
        if (isEmpty()) {
        	throw new NoSuchElementException();
        }
        T data = head.data;
        head = head.next;
        if (head == null) {
        	tail = null;
        }
        else head.prev = null;
        size--;
        return data;
    }
/**
 * 
 * @return
 */
    public T removeLast() {
        if (isEmpty()) {
        	throw new NoSuchElementException();
        }
        T data = tail.data;
        tail = tail.prev;
        if (tail == null) {
        	head = null;
        }
        else tail.next = null;
        size--;
        return data;
    }
/**
 * 
 * @param index
 * @return
 */
    public T remove(int index) {
        if (index < 0 || index >= size) {
        	throw new IndexOutOfBoundsException();
        }
        if (index == 0) {
        	return removeFirst();
        }
        if (index == size - 1) {
        	return removeLast();
        }

        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
        size--;
        return temp.data;
    }
/**
 * 
 * @param element
 * @return
 */
    public boolean remove(T element) {
        Node temp = head;
        while (temp != null) {
        	
            if (temp.data.equals(element)) {
                if (temp == head) {
                	removeFirst();
                }
                else if (temp == tail) {
                	removeLast();
                }
                else {
                	temp.prev.next = temp.next;
                	temp.next.prev = temp.prev;
                    size--;
                }
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
/**
 * 
 * @return
 */
    public Object[] toArray() {
        Object[] arr = new Object[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }
/**
 * 
 */
    @Override
    public ListIterator<T> iterator() {
        return new GenericIterator();
    }
/**
 * 
 */
    private class GenericIterator implements ListIterator<T> {
        private Node nextNode = head;
    ;
/**
 * 
 */
        public boolean hasNext() {
            if (nextNode == null) {
            	return false;
            	
            }
            	return true;
            }
/**
 * 
 */
        public T next() {
            if (!hasNext()) {
            	throw new NoSuchElementException();
            }
            else {
            T data = nextNode.data;
            nextNode = nextNode.next;
            return data;
            }
            
        }
/**
 * 
 */
        public boolean hasPrevious() {
           if( nextNode.prev == null) {
        	   return false;
           } 
           return true;
        }
/**
 * 
 */
        public T previous() {
            if (!hasPrevious()) {
            	throw new NoSuchElementException();
            }
            if (nextNode == null) {
            	nextNode = tail;
            }
            else {
            	nextNode = nextNode.prev;
            }
            T data = nextNode.data;
           return data;
        }
       /**
        * 
        */
        public void remove() {
            if ((hasPrevious() == false) && (hasNext()==false) && (nextNode != null)) {
                    nextNode = null;
            }
            else if ((hasPrevious() == false) && (nextNode != null)) {
                 
                    Node temp = nextNode;
                    
                    nextNode = nextNode.next;
                    
                    temp.next = null;
            }
            else if ((hasNext()==false) && (nextNode != null)) {
                
                    Node temp = nextNode;
                    
                    nextNode= nextNode.prev;
                    
                    temp.prev = null;

            }
            else if (nextNode != null) {
                    Node temp = nextNode;
                    
                    nextNode = nextNode.prev;
                    
                    nextNode.next = temp.next;
                    
                    temp.next.prev = nextNode;
                    
                    temp.next = null;
                    
                    temp.prev = null;
                }
                else {
                    throw new IllegalStateException("No current element to remove.");
                }
            }
        public void add(T e) { 
        	throw new UnsupportedOperationException(); 
        	}
        public void set(T e) {
        	throw new UnsupportedOperationException();
        	}
        public int nextIndex() {
throw new UnsupportedOperationException(); 
}
        public int previousIndex() {
        	throw new UnsupportedOperationException(); 
        	}
    }

	
        }

        

       

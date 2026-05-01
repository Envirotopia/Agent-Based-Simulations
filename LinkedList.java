/*
file name:      LinkedList.java
Authors:        Colin Maloney
last modified:  03/10/2026

How to run:     This is a class definition for LinkedList. So it is not meant to be run on its own.
*/

import java.util.Iterator;

public class LinkedList<T> implements Iterable<T> {
    private static class Node<T>{

        Node<T> next;
        T field;

        public Node(T item){
            this.next = null;
            this.field = item;
        }

        public T getData(){
            return this.field;
        }

        public void setNext(Node<T> n){
            this.next = n; 
        }

        public Node<T> getNext(){
            return this.next;
        }

    }

    private class LLIterator implements Iterator<T>{
        
        Node<T> nextTraverse;

        public LLIterator(Node<T> head){
            this.nextTraverse = head;
        }

        public boolean hasNext(){
            return this.nextTraverse !=null;
        }

        public T next(){
            if(nextTraverse ==null && nextTraverse.getNext()==null){
                return null;
            }
            T nextItem = this.nextTraverse.getData();
            this.nextTraverse = this.nextTraverse.getNext();
            return nextItem;
        }


    }

    Node<T> head;
    int size;

    public LinkedList(){
        this.head = null;
        this.size = 0;
    }

    public int size(){
        return this.size;
    }

    public void clear(){
        this.head = null;
        this.size = 0;
    }

    public boolean isEmpty(){
        return this.size == 0;
    }

    @Override
    public String toString(){
        Node<T> n = this.head;
        String linkedListString = "";
        if(n!= null){
            linkedListString += "LinkedList as String: ";
            while(n!= null){
                linkedListString += n.getData()+" ";
                n = n.getNext();
            }
        }
        return linkedListString;
    }

    public void add(T item){
        /* 
        Adds an item to the beginning of the list. 
        */
        Node<T> n = new Node<T>(item);
        if(this.head != null){
            Node<T> temp = this.head;
            this.head = n;
            this.head.setNext(temp);
            this.size++;
        } else{
            this.head = n;
            this.size++;
        }
    }

    public T get(int index){
        Node<T> n = this.head;
        int i =0;
        while(i<=index){
            if(i==index){
                return n.getData();
            }
            n = n.getNext();
            i++;
        }
        return null;
    }

    public void add(int index, T item){
        /* 
        Adds an item to the list based on the index given. 
        */
        Node<T> newNode = new Node<T>(item);

        if(index == 0){
        newNode.setNext(this.head);
        this.head = newNode;
        this.size++;
        } 

        else if (this.head != null) {
            Node<T> n = this.head;
            int i = 0;
            // Traverse to the node just before the desired index
            while(i<(index-1)&& n.getNext()!= null){
                n = n.getNext();
                i++;
            }
            newNode.setNext(n.getNext());
            n.setNext(newNode);
            this.size++;
        } 
        
        else {
            this.head = newNode;
            this.size ++;
        }
    }

    public boolean contains(Object o){
        /* 
        Checks if the list contains the specified object.
        */
        Node<T> n = this.head;
        int i = 0;
        while(i<this.size && n!= null){
            if(n.getData().equals(o)){
                return true;
            }
            n = n.getNext();
            i++;
        }
        return false;
    }

    public T remove(){
        T temp = this.head.getData();
        this.head = head.getNext();
        this.size--;
        return temp;
    }

    public T remove(int index){
    /* 
    Remove a node at a given index and return the data in that node. 
    If the index is out of bounds, return null.
    */
        if(head.getNext()==null){
            return null;
        }
        if(index==0){
            T temp = this.head.getData();
            this.head = this.head.getNext();
            this.size--;
            return temp;
        }

        Node<T> n = this.head;
        int i =0;
        while(i<index-1 && n.getNext()!=null){
            n = n.getNext();
            i++;
        }

        if(n.getNext()!= null){
            Node<T> deleteNode = n.getNext();
            if(deleteNode.getNext()== null){
                this.size--;
                n.setNext(null);
                return deleteNode.getData();
            }
            // Connects the node before the deleted node to the node after the deleted node, 
            // effectively removing the deleted node from the list.
            n.setNext(deleteNode.getNext());
            this.size--;
            return deleteNode.getData();
        }
        return null;
    }

    @Override
    public boolean equals(Object o){
        /* 
        Checks if this list is equal to another list.
        */
        if (!(o instanceof LinkedList)){
            return false;
        }
        LinkedList<T> oAsALinkedList = (LinkedList<T>) o;
        Node<T> n = this.head;
        Node<T> oNode = oAsALinkedList.head;
        // Two lists are equal if they have the same size and all corresponding nodes contain equal data.
        while(n!=null && oNode != null){
            if(!n.getData().equals(oNode.getData())){
                return false;
            }
            n = n.getNext();
            oNode = oNode.getNext();
        }
        return n == null && oNode == null;
    }

    // Return a new LLIterator pointing to the head of the list
    public Iterator<T> iterator() {
        return new LLIterator( this.head );
    }


}

package cat.udl.eps.ed.practica2.stack;

import java.util.NoSuchElementException;

public interface Stack<E> {
    void push(E elem);

    //torna element top sense eliminarlo*
    E top() throws NoSuchElementException;

    //borra element top
    void pop() throws NoSuchElementException;

    boolean isEmpty();
}
package cat.udl.eps.ed.practica2.stack;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class ArrayStack<E> implements Stack<E> {

    private Object[] elements; //array per emmagatzemar els elements de la pila
    private int size; //index del seguent espai disponible, també ens dona la mida de la pila

    private static final int DEFAULT_CAPACITY = 10; //mida inicial

    //constructor, inicialitza l'array amb la mida per defecte
    public ArrayStack() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    private void resize() {
        int newCapacity = this.elements.length * 2; //dupliquem la mida
        this.elements = Arrays.copyOf(this.elements, newCapacity); //substituïm l'array anterior pel nou
    }

    //---mètodes interfície Stack<E>

    @Override
    public void push(E elem) {
        //redimensionem si no hi ha lloc per col·locar l'element
        if (size == elements.length) {
            resize();
        }
        this.elements[size] = elem; //coloquem l'element a la següent posició disponible
        this.size++; //incrementem la mida
    }

    @Override
    public E top() throws NoSuchElementException {
        if (isEmpty()) {
            throw new NoSuchElementException("La pila está vacía."); //si la pila està buida no podem mostrar
                                                                     // cap element, per tant llançem excepció
        }
        return (E) this.elements[size - 1]; //retornem element tope
    }

    @Override
    public void pop() throws NoSuchElementException {
        if (isEmpty()) {
            throw new NoSuchElementException("La pila está vacía."); //si la pila està buida no podem eliminar
                                                                     // cap element, per tant llançem excepció
        }
        this.size--; //s'elimina lògicament, més endavant se sobreescriurà
        this.elements[size] = null; //ajudem al garbage collector
    }

    @Override
    public boolean isEmpty() {
        // retorna true si size == 0
        return this.size == 0;
    }
}
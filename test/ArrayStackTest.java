package cat.udl.eps.ed.practica2.test;

import cat.udl.eps.ed.practica2.stack.ArrayStack;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ArrayStackTest {

    //----casos de la pila buida-----

    @Test
    void isEmpty_on_empty_stack_should_return_true() {
        //creem emptyStack
        var emptyStack = new ArrayStack<Integer>();
        //invoquem mètode a comprovar
        assertTrue(emptyStack.isEmpty()); //sobre la pila buida, isEmpty() retorna true
    }

    @Test
    void pop_on_empty_stack_should_throw_nse_exception() {
        //creem emptyStack
        var emptyStack = new ArrayStack<Integer>();
        //invoquem mètode a comprovar
        //llança NoSuchElementException
        assertThrows(NoSuchElementException.class, () -> {
            emptyStack.pop(); //pop sobre pila buida
        });
    }

    @Test
    void top_on_empty_stack_should_throw_nse_exception() {
        //creem emptyStack
        var emptyStack = new ArrayStack<Integer>();
        //invoquem mètode a comprovar
        //llança NoSuchElementException
        assertThrows(NoSuchElementException.class, () -> {
            emptyStack.top(); // top sobre pila buida
        });
    }

    //----casos de la pila no buida (1 element)----

    @Test
    void push_on_empty_stack_should_make_it_non_empty() {
        //creem stack
        var stack = new ArrayStack<String>();
        //inserim un element
        stack.push("Element1");
        assertFalse(stack.isEmpty()); //isEmpty ha de retornar fals sobre una pila que no es buida
    }

    @Test
    void top_on_one_element_stack_should_return_element_and_not_empty_it() {
        //creem stack
        var stack = new ArrayStack<String>();
        String element = "ProvaTop";
        stack.push(element); //inserim un element

        //invoquem mètode a comprobar
        String result = stack.top();

        assertEquals(element, result); //top torna l'element
        assertFalse(stack.isEmpty()); //isEmpty retorna fals sobre una pila que no es buida
    }

    @Test
    void pop_on_one_element_stack_should_leave_it_empty() {
        //creem stack
        var stack = new ArrayStack<String>();
        stack.push("UnicElemen"); //inserim element

        //invoquem mètode a comprobar
        stack.pop();

        assertTrue(stack.isEmpty()); //la pila hauria de quedar buida per tant isEmpty ha de retornar true
    }

    //----casos de la pila no buida (multiples elements)----

    @Test
    void pop_and_top_on_multiple_elements_stack_should_follow_LIFO() {
        //creem stack
        var stack = new ArrayStack<Integer>();
        stack.push(10); //inserim element 1
        stack.push(20); //inserim element 2

        //invoquem mètode a comprovar
        assertEquals(20, stack.top()); //hauria de retornar el "last in"

        stack.pop(); //eliminem 20

        assertEquals(10, stack.top()); //hem eliminat l'anterior top per tant hauria de retornar el "first in"
        assertFalse(stack.isEmpty()); //retorna false ja que no es buida la pila

        //eliminem l'ultim element de la pila
        stack.pop();
        assertTrue(stack.isEmpty()); //retorna true ja que es buida la pila
    }

}
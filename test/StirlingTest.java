package cat.udl.eps.ed.practica2.test;

import org.junit.jupiter.api.Test;
import cat.udl.eps.ed.practica2.stack.Stirling;
import static org.junit.jupiter.api.Assertions.*;

class StirlingTest {

    //tests de casos base

    //comprova el cas base S(0,0) = 1
    @Test
    void stirling2Iter_on_S00_should_return_1() {
        assertEquals(1, Stirling.stirling2Iter(0, 0), "S(0,0) ha de ser 1");
    }

    //comprova el cas base S(n,0) = 0 (sempre que n > 0)
    @Test
    void stirling2Iter_on_S_n0_should_return_0() {
        assertEquals(0, Stirling.stirling2Iter(5, 0), "S(n>0, 0) ha de ser 0");
    }

    //comprova el cas base S(n,k) = 0 (sempre que k > n)
    @Test
    void stirling2Iter_on_S_nk_where_k_greater_than_n_should_return_0() {
        assertEquals(0, Stirling.stirling2Iter(3, 4), "S(n, k>n) ha de ser 0");
    }

    //comprova el cas base S(n,n) = 1
    @Test
    void stirling2Iter_on_S_nn_should_return_1() {
        assertEquals(1, Stirling.stirling2Iter(5, 5), "S(n, n) ha de ser 1");
    }

    //comprova el cas base S(n,1) = 1 (sempre que n >= 1)
    @Test
    void stirling2Iter_on_S_n1_should_return_1() {
        assertEquals(1, Stirling.stirling2Iter(5, 1), "S(n, 1) ha de ser 1");
    }

    //tests de casos amb valors coneguts

    //comprova el valor S(3,2) = 3
    @Test
    void stirling2Iter_on_S32_should_return_3() {
        assertEquals(3, Stirling.stirling2Iter(3, 2), "S(3, 2) ha de ser 3");
    }

    //comprova el valor S(4,2) = 7
    @Test
    void stirling2Iter_on_S42_should_return_7() {
        assertEquals(7, Stirling.stirling2Iter(4, 2), "S(4, 2) ha de ser 7");
    }

    //comprova el valor S(4,3) = 6
    @Test
    void stirling2Iter_on_S43_should_return_6() {
        assertEquals(6, Stirling.stirling2Iter(4, 3), "S(4, 3) ha de ser 6");
    }

    //comprova el valor S(5,3) = 25
    @Test
    void stirling2Iter_on_S53_should_return_25() {
        assertEquals(25, Stirling.stirling2Iter(5, 3), "S(5, 3) ha de ser 25");
    }
}
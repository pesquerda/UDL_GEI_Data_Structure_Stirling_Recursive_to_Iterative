package cat.udl.eps.ed.practica2.stack;

import cat.udl.eps.ed.practica2.stack.ArrayStack;
import java.util.NoSuchElementException;

public class Stirling {

    // definicio dels punts d'entrada i represa
    private enum EntryPoint {
        CALL,
        RESUME1, //retorn de la primera trucada S(n-1, k)
        RESUME2  //retorn de la segona S(n-1,k-1)
    }

    // definició del context de la trucada
    private static class Context {
        //parametres
        final int n;
        final int k;

        //variables per guardar els resultats de les crides recursives
        int s1; //resultat de S(n-1, k)
        int s2; //resultat de S(n-1, k-1)

        //punt d'execució
        EntryPoint entryPoint;

        Context(int n, int k) {
            this.n = n;
            this.k = k;

            //inicialitzacio de les variables
            this.s1 = 0;
            this.s2 = 0;

            //totes les estancies noves començen amb el punt d'entrada
            this.entryPoint = EntryPoint.CALL;
        }
    }

    public static int stirling2Iter(int n, int k) {
        int return_ = 0; //emmagatzema el resultat de l'ultima trucada resolta
        var stack = new ArrayStack<Context>();

        //trucada inicial
        stack.push(new Context(n, k));

        while (!stack.isEmpty()) {
            //obtenim el context actual sense treure'l de la pila
            var context = stack.top();

            switch (context.entryPoint) {
                case CALL -> { //punt d'entrada inicial

                    //casos simples
                    if ((context.n == 0 && context.k == 0)) {
                        return_ = 1;
                        stack.pop(); //finalitzar el context actual
                    } else if (context.k == 0 || context.k > context.n) {
                        return_ = 0;
                        stack.pop(); //finalitzar el context actual
                    }
                    //cas recursiu
                    else {
                        //marquem el punt de retorn per a la propera vegada
                        context.entryPoint = EntryPoint.RESUME1;

                        //apilem el nou context per a la primera trucada
                        stack.push(new Context(context.n - 1, context.k));
                    }
                }
                case RESUME1 -> { //punt de represa

                    //guardem resultat de primera trucada
                    context.s1 = return_;

                    //marquem punt de represa per propera vegada
                    context.entryPoint = EntryPoint.RESUME2;

                    //apilar el nou context per a la segona trucada
                    stack.push(new Context(context.n - 1, context.k - 1));
                }
                case RESUME2 -> { //segon punt de represa

                    //guardem el resultat de la segona trucada
                    context.s2 = return_;

                    //calculem el resultat final d'aquesta trucada
                    return_ = context.k * context.s1 + context.s2;

                    //finalitzem aquest context
                    stack.pop();
                }
            }
        }

        return return_;
    }
}
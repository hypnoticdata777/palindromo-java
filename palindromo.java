public class palindromo { //public ->la clase puede usarse desde otros archivos
    //class -> estamos creando un molde
    //palindromo -> nombre de la clase

    public boolean esPalindromo(int x) { //public-> accesible desde otras clases
        // -> boolean devuelve true or false
        //espalindromo -> nombre del metodo
        //(int x) -> recibe un numero entero

        // Numeros negativos no son palindromos
        if (x < 0) { //si el numero es negativo NO puede ser pálindromo
            return false; //Termina el metodo en ese momento
        }

        int original = x; //Guardamos el numero original por que lo modificaremos mas adelante
        int reversed = 0; //Variable para construir el numero invertido

        while (x > 0) { // Significa ->Mientras el numero todavia tenga digitos sigue trabajando
            int digit = x % 10;              // este toma el ultimo digito, el % obtiene el residuo
            reversed = reversed * 10 + digit; // agrega digito en reversa, Multiplicar por 10 mueve los números a la izquierda.
            //mueve los números existentes una posición a la izquierda, agrega el nuevo digito al final Paso A — Hacer espacio (multiplicar por 10)
            //Multiplicar por 10 mueve todo una posición, [ reversed ] ----(×10)---> espacio vacío ----(+digit)---> número nuevo

            x = x / 10;                // quita el ultimo digito, División entera elimina el último número. Construir un número = desplazar + agregar
        }

        return reversed == original;
    }

    // test 
    public static void main(String[] args) { //Metodo main es el punto de inicio del programa Java empieza a ejecutar ahi
        palindromo p = new palindromo(); //Crear objeto llamado p basado en la clase palindromo

        System.out.println(p.esPalindromo(121));   // true -> Usar el objeto p, revisa si el 121 es palindromo
        System.out.println(p.esPalindromo(123));   // false
        System.out.println(p.esPalindromo(1001));  // true
        System.out.println(p.esPalindromo(-121));  // false
    }
}
//1. Guardar número original 2. Invertir número usando % y / 3. Comparar original vs invertido 4. Regresar true o false
//nuevoNumero = numeroActual * 10 + nuevoDigito



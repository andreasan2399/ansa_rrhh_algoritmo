package com.prueba;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    /*
    Dado un arreglo de enteros nums, devuelve un arreglo respuesta tal que respuesta[i] sea
igual al producto de todos los elementos de nums excepto nums[i].
No hay restricciones sobre el tiempo de ejecución ni sobre el uso de operaciones específicas

     Ejemplo 1
Entrada:
nums = [1, 2, 3, 4]
Salida:
[24, 12, 8, 6]
     */
    public Integer[] algoritm(Integer[] nums){
        Integer[] respuesta;
        for (int i = 0; i < nums.length; i++) {
            //obtengo todos los numeros del arreglo y se multiplican menos el del i
            List<Integer> res = Arrays.stream(nums).map(num -> num).toList();
            res.removeIf(nu -> nu == );
        }

        return null;
    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }
}
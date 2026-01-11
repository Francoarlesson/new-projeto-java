/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.menuinterativo;

/**
 Mostre um menu para o usuário, com opções como:

1 – Somar dois números

2 – Subtrair dois números

3 – Multiplicar dois números

4 – Sair

O programa deve pedir ao usuário uma opção.

Use um do...while para manter o menu aparecendo até que o usuário escolha a opção 4 (Sair).

Para as opções 1 a 3:

peça dois números ao usuário

execute a operação

mostre o resultado

Se o usuário digitar uma opção inválida, exiba:
"Opção inválida, tente novamente."
 */
import java.util.Scanner;
public class MenuInterativo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        double n1, n2, resultado;
        do{
            System.out.println(" ======MENU====== ");
            System.out.println("1. Para somar dois números: ");
            System.out.println("2. Para subtrair dois números: ");
            System.out.println("3. Para multiplicar dois númeoros: ");
            System.out.println("4. Para sair ");
            System.out.println("Digte uma opção: ");
            opcao = sc.nextInt();
            switch(opcao){
                case 1:
                    System.out.println("Digite o primeiro número: ");
                    n1 = sc.nextDouble();
                    System.out.println("Digite o segundo número: ");
                    n2 = sc.nextDouble();
                    resultado = n1 + n2;
                    System.out.println("Resultado: " + resultado);
                    break;
                case 2:
                    System.out.println("Digite o primeiro número: ");
                    n1 = sc.nextDouble();
                    System.out.println("Digite o segundo número: ");
                    n2 = sc.nextDouble();
                    resultado = n1 - n2;
                    System.out.println("Resultado: " + resultado);
                    break;
                case 3:
                    System.out.println("Digite o primeiro número: ");
                    n1 = sc.nextDouble();
                    System.out.println("Digite o segundo número: ");
                    n2 = sc.nextDouble();
                    resultado = n1 * n2;
                    System.out.println("Resultado: " + resultado);
                    break;
                case 4:
                    System.out.println("Programa encerrado! ");
                    break;
                default:
                    System.out.println("Opção invalida!! ");
            }
            System.out.println();
        }while(opcao != 4);
        sc.close();
        }
}

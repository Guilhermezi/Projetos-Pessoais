public class Main {

    static int contador = 0;

    public static void main(String[] args) {

        int n_dicos = 4; // Número de discos


        torresDeHanoi(n_dicos, 'A', 'B', 'C'); // Chamando a função pela primeira vez (Origem: A, Auxiliar: B, Destino: C)

        System.out.println("Total de movimentos: " + contador); // Finalizando o programa
    }

    // Função (metodo) que resolve a torre de Hanoi usando recursividade
    public static void torresDeHanoi (int n, char inicio, char auxiliar, char target) {

        if (n == 1) { // Condição de parada: se restar apenas 1 disco, move direto para o destino final (target)
            contador++;
            System.out.println("Mover disco 1 da torre " + inicio + " para a torre " + target);
            return; // Encerra a execução desta chamada e retorna
        }

        /*
         * PASSO 1: Se não for igual a 1, move os (n-1) discos de cima da torre inicial para a torre auxiliar.
         * Para fazer isso, o Java troca as posições das variáveis na chamada: a torre 'target' vira a auxiliar momentânea,
         * e a torre 'auxiliar' vira o destino. No exemplo de 2 discos, ele joga o disco 1 (menor) para a torre B.
         */
        torresDeHanoi(n-1, inicio, target, auxiliar);

        contador++;
        // PASSO 2: Após mover os menores para a torre do meio, move o disco atual (o maior de todos nesta rodada) para o destino final (target).
        System.out.printf("Mover disco %d da torre %c para a torre %c%n", n, inicio, target);

        /*
         * PASSO 3: Chama a função pela última vez na rodada para pegar aqueles (n-1) discos que foram deixados na torre auxiliar
         * no PASSO 1 e movê-los por cima do disco maior que já está na torre de destino (target).
         */
        torresDeHanoi(n-1, auxiliar, inicio, target);
    }
}

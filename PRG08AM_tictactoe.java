import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
public class PRG08AM_tictactoe {
	//Metodo asigna un valor al jugador
	private static String jugador = "X";
	//Metodo inserta todas las coordenadas del tablero
	private static String [][] tablero = {
		{"1","2","3"},
		{"4","5","6"},
		{"7","8","9"}
	};//Tablero
	//Metodo matriz para asignar coordenadas a los valores del tablero
	private static Map<Integer,Integer[]> posiciones = new HashMap<>();
	//Metodo carga las posiciones del tablero
	private static void cargarPosiciones(){
		PRG08AM_tictactoe.posiciones.put(1,new Integer[]{0,0});
		PRG08AM_tictactoe.posiciones.put(2,new Integer[]{0,1});
		PRG08AM_tictactoe.posiciones.put(3,new Integer[]{0,2});
		PRG08AM_tictactoe.posiciones.put(4,new Integer[]{1,0});
		PRG08AM_tictactoe.posiciones.put(5,new Integer[]{1,1});
		PRG08AM_tictactoe.posiciones.put(6,new Integer[]{1,2});
		PRG08AM_tictactoe.posiciones.put(7,new Integer[]{2,0});
		PRG08AM_tictactoe.posiciones.put(8,new Integer[]{2,1});
		PRG08AM_tictactoe.posiciones.put(9,new Integer[]{2,2});
	}//Posiciones
	//Metodo pinta el tablero
	private static void pintartablero(){
		for(int i = 0; i<=2;i++){
			System.out.println("-------------");
			System.out.print("| ");
			for(int j = 0; j<=2;j++){
				System.out.print(PRG08AM_tictactoe.tablero[i][j]+ " | ");			
			}
			System.out.println();
		}
		System.out.println("-------------");
	}//pTablero
	//Verifica si el tablero esta lleno
	private static boolean tableroLleno(){
		for(int i = 0; i<=2;i++){
			for(int j = 0; j<=2;j++){
				if(!PRG08AM_tictactoe.tablero[i][j].equals("X")&&!PRG08AM_tictactoe.tablero[i][j].equals("O")){
					return false;
				}			
			}
		}
		return true;
	}//tLLeno
	//Cambia de jugador, solo hay 2
	public static void cambiarJugador(){
		if(PRG08AM_tictactoe.jugador.equals("X")){
			PRG08AM_tictactoe.jugador = "O";
		}
		else{
			PRG08AM_tictactoe.jugador = "X";
		}
	}//cJugador
	//Metodo verifica si hay un ganador
	public static boolean unGanador(){
		//Valida horizontalmente
		for(int i = 0; i<=2; i++){
			if(PRG08AM_tictactoe.tablero[i][0].equals(PRG08AM_tictactoe.tablero[i][1])&&PRG08AM_tictactoe.tablero[i][1].equals(PRG08AM_tictactoe.tablero[i][2])){
				return true;
			}
		}
		//Valida verticalmente
		for(int i = 0; i<=2; i++){
			if(PRG08AM_tictactoe.tablero[0][i].equals(PRG08AM_tictactoe.tablero[1][i])&&PRG08AM_tictactoe.tablero[1][i].equals(PRG08AM_tictactoe.tablero[2][i])){
				return true;
			}
		}
		//Valida horizontalmente
		for(int i = 0; i<=2; i++){
			if(PRG08AM_tictactoe.tablero[0][2].equals(PRG08AM_tictactoe.tablero[1][1])&&PRG08AM_tictactoe.tablero[1][1].equals(PRG08AM_tictactoe.tablero[2][0])){
				return true;
			}
			else if (PRG08AM_tictactoe.tablero[0][0].equals(PRG08AM_tictactoe.tablero[1][1])&&PRG08AM_tictactoe.tablero[1][1].equals(PRG08AM_tictactoe.tablero[2][2])) {
				return true;
			}
		}
		return false;
	}//unGanador
	//Metodo principal
	public static void main(String[] args) {
		//Inicial
		cargarPosiciones();
		pintartablero();
		Scanner sc = new Scanner(System.in);
		int posicionElegida;
		int i = 0;
		while (true){
		System.out.println("Ingresa una posicion...");
		posicionElegida = sc.nextInt();
		if(!PRG08AM_tictactoe.posiciones.containsKey(posicionElegida)){
			System.out.println("La posicion que se ha elegido no esta en el tablero.");
			continue;
		}
		Integer[] coordenadas = PRG08AM_tictactoe.posiciones.get(posicionElegida);
		if(PRG08AM_tictactoe.tablero[coordenadas[0]][coordenadas[1]].equals("X")||PRG08AM_tictactoe.tablero[coordenadas[0]][coordenadas[1]].equals("O")){
			System.out.println("La posicion se encuentra ya seleccionada. Elige otra: ");
			continue;
		}
		PRG08AM_tictactoe.tablero[coordenadas[0]][coordenadas[1]] = PRG08AM_tictactoe.jugador;
		pintartablero();
		if (unGanador()) {
			System.out.println(PRG08AM_tictactoe.jugador+" ¡Ha ganado la partida!");
			break;
		}
		if(tableroLleno()){
			System.out.println("¡EMPATE! El juego ha terminado");
			break;
		}
		cambiarJugador();
		}
	};//main
}//class
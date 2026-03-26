package mapaJugadores;

public class Main {

	public static void main(String[] args) {
		//Creacion de jugadores
		JugadorBaloncesto j1 = new JugadorBaloncesto("1-S", "Mayk", Posicion.ALERO);
		JugadorBaloncesto j2 = new JugadorBaloncesto("2-E", "Nico", Posicion.ALERO);
		JugadorBaloncesto j3 = new JugadorBaloncesto("3-A", "Johann", Posicion.PIVOT);
//		System.out.println(j1);
		
		Equipo e1 = new Equipo();
		System.out.println("__________________________________");
		//anyade a jugadores en estos caso j1, j2 y j3
		System.out.println("-AÑADE DATOS-");
		System.out.println(e1.anyadirJugador(j1));
		System.out.println(e1.datos("1-S"));
		System.out.println(e1.anyadirJugador(j2));
		System.out.println(e1.datos("2-E"));
		System.out.println(e1.anyadirJugador(j3));
		System.out.println(e1.datos("3-A"));
		System.out.println("__________________________________");
//		
//		//actualizar datos de jugador
		System.out.println("-ACTUALIZAR DATOS-");
		System.out.println(e1.actualizar("1-S", new JugadorBaloncesto("4-A", "Johann", Posicion.PIVOT)));
		System.out.println(e1.datos("1-S"));
//		System.out.println("__________________________________");
//		
//		//borra jugador 2 devuelve false si es borrado con key
//		System.out.println("-BORRAR DATOS CON KEY-");
//		System.out.println(e1.borrar("2-E"));//j2 eliminado
//		System.out.println(e1.datos("2-E"));//j2 ya no aparece
//		System.out.println(e1.datos("1-S"));//j1
//		System.out.println(e1.datos("3-A"));//j3
//		System.out.println("__________________________________");
//		
//		//borra judaor 2 devuelve false si es borrado con valor
//		System.out.println("-BORRAR DATOS CON VALUE-");
//		System.out.println(e1.borrar(j1));//j1 se elimina
//		System.out.println(e1.datos("1-S"));//j1 ya no aparece
//		System.out.println(e1.datos("3-A"));//j3
//		System.out.println("__________________________________");
//		
//		//deveulve jugadores segun la posicion que juegan
//		System.out.println(e1.consultaXPosicion(Posicion.ALERO));
		
		
	}

}

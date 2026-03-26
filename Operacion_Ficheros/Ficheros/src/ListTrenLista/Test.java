package ListTrenLista;

import ListTrenLista.Vagones.TipoTamanyo;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//CREACION DE METROS
		Metro metro1 = new Metro(1, 10);
		Metro metro2 = new Metro(2, 3);
		//CREACION DE VAGONES POR DEFECTO
		Vagones vagon1 = new Vagones(1, 30, 10, TipoTamanyo.SIMPLE);
		Vagones vagon2 = new Vagones(2, 60, 50, TipoTamanyo.DOBLE);
		Vagones vagon3 = new Vagones(3, 60, 15, TipoTamanyo.DOBLE);
		
		
		//COMPROBACION FLOTA atributo de clase metro
		System.out.println("NUMERO DE METROS: "+Metro.getFlota());
		
		//COMPROBACION CLASE METRO METRO1 Y METRO2
			//get y set id METRO
			System.out.println("ID METRO 1: "+metro1.getId());
			System.out.println("ID METRO 2: "+metro2.getId());
			metro1.setId(5000);
			System.out.println("ID METRO 1: "+metro1.getId());
			//get y set linea METRO
			System.out.println("LINEA METRO 1: "+metro1.getLinea());
			System.out.println("LINEA METRO 2: "+metro2.getLinea());
			metro1.setLinea(12);
			System.out.println("LINEA METRO 1: "+metro1.getLinea());
			
			//metodo aforoMaxmo, pasajerosActuales y alta ocupacion de METRO1 Y METRO2
				//metro1
				System.out.println("AFORO MAXIMO METRO 1: "+metro1.aforoMaximo());
				System.out.println("PASAJEROS ACTUALES METRO 1: "+metro1.pasajerosActuales());
				System.out.println("ALTA OCUPACION METRO 1: "+metro1.altaOcupacion());
				//metro2
				System.out.println("AFORO MAX METRO 2: "+metro2.aforoMaximo());
				System.out.println("PASAJEROS ACTUALES METRO 2: "+metro2.pasajerosActuales());
				System.out.println("ALTA OCUPACION METRO 2: "+metro2.altaOcupacion());
					//harcodeo el metro2 usando un cambio de vagones asi tambien compruebo si funciona el metodo setUnVagon
					System.out.println("¿SE PUEDE COLOCAR? "+metro2.setUnVagon(1, vagon1));
					System.out.println("¿SE PUEDE COLOCAR? "+metro2.setUnVagon(2, vagon2));
					System.out.println("¿SE PUEDE COLOCAR? "+metro2.setUnVagon(10, vagon3));
					System.out.println("¿SE PUEDE COLOCAR? "+metro2.setUnVagon(3, vagon3));
				//vuelvo a comprobar metro 2
				System.out.println("AFORO MAXIMO METRO 2: "+metro2.aforoMaximo());//150 despues de los cambios
				System.out.println("PASAJEROS METRO 2: "+metro2.pasajerosActuales());//75 despues de los cambios
				System.out.println("ALTA OCUPACION METRO 2: "+metro2.altaOcupacion());//false porque el 60% de 150 es 90
		
		//COMPROBACION CLASE VAGON DESDE VAGON UN VAGON DEL METRO1 Y NUESTRO VAGON1 CREADO
				//get y set id VAGON
				System.out.println("ID VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getId());
				System.out.println("ID VAGON 1 CREADO: "+vagon1.getId());
				metro1.getVagones()[0].setId(10);
				vagon1.setId(50);
				System.out.println("ID VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getId());
				System.out.println("ID VAGON 1 CREADO: "+vagon1.getId());
				//get y set tipo VAGON
				System.out.println("TIPO DE VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getTipo());
				System.out.println("TIPO DE VAGON 1 CREADO: "+vagon1.getTipo());
				metro1.getVagones()[0].setTipo(TipoTamanyo.SIMPLE);
				vagon1.setTipo(TipoTamanyo.DOBLE);
				System.out.println("TIPO DE VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getTipo());
				System.out.println("TIPO DE VAGON 1 CREADO: "+vagon1.getTipo());
				//get y set aforoMaximo VAGON
				System.out.println("AFORO MAXIMO VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getAforoMaximo());
				System.out.println("AFORO MAXIMO VAGON 1 CREADO: "+vagon1.getAforoMaximo());
				metro1.getVagones()[0].setAforoMaximo(30);
				vagon1.setAforoMaximo(60);
				System.out.println("AFORO MAXIMO VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getAforoMaximo());
				System.out.println("AFORO MAXIMO VAGON 1 CREADO: "+vagon1.getAforoMaximo());
				//get y set numPasajeros VAGON
				System.out.println("NUMERO PASAJEROS VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getNumPasajeros());
				System.out.println("NUMERO PASAJEROS VAGON 1 CREADO: "+vagon1.getNumPasajeros());
				metro1.getVagones()[0].setNumPasajeros(25);
				vagon1.setNumPasajeros(20);
				System.out.println("NUMERO PASAJEROS VAGON 1 DEL METRO 1: "+metro1.getVagones()[0].getNumPasajeros());
				System.out.println("NUMERO PASAJEROS VAGON 1 CREADO: "+vagon1.getNumPasajeros());
				

				

	}

}

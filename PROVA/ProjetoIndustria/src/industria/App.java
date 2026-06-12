package industria;

public class App {
	public static void main(String[] args) {
		MaquinaCorte maquinaCorte1 = new MaquinaCorte();
		
		maquinaCorte1.setNome("Cortadora CNC 01");
		maquinaCorte1.setSetor("Corte");
		maquinaCorte1.setStatus("Em operação");
		maquinaCorte1.setTipoCorte("Laser");
		
		System.out.println("      |_____MAQUINAS_____|\n\n");
		maquinaCorte1.exibirDados();
		System.out.println();
		
		MaquinaSolda maquinaSolda1 = new MaquinaSolda();
		
		maquinaSolda1.setNome("Soldadora MIG 02");
		maquinaSolda1.setSetor("Soldagem");
		maquinaSolda1.setStatus("Disponível");
		maquinaSolda1.setTipoSolda("MIG");
		
		maquinaSolda1.exibirDados();
		System.out.println();
		

	}

}
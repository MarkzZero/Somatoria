package controller;

public class indexController {

	public indexController() {
		super();
	}
	
	public double somatoria(int n) {
		//O código parará quando n for igual a 1.
		if(n == 1) {
			return 1.0;
		}else {
            // Para calcular a somatoria(n), somamos o termo atual 1/n
            // com o resultado da somatoria(n - 1), que representa a soma
            // de todos os termos anteriores.
			
			return (1.0/n) + somatoria(n-1);
		}
	}

}

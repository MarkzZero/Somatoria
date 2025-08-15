package view;
import controller.indexController;
public class index {

	public static void main(String[] args) {
		indexController index = new indexController();
		
		int n = 5;
		double s = index.somatoria(n);
		
		System.out.println("Total: "+ s);

	}

}

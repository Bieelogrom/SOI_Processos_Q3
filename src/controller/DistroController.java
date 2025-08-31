package controller;

public class DistroController {
	public DistroController() {
		super();
	}
	
	private String os() {
		return System.getProperty("os.name");
	}
	
	@SuppressWarnings("deprecation")
	public void exibeDistro() {
		String sistema_operacional = os();
		try {
			if(sistema_operacional.contains("Linux")) {
				Runtime.getRuntime().exec("cat /etc/os-release");
			}else {
				System.out.println("Você tá no "+os());
			}
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}
	}
}

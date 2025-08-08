
import java.util.ArrayList;

class Funcionarios {
    String nome;
    int horasTrabalhadas;
    
    public Funcionarios(String nome,int horasTrabalhadas) {
        this.nome = nome;
        this.horasTrabalhadas = horasTrabalhadas;
    }
}


public class Main {
	public static void main(String[] args) {
		ArrayList<Funcionarios> funcionario = new ArrayList<>();
		
		funcionario.add(new Funcionarios ("Arthur", 80 ));
		funcionario.add(new Funcionarios ("Vitor", 200 ));
		funcionario.add(new Funcionarios ("Mika", 45 ));
		funcionario.add(new Funcionarios ("Heloisa", 167));
		funcionario.add(new Funcionarios ("Kenai", 110 ));
		
		System.out.println("Funcionarios com mais de 160 horas Trabalhadas: ");
		
		int totalHoras = 0;
		for(Funcionarios funcionarios : funcionario) {
		    if(funcionarios.horasTrabalhadas > 160) {
		        System.out.println(funcionarios.nome + " Trabalhou " + funcionarios.horasTrabalhadas);
		    }
		    totalHoras += funcionarios.horasTrabalhadas;
		}
		
		int mediaHoras = (int) totalHoras / funcionario.size();
		System.out.println("\nO total de horas trabalhadas por todos o funcionarios e: " + totalHoras);
		System.out.println("Mpedia de horas: " + mediaHoras);
		
	}
}

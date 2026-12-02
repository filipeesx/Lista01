//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Scanner input = new Scanner(System.in);

double peso;
double altura;
double imc;
    System.out.println("Digite seu peso em kg");

    peso = input.nextDouble();

    System.out.println("digite sua altura em metros");
    altura = input.nextDouble();

    System.out.println("o imc do seu peso/altura é:" + peso / altura * altura);
    }
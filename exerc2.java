class Retangulo {
    private double altura = 1.0;
    private double largura = 1.0;

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0.0 && altura < 20.0) {
            this.altura = altura;
        }
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        if (largura > 0.0 && largura < 20.0) {
            this.largura = largura;
        }
    }

    public double calcularPerimetro() {
        return 2 * (altura + largura);
    }

    public double calcularArea() {
        return altura * largura;
    }
}

public class exerc2 {
    public static void main(String[] args) {
        Retangulo retangulo = new Retangulo();

        System.out.println("Altura padrão: " + retangulo.getAltura());
        System.out.println("Largura padrão: " + retangulo.getLargura());
        System.out.println("Área padrão: " + retangulo.calcularArea());
        System.out.println("Perímetro padrão: " + retangulo.calcularPerimetro());

        retangulo.setAltura(5.5);
        retangulo.setLargura(10.2);
        System.out.println("\nNova Altura: " + retangulo.getAltura());
        System.out.println("Nova Largura: " + retangulo.getLargura());
        System.out.println("Nova Área: " + retangulo.calcularArea());
        System.out.println("Novo Perímetro: " + retangulo.calcularPerimetro());

        retangulo.setAltura(25.0);
        retangulo.setLargura(-2.0);
        System.out.println("\nAltura após tentativa inválida: " + retangulo.getAltura());
        System.out.println("Largura após tentativa inválida: " + retangulo.getLargura());
    }
}

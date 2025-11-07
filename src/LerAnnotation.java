public class LerAnnotation {

    public static void main(String[] args) {

    Class<?> clazz = Tabela.class;

    if(clazz.isAnnotationPresent(TabelaAntc.class)) {
        TabelaAntc anotacao = clazz.getAnnotation(TabelaAntc.class);

        System.out.println("Valor da anotação TabelaAntc: " + anotacao.value());
    } else {
        System.out.println("A anotação TabelaAntc não está presente na classe " + clazz.getName());


    }
    }
}

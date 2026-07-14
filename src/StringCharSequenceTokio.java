/**
 *
 * ▪ StringCharSequenceTokio: admitir no construtor uma String e implementa
 * CharSequenceTokio sobre a String
 */
public class StringCharSequenceTokio implements CharSequenceTokio{
    private String texto;

    //Conctrutor
    public StringCharSequenceTokio(String texto){

        //evita null value
        if(texto == null){
            this.texto ="";
        }else {
            this.texto = texto;
        }
    }

    //retornar Tamanho
    @Override
    public int length(){
        return texto.length();
    }

    //retornar Caractere
    @Override
    public char charAt(int index){
        //verificar se o indice é valido
        if(index < 0 || index >= texto.length()){
            return 0;
        }
        return texto.charAt(index);
    }

    //retornar subsequência
    @Override
    public CharSequenceTokio subSequence(int start, int end){
        //validar indices
        if(start < 0|| end > texto.length() || start > end){
            return null;
        }
        // criar subtring
        String sub = texto.substring(start, end);

        //devolve novo objecto
        return new StringCharSequenceTokio(sub);
    }

    // converte para string
    @Override
    public String toString(){
        return texto;
    }

}

/**
 * ArrayCharSequenceTokio: admitir no construtor um array de chars e implementa
 * CharSequenceTokio com esse mesmo array.
 */

public class ArrayCharSequenceTokio implements CharSequenceTokio{
    private char[] array;
    /**
     * Contrutor
     * @param array de chars usado pela sequência
     */
    public ArrayCharSequenceTokio(char[] array){
        this.array = array;
    }

    //tamaho do array
    @Override
    public int length(){
        return array.length;
    }

    //Caracter no indice indicado "index"
    public char charAt(int index){
        if(index < 0 || index >= array.length){
            return 0;
        }
        return array[index];
    }

    //subString
    @Override
    public CharSequenceTokio subSequence(int start, int end){
        if(start < 0 || end < 0 || start > end || end > array.length ){
            return null;
        }
        char[] sub = new char[end - start];
        for (int i = start; i < end; i++){
            sub[i - start] = array[i];
        }
        return new ArrayCharSequenceTokio(sub);
    }

    //toString
    public String toString(){
        return new String(array);
    }
}

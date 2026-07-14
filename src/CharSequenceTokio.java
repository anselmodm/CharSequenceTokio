public interface CharSequenceTokio {
    /**
     * Devolve o tamanho da sequência.
     *
     * @return Número de chars que existem na sequencia.
     */
    int length();

    /**
     * <p>Devolve o char que se situa no índice indicado no index.
     * <p>Um índice válido pode ter valores entre 0 e length() - 1.
     * <p>Se o índice não é valido devolver o carácter 0 (char com valor zero) *
     *
     * @param index índice do char a ser devolvido.
     * @return o char localizado no index ou o char com valor zero se o índice esta incorreto.
     */
    char charAt(int index);

    /**
     * <p>Devolve uma nova CharSequenceTokio que é uma subsequencia da propria sequencia.
     * <p>A subsequencia começa no carácter situado na posição start e acaba no carácter
     * situado na posição end -1.
     * <p>Se start == end devolve CharSequenceTokio sem carácteres.
     * <p>Se start não é uma posição válida ou se end não é uma posição válida ou se
     * <p>start > end devolve um objeto nulo (null). *
     *
     * @param start É o índice de começo, incluído. * @param end É o índice de fim, excluído.
     * @return A subsequencia específica ou null se os indices não são validos.
     */
    CharSequenceTokio subSequence(int start, int end);

    /**
     * Devolve uma representação com forma de String da sequência de carácteres.
     * O tamanho da String é igual do tamanho da sequência.
     *
     * @return Uma String que contém exatamente a mesma sequencia de carácteres.
     */
    String toString();
}

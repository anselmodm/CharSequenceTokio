CharSequenceTokio

CharSequenceTokio is an interface that represents the behavior of a human-readable sequence of char elements. 
Its operation is similar to the Java CharSequence class, but since we slightly changed its behavior, 
we prefer to rename it CharSequenceTokio.

The methods included in CharSequenceTokio are:

▪ int length(): Returns the length of this character sequence.

▪ char charAt(int index): Returns the char located at the index indicated by index. If the index is not valid, 
the value zero is returned directly.

▪ CharSequenceTokio subSequence(int start, int end): Returns a new CharSequenceTokio that is a subsequence of 
this sequence. The subsequence starts at the character located at the start position and ends at the character 
located at the end - 1 position. If the positions are not valid, it returns a null object.

▪ public String toString(): Returns a String representation of the sequence of characters.

Defines two classes that implement the CharSequenceTokio interface:
ArrayCharSequenceTokio and StringSequenceTokio.
▪ ArrayCharSequenceTokio: accepts an array of chars in the constructor and implements CharSequenceTokio 
with that same array.

▪ StringCharSequenceTokio: accepts a String in the constructor and implements CharSequenceTokio on the String.

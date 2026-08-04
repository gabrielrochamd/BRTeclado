package br.dev.gabrielrocha.brteclado;

import java.util.Arrays;

import br.dev.gabrielrocha.brteclado.model.Key;
import br.dev.gabrielrocha.brteclado.model.Keyboard;
import br.dev.gabrielrocha.brteclado.model.Row;

public final class KeyboardFactory {

    private KeyboardFactory() {
    }

    public static Keyboard createAlphabet() {

        return new Keyboard(Arrays.asList(

                new Row(Arrays.asList(
                        new Key('Q',"Q"),
                        new Key('W',"W"),
                        new Key('E',"E"),
                        new Key('R',"R"),
                        new Key('T',"T"),
                        new Key('Y',"Y"),
                        new Key('U',"U"),
                        new Key('I',"I"),
                        new Key('O',"O"),
                        new Key('P',"P")
                )),

                new Row(Arrays.asList(
                        new Key('A',"A"),
                        new Key('S',"S"),
                        new Key('D',"D"),
                        new Key('F',"F"),
                        new Key('G',"G"),
                        new Key('H',"H"),
                        new Key('J',"J"),
                        new Key('K',"K"),
                        new Key('L',"L")
                )),

                new Row(Arrays.asList(
                        new Key(Key.CODE_SHIFT,"⇧",1.4f),
                        new Key('Z',"Z"),
                        new Key('X',"X"),
                        new Key('C',"C"),
                        new Key('V',"V"),
                        new Key('B',"B"),
                        new Key('N',"N"),
                        new Key('M',"M"),
                        new Key(Key.CODE_DELETE,"⌫",1.4f)
                )),

                new Row(Arrays.asList(
                        new Key(Key.CODE_SYMBOLS,"?123",1.5f),
                        new Key(',',","),
                        new Key(Key.CODE_SPACE,"",5f),
                        new Key('.',"."),
                        new Key(Key.CODE_ENTER,"↵",1.5f)
                ))
        ));
    }

    public static Keyboard createSymbols() {

        return new Keyboard(Arrays.asList(

                new Row(Arrays.asList(
                        new Key('1',"1"),
                        new Key('2',"2"),
                        new Key('3',"3"),
                        new Key('4',"4"),
                        new Key('5',"5"),
                        new Key('6',"6"),
                        new Key('7',"7"),
                        new Key('8',"8"),
                        new Key('9',"9"),
                        new Key('0',"0")
                )),

                new Row(Arrays.asList(
                        new Key('@',"@"),
                        new Key('#',"#"),
                        new Key('$',"$"),
                        new Key('%',"%"),
                        new Key('&',"&"),
                        new Key('*',"*"),
                        new Key('-',"-"),
                        new Key('+',"+"),
                        new Key('=',"=")
                )),

                new Row(Arrays.asList(
                        new Key(Key.CODE_ALPHA,"ABC",1.4f),
                        new Key('(',"("),
                        new Key(')',")"),
                        new Key('!',"!"),
                        new Key('?',"?",1f),
                        new Key('/',"/"),
                        new Key(':',":"),
                        new Key(Key.CODE_DELETE,"⌫",1.4f)
                )),

                new Row(Arrays.asList(
                        new Key(Key.CODE_NUMERIC,"123",1.5f),
                        new Key(',',","),
                        new Key(Key.CODE_SPACE,"",5f),
                        new Key('.',"."),
                        new Key(Key.CODE_ENTER,"↵",1.5f)
                ))
        ));
    }

    public static Keyboard createNumeric() {

        return new Keyboard(Arrays.asList(

                new Row(Arrays.asList(
                        new Key('7',"7"),
                        new Key('8',"8"),
                        new Key('9',"9")
                )),

                new Row(Arrays.asList(
                        new Key('4',"4"),
                        new Key('5',"5"),
                        new Key('6',"6")
                )),

                new Row(Arrays.asList(
                        new Key('1',"1"),
                        new Key('2',"2"),
                        new Key('3',"3")
                )),

                new Row(Arrays.asList(
                        new Key(Key.CODE_ALPHA,"ABC"),
                        new Key('0',"0"),
                        new Key(Key.CODE_DELETE,"⌫")
                ))
        ));
    }

}

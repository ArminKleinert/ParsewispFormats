package de.kleinert.parsewisp.peg;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PEGPrinterTest {
    /*
     * TODO: Tests for char-classes and ranges.
     */
    @Test
    void parens() {
        var p = PEG.parser("S <- \"a\" \"b\" / \"c\" \"d\"");
        Assertions.assertEquals(
                p.grammar(), PEG.parser(p.show()).grammar());

        var p2 = PEG.parser("S <- (\"a\" / \"b\") (\"c\" / \"d\")");
        Assertions.assertEquals(
                p2.grammar(), PEG.parser(p2.show()).grammar());
    }

    @Test
    void altToString() {
        var p = PEG.parser("S <- \"a\" / \"b\"");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void catToString() {
        var p = PEG.parser("S <- \"a\" \"b\"");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void epsToString() {
        var p = PEG.parser("S <- \"\"");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void lookToString() {
        var p = PEG.parser("S <- &\"a\" \"a\"*");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void negToString() {
        var p = PEG.parser("S <- !\"a\" \"b\"");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void ntToString() {
        var p = PEG.parser("S <- A\nA <- \"a\"");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void onceOrMoreToString() {
        var p = PEG.parser("S <- \"a\"+");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void optToString() {
        var p = PEG.parser("S <- \"a\"?");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void regexpToString() {
        var p = PEG.parser("S <- 'a'");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void literalToString() {
        var p = PEG.parser("S <- \"a\"");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }

    @Test
    void zeroOrMoreToString() {
        var p = PEG.parser("S <- \"a\"*");
        var text = p.show();
        var p2 = PEG.parser(text);
        Assertions.assertEquals(p.grammar(), p2.grammar());
    }
}
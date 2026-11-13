package de.kleinert.parsewisp;

import de.kleinert.parsewisp.parser.Parser;

public class PseudoAntlr {
    private PseudoAntlr() {}

    public static Parser baseParser() {
        var grammar = """
                
                """;
        return Parsewisp.parser(grammar);
    }
}

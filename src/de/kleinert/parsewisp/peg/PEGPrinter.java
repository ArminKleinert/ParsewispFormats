package de.kleinert.parsewisp.peg;

import de.kleinert.parsewisp.Sym;
import de.kleinert.parsewisp.grammar.GrammarPrinter;
import de.kleinert.parsewisp.parsing.EpsilonTerm;
import de.kleinert.parsewisp.parsing.RegexTerm;
import de.kleinert.parsewisp.parsing.Rule;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class PEGPrinter implements GrammarPrinter {

    @Override
    public @NotNull String productionToString(@NotNull Sym sym, @NotNull Rule rhs) {
        return sym.name() + " <- " + this.ruleToString(rhs);
    }

    @Override
    public @NotNull String regexpToString(@NotNull RegexTerm rule) {
        var pattern = rule.getRegexp().pattern();
        if (Objects.equals(".", pattern)) return ".";
        return "'" + escape(pattern, '\'') + "'";
    }

    @Override
    public @NotNull String epsToString(@NotNull EpsilonTerm rule) {
        return "\"\"";
    }
}

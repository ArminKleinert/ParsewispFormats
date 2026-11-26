package de.kleinert.parsewisp.abnf;

import de.kleinert.parsewisp.grammar.GrammarPrinter;
import de.kleinert.parsewisp.parsing.*;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Collectors;

public class ABNFPrinter implements GrammarPrinter {
    public ABNFPrinter() {
    }

    @Override
    public @NotNull String altToString(final @NotNull AlternationRule rule) {
        return rule.getRules().stream()
                .map(it -> parens(rule, it))
                .collect(Collectors.joining(" / "));
    }

    @Override
    public @NotNull String onceOrMoreToString(final @NotNull OnceOrMoreRule rule) {
        return "1*" + parens(rule, rule.getRule());
    }

    @Override
    public @NotNull String optToString(final @NotNull OptionalRule rule) {
        return "[ " + ruleToString(rule.getRule()) + " ]";
    }

    @Override
    public @NotNull String strTermToString(final @NotNull StringTerm rule) {
        var sb = new StringBuilder();
        if (!rule.isCaseInsensitive()) sb.append('%').append('s');
        sb.append('"').append(escape(rule.getString(), '"')).append('"');
        return sb.toString();
    }

    @Override
    public @NotNull String zeroOrMoreToString(final @NotNull ZeroOrMoreRule rule) {
        return "*" + parens(rule, rule.getRule());
    }

    @Override
    public @NotNull String epsToString(final @NotNull EpsilonTerm rule) {
        return "\"\"";
    }

    @Override
    public @NotNull String repToString(@NotNull VariableRepetitionRule rule) {
        var m = rule.getMin();
        var n = rule.getMax();

        var sb = new StringBuilder();

        if (m == n) sb.append(n);
        else {
            if (m != 0) sb.append(m);
            sb.append('*');
            if (n < Integer.MAX_VALUE) sb.append(n);
        }
        sb.append(' ');
        sb.append(parens(rule, rule.getRule()));

        return sb.toString();
    }
}

package defpackage;

import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: mD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5769mD2 {
    public static final C6534pH1 a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final Set d;
    public static final List e;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = new C6534pH1("^\\[\\s*shape\\s*:\\s*([a-zA-Z]+)\\s*(.*?)\\s*\\]$", enumC6784qH1);
        b = new C6534pH1("^\\[\\s*(?:image|img|picture|diagram)\\s*:\\s*(.+?)\\s*\\]$", enumC6784qH1);
        c = new C6534pH1("^\\d+[.)]\\s+(.*)$");
        d = AbstractC7835uU1.h("tan", "tanh", "text", "textbf", "textit", "texttt", "textrm", "textsf", "textsc", "tbinom", "tilde", "top", "triangle", "triangleq", "trianglelefteq", "times", "theta", "tau", "to", "tfrac", "therefore", "nabla", "ne", "neq", "neg", "newline", "nonumber", "notin", "nu", "nsubseteq", "nsupseteq", "nleq", "ngeq", "nmid", "nparallel", "nrightarrow", "nearrow", "nwarrow", "nicefrac", "nolimits", "nobreak");
        e = TK.m(new C1727Qp1("\\rightarrow", "→"), new C1727Qp1("\\leftarrow", "←"), new C1727Qp1("\\Rightarrow", "⇒"), new C1727Qp1("\\leftrightarrow", "↔"), new C1727Qp1("\\top", "⊤"), new C1727Qp1("\\to", "→"), new C1727Qp1("\\left", ""), new C1727Qp1("\\right", ""), new C1727Qp1("\\leq", "≤"), new C1727Qp1("\\le", "≤"), new C1727Qp1("\\geq", "≥"), new C1727Qp1("\\ge", "≥"), new C1727Qp1("\\newline", "\n"), new C1727Qp1("\\nonumber", ""), new C1727Qp1("\\neg", "¬"), new C1727Qp1("\\neq", "≠"), new C1727Qp1("\\ne", "≠"), new C1727Qp1("\\approx", "≈"), new C1727Qp1("\\equiv", "≡"), new C1727Qp1("\\propto", "∝"), new C1727Qp1("\\times", "×"), new C1727Qp1("\\div", "÷"), new C1727Qp1("\\cdot", "·"), new C1727Qp1("\\pm", "±"), new C1727Qp1("\\mp", "∓"), new C1727Qp1("\\infty", "∞"), new C1727Qp1("\\inf", "inf"), new C1727Qp1("\\partial", "∂"), new C1727Qp1("\\nabla", "∇"), new C1727Qp1("\\sum", "∑"), new C1727Qp1("\\prod", "∏"), new C1727Qp1("\\int", "∫"), new C1727Qp1("\\degree", "°"), new C1727Qp1("\\circ", "°"), new C1727Qp1("\\angle", "∠"), new C1727Qp1("\\triangle", "△"), new C1727Qp1("\\therefore", "∴"), new C1727Qp1("\\because", "∵"), new C1727Qp1("\\forall", "∀"), new C1727Qp1("\\exists", "∃"), new C1727Qp1("\\in", "∈"), new C1727Qp1("\\notin", "∉"), new C1727Qp1("\\subseteq", "⊆"), new C1727Qp1("\\subset", "⊂"), new C1727Qp1("\\supseteq", "⊇"), new C1727Qp1("\\supset", "⊃"), new C1727Qp1("\\cup", "∪"), new C1727Qp1("\\cap", "∩"), new C1727Qp1("\\alpha", "α"), new C1727Qp1("\\beta", "β"), new C1727Qp1("\\gamma", "γ"), new C1727Qp1("\\delta", "δ"), new C1727Qp1("\\epsilon", "ε"), new C1727Qp1("\\varepsilon", "ε"), new C1727Qp1("\\zeta", "ζ"), new C1727Qp1("\\eta", "η"), new C1727Qp1("\\theta", "θ"), new C1727Qp1("\\iota", "ι"), new C1727Qp1("\\kappa", "κ"), new C1727Qp1("\\lambda", "λ"), new C1727Qp1("\\mu", "μ"), new C1727Qp1("\\nu", "ν"), new C1727Qp1("\\xi", "ξ"), new C1727Qp1("\\rho", "ρ"), new C1727Qp1("\\sigma", "σ"), new C1727Qp1("\\tau", "τ"), new C1727Qp1("\\upsilon", "υ"), new C1727Qp1("\\phi", "φ"), new C1727Qp1("\\chi", "χ"), new C1727Qp1("\\psi", "ψ"), new C1727Qp1("\\omega", "ω"), new C1727Qp1("\\Gamma", "Γ"), new C1727Qp1("\\Delta", "Δ"), new C1727Qp1("\\Theta", "Θ"), new C1727Qp1("\\Lambda", "Λ"), new C1727Qp1("\\Xi", "Ξ"), new C1727Qp1("\\Pi", "Π"), new C1727Qp1("\\Sigma", "Σ"), new C1727Qp1("\\Phi", "Φ"), new C1727Qp1("\\Psi", "Ψ"), new C1727Qp1("\\Omega", "Ω"), new C1727Qp1("\\pi", "π"), new C1727Qp1("\\sqrt", "√"), new C1727Qp1("\\quad", "  "), new C1727Qp1("\\qquad", "    "), new C1727Qp1("\\ldots", "…"), new C1727Qp1("\\dots", "…"), new C1727Qp1("\\cdots", "…"));
    }

    public static String a(String str) {
        String sb;
        String sb2;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return obj;
        }
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(obj, "**", "", false), "__", "", false), "`", "", false);
        C3577dT0 a2 = YV2.a(Pattern.compile("\\*(\\S[^*]*\\S|\\S)\\*").matcher(s), 0, s);
        if (a2 == null) {
            sb = s.toString();
        } else {
            int length = s.length();
            StringBuilder sb3 = new StringBuilder(length);
            int i = 0;
            do {
                sb3.append((CharSequence) s, i, a2.b().N);
                sb3.append((CharSequence) a2.a().get(1));
                i = a2.b().O + 1;
                a2 = a2.c();
                if (i >= length) {
                    break;
                }
            } while (a2 != null);
            if (i < length) {
                sb3.append((CharSequence) s, i, length);
            }
            sb = sb3.toString();
        }
        C3577dT0 a3 = YV2.a(Pattern.compile("(?<![A-Za-z0-9])_(\\S[^_]*\\S|\\S)_(?![A-Za-z0-9])").matcher(sb), 0, sb);
        if (a3 == null) {
            sb2 = sb.toString();
        } else {
            int length2 = sb.length();
            StringBuilder sb4 = new StringBuilder(length2);
            int i2 = 0;
            do {
                sb4.append((CharSequence) sb, i2, a3.b().N);
                sb4.append((CharSequence) a3.a().get(1));
                i2 = a3.b().O + 1;
                a3 = a3.c();
                if (i2 >= length2) {
                    break;
                }
            } while (a3 != null);
            if (i2 < length2) {
                sb4.append((CharSequence) sb, i2, length2);
            }
            sb2 = sb4.toString();
        }
        int i3 = 0;
        for (int i4 = 0; i4 < sb2.length(); i4++) {
            if (sb2.charAt(i4) == '$') {
                i3++;
            }
        }
        if (i3 >= 2) {
            int i5 = 0;
            for (int i6 = 0; i6 < sb2.length(); i6++) {
                if (sb2.charAt(i6) == '$') {
                    i5++;
                }
            }
            if (i5 % 2 == 0) {
                sb2 = AbstractC2396Xa2.s(sb2, "$", "", false);
            }
        }
        return AbstractC1564Pa2.s0(Pattern.compile("[ \\t]{2,}").matcher(sb2).replaceAll(" ")).toString();
    }

    public static String b(int i, String str) {
        return a(AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.A(i, str), '#')).toString());
    }
}

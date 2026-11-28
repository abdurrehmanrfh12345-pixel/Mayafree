package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* renamed from: vJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8039vJ {
    public static final Set a = AbstractC7835uU1.h('}', '>', ';', ')', ']', '/', '\"', '\'', '`');
    public static final Set b = AbstractC7835uU1.h("css", "js", "mjs", "cjs", "jsx", "ts", "tsx", "kt", "kts", "java", "c", "h", "cpp", "hpp", "cc", "rs", "go", "php", "json");

    public static void a(String str, String str2, ArrayList arrayList) {
        String g = AbstractC1815Rl1.g("<", str2, "\\b");
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        int e = XT1.e(C6534pH1.c(new C6534pH1(g, enumC6784qH1), str));
        int e2 = XT1.e(C6534pH1.c(new C6534pH1(AbstractC1815Rl1.g("</", str2, "\\s*>"), enumC6784qH1), str));
        if (e > e2) {
            arrayList.add(new C7789uJ("unclosed-".concat(str2), AbstractC5894mj.m(AbstractC5894mj.q("<", e, str2, "> ", " baar khula par "), e2, " baar band hua - iske baad ka poora page browser me gayab ho jayega"), true));
        }
    }
}

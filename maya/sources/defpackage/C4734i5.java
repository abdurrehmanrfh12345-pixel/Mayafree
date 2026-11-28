package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: i5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4734i5 {
    public static final List a = TK.m("agent", "ejent", "ejant", "ajent", "aijent", "subagent", "mission", "mishan", "delegat");
    public static final List b = TK.m("background", "backgr", "baikgr", "baikagr", "bekgr", "bekagr");
    public static final List c = TK.m("peeche", "piche", "pichhe", "peechhe");
    public static final List d = TK.m("kar", "karo", "karte", "karti", "chala", "chalao", "se");
    public static final Set e = AbstractC7835uU1.h("mat", "mt", "nahi", "nahin", "nhi", "nai", "dont", "don", "not", "no", "never", "bina", "without", "band", "cancel", "rok", "roko", "stop", "hatao");
    public static final C3886ei f = new C3886ei();

    public static void a(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return;
        }
        C3886ei c3886ei = f;
        synchronized (c3886ei) {
            try {
                C4483h5 c4483h5 = (C4483h5) c3886ei.m();
                if (c4483h5 != null && currentTimeMillis - c4483h5.b <= 30000 && (AbstractC2396Xa2.u(obj, c4483h5.a, false) || AbstractC2396Xa2.u(c4483h5.a, obj, false))) {
                    c3886ei.p();
                }
                c3886ei.h(new C4483h5(currentTimeMillis, obj));
                while (true) {
                    C3886ei c3886ei2 = f;
                    if (c3886ei2.P > 8) {
                        c3886ei2.o();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* renamed from: sF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7276sF2 {
    public final C4804iM1 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    static {
        C7363sb1.t("WorkTimer");
    }

    public C7276sF2(C4804iM1 c4804iM1) {
        this.a = c4804iM1;
    }

    public final void a(SE2 se2) {
        synchronized (this.d) {
            try {
                if (((RunnableC7026rF2) this.b.remove(se2)) != null) {
                    C7363sb1 m = C7363sb1.m();
                    Objects.toString(se2);
                    m.getClass();
                    this.c.remove(se2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

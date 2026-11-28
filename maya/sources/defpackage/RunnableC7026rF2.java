package defpackage;

import java.util.Objects;

/* renamed from: rF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC7026rF2 implements Runnable {
    public final C7276sF2 N;
    public final SE2 O;

    public RunnableC7026rF2(C7276sF2 c7276sF2, SE2 se2) {
        this.N = c7276sF2;
        this.O = se2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.N.d) {
            try {
                if (((RunnableC7026rF2) this.N.b.remove(this.O)) != null) {
                    InterfaceC6777qF2 interfaceC6777qF2 = (InterfaceC6777qF2) this.N.c.remove(this.O);
                    if (interfaceC6777qF2 != null) {
                        SE2 se2 = this.O;
                        C7591tW c7591tW = (C7591tW) interfaceC6777qF2;
                        C7363sb1 m = C7363sb1.m();
                        Objects.toString(se2);
                        m.getClass();
                        c7591tW.U.execute(new RunnableC7341sW(c7591tW, 0));
                    }
                } else {
                    C7363sb1 m2 = C7363sb1.m();
                    Objects.toString(this.O);
                    m2.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

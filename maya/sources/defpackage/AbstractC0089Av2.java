package defpackage;

import java.util.Iterator;

/* renamed from: Av2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0089Av2 {
    public final C0193Bv2 a = new C0193Bv2();

    public final void a(C5558lN1 c5558lN1) {
        AutoCloseable autoCloseable;
        C0193Bv2 c0193Bv2 = this.a;
        if (c0193Bv2 != null) {
            if (c0193Bv2.d) {
                C0193Bv2.a(c5558lN1);
                return;
            }
            synchronized (c0193Bv2.a) {
                autoCloseable = (AutoCloseable) c0193Bv2.b.put("androidx.lifecycle.savedstate.vm.tag", c5558lN1);
            }
            C0193Bv2.a(autoCloseable);
        }
    }

    public final void b() {
        C0193Bv2 c0193Bv2 = this.a;
        if (c0193Bv2 != null && !c0193Bv2.d) {
            c0193Bv2.d = true;
            synchronized (c0193Bv2.a) {
                try {
                    Iterator it = c0193Bv2.b.values().iterator();
                    while (it.hasNext()) {
                        C0193Bv2.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = c0193Bv2.c.iterator();
                    while (it2.hasNext()) {
                        C0193Bv2.a((AutoCloseable) it2.next());
                    }
                    c0193Bv2.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c();
    }

    public void c() {
    }
}

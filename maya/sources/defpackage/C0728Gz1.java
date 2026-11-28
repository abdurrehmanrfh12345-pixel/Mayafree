package defpackage;

import java.io.File;

/* renamed from: Gz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0728Gz1 {
    public final File a;
    public final Object b = new Object();
    public volatile boolean c;

    public C0728Gz1(File file) {
        this.a = file;
    }

    public final C0308Cy1 a() {
        C0308Cy1 c0308Cy1;
        synchronized (this.b) {
            try {
                C1074Ki c = T03.c(this.a, C5690lu1.e0);
                this.c = T03.d(c);
                String str = c.a;
                if (str != null) {
                    c0308Cy1 = JS2.a(str);
                    if (c0308Cy1 == null) {
                    }
                }
                c0308Cy1 = new C0308Cy1();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0308Cy1;
    }

    public final void b(C0308Cy1 c0308Cy1) {
        synchronized (this.b) {
            boolean z = this.c;
            boolean z2 = c0308Cy1.a == null && c0308Cy1.b.isEmpty() && c0308Cy1.c.isEmpty() && c0308Cy1.d.isEmpty() && c0308Cy1.e.isEmpty();
            if (z && z2) {
                return;
            }
            if (AbstractC4084fU2.j(this.a, JS2.b(c0308Cy1))) {
                this.c = false;
            }
        }
    }
}

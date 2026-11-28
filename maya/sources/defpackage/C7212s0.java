package defpackage;

/* renamed from: s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7212s0 extends BQ2 {
    @Override // defpackage.BQ2
    public final boolean a(AbstractC7712u0 abstractC7712u0, C6713q0 c6713q0, C6713q0 c6713q02) {
        synchronized (abstractC7712u0) {
            try {
                if (abstractC7712u0.O != c6713q0) {
                    return false;
                }
                abstractC7712u0.O = c6713q02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.BQ2
    public final boolean b(AbstractC7712u0 abstractC7712u0, Object obj, Object obj2) {
        synchronized (abstractC7712u0) {
            try {
                if (abstractC7712u0.N != obj) {
                    return false;
                }
                abstractC7712u0.N = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.BQ2
    public final boolean c(AbstractC7712u0 abstractC7712u0, C7462t0 c7462t0, C7462t0 c7462t02) {
        synchronized (abstractC7712u0) {
            try {
                if (abstractC7712u0.P != c7462t0) {
                    return false;
                }
                abstractC7712u0.P = c7462t02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.BQ2
    public final void f(C7462t0 c7462t0, C7462t0 c7462t02) {
        c7462t0.b = c7462t02;
    }

    @Override // defpackage.BQ2
    public final void g(C7462t0 c7462t0, Thread thread) {
        c7462t0.a = thread;
    }
}

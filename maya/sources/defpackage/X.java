package defpackage;

/* loaded from: classes.dex */
public final class X extends AbstractC8320wQ2 {
    @Override // defpackage.AbstractC8320wQ2
    public final boolean b(Z z, U u, U u2) {
        synchronized (z) {
            try {
                if (z.O != u) {
                    return false;
                }
                z.O = u2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC8320wQ2
    public final boolean c(Z z, Object obj, Object obj2) {
        synchronized (z) {
            try {
                if (z.N != obj) {
                    return false;
                }
                z.N = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC8320wQ2
    public final boolean d(Z z, Y y, Y y2) {
        synchronized (z) {
            try {
                if (z.P != y) {
                    return false;
                }
                z.P = y2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC8320wQ2
    public final void e(Y y, Y y2) {
        y.b = y2;
    }

    @Override // defpackage.AbstractC8320wQ2
    public final void f(Y y, Thread thread) {
        y.a = thread;
    }
}

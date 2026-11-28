package defpackage;

/* renamed from: vU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8085vU1 extends Z {
    public final boolean j(Object obj) {
        if (obj == null) {
            obj = Z.T;
        }
        if (!Z.S.c(this, null, obj)) {
            return false;
        }
        Z.c(this);
        return true;
    }

    public final boolean k(Throwable th) {
        if (!Z.S.c(this, null, new T(th))) {
            return false;
        }
        Z.c(this);
        return true;
    }

    public final boolean l(InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0) {
        T t;
        interfaceFutureC8790yJ0.getClass();
        Object obj = this.N;
        if (obj == null) {
            if (interfaceFutureC8790yJ0.isDone()) {
                if (!Z.S.c(this, null, Z.f(interfaceFutureC8790yJ0))) {
                    return false;
                }
                Z.c(this);
            } else {
                W w = new W(this, interfaceFutureC8790yJ0);
                if (Z.S.c(this, null, w)) {
                    try {
                        interfaceFutureC8790yJ0.a(w, EnumC5350kY.N);
                    } catch (Throwable th) {
                        try {
                            t = new T(th);
                        } catch (Throwable unused) {
                            t = T.b;
                        }
                        Z.S.c(this, w, t);
                    }
                } else {
                    obj = this.N;
                }
            }
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        interfaceFutureC8790yJ0.cancel(((Q) obj).a);
        return false;
    }
}

package defpackage;

/* renamed from: mg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5885mg2 {
    public final C2966b13 a = new C2966b13();

    public C5885mg2() {
    }

    public final boolean a(Exception exc) {
        C2966b13 c2966b13 = this.a;
        c2966b13.getClass();
        AbstractC8082vT2.l(exc, "Exception must not be null");
        synchronized (c2966b13.a) {
            try {
                if (c2966b13.c) {
                    return false;
                }
                c2966b13.c = true;
                c2966b13.f = exc;
                c2966b13.b.z(c2966b13);
                return true;
            } finally {
            }
        }
    }

    public C5885mg2(C9126ze2 c9126ze2) {
        C1121Kt2 c1121Kt2 = new C1121Kt2(this);
        c9126ze2.getClass();
        C1121Kt2 c1121Kt22 = new C1121Kt2(c1121Kt2);
        ((C2966b13) c9126ze2.O).b(AbstractC6135ng2.a, c1121Kt22);
    }
}

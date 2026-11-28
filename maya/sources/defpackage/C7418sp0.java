package defpackage;

import java.io.IOException;

/* renamed from: sp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7418sp0 extends AbstractC5385kg2 {
    public final /* synthetic */ C7668tp0 e;
    public final /* synthetic */ boolean f = false;
    public final /* synthetic */ C8585xU1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7418sp0(String str, C7668tp0 c7668tp0, C8585xU1 c8585xU1) {
        super(str, true);
        this.e = c7668tp0;
        this.g = c8585xU1;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, UG1] */
    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        int i;
        long a;
        C0791Hp0[] c0791Hp0Arr;
        C7668tp0 c7668tp0 = this.e;
        boolean z = this.f;
        C8585xU1 c8585xU1 = this.g;
        ?? obj = new Object();
        C0063Ap0 c0063Ap0 = c7668tp0.O;
        synchronized (c0063Ap0.l0) {
            synchronized (c0063Ap0) {
                try {
                    C8585xU1 c8585xU12 = c0063Ap0.f0;
                    if (!z) {
                        C8585xU1 c8585xU13 = new C8585xU1();
                        for (int i2 = 0; i2 < 10; i2++) {
                            if (((1 << i2) & c8585xU12.a) != 0) {
                                c8585xU13.b(i2, c8585xU12.b[i2]);
                            }
                        }
                        for (int i3 = 0; i3 < 10; i3++) {
                            if (((1 << i3) & c8585xU1.a) != 0) {
                                c8585xU13.b(i3, c8585xU1.b[i3]);
                            }
                        }
                        c8585xU1 = c8585xU13;
                    }
                    obj.N = c8585xU1;
                    a = c8585xU1.a() - c8585xU12.a();
                    if (a != 0 && !c0063Ap0.P.isEmpty()) {
                        c0791Hp0Arr = (C0791Hp0[]) c0063Ap0.P.values().toArray(new C0791Hp0[0]);
                        c0063Ap0.f0 = (C8585xU1) obj.N;
                        c0063Ap0.X.c(new C6919qp0(c0063Ap0.Q + " onSettings", c0063Ap0, obj, 0), 0L);
                    }
                    c0791Hp0Arr = null;
                    c0063Ap0.f0 = (C8585xU1) obj.N;
                    c0063Ap0.X.c(new C6919qp0(c0063Ap0.Q + " onSettings", c0063Ap0, obj, 0), 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                c0063Ap0.l0.c((C8585xU1) obj.N);
            } catch (IOException e) {
                c0063Ap0.c(2, 2, e);
            }
        }
        if (c0791Hp0Arr == null) {
            return -1L;
        }
        for (C0791Hp0 c0791Hp0 : c0791Hp0Arr) {
            synchronized (c0791Hp0) {
                c0791Hp0.f += a;
                if (a > 0) {
                    c0791Hp0.notifyAll();
                }
            }
        }
        return -1L;
    }
}

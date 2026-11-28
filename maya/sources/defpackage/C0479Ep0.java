package defpackage;

/* renamed from: Ep0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0479Ep0 implements InterfaceC4856iZ1 {
    public final boolean N;
    public final C1945Ss O = new Object();
    public boolean P;
    public final /* synthetic */ C0791Hp0 Q;

    /* JADX WARN: Type inference failed for: r1v1, types: [Ss, java.lang.Object] */
    public C0479Ep0(C0791Hp0 c0791Hp0, boolean z) {
        this.Q = c0791Hp0;
        this.N = z;
    }

    public final void c(boolean z) {
        long min;
        boolean z2;
        C0791Hp0 c0791Hp0 = this.Q;
        synchronized (c0791Hp0) {
            c0791Hp0.l.i();
            while (c0791Hp0.e >= c0791Hp0.f && !this.N && !this.P) {
                try {
                    synchronized (c0791Hp0) {
                        int i = c0791Hp0.m;
                        if (i != 0) {
                            break;
                        } else {
                            c0791Hp0.j();
                        }
                    }
                } finally {
                    c0791Hp0.l.m();
                }
            }
            c0791Hp0.l.m();
            c0791Hp0.b();
            min = Math.min(c0791Hp0.f - c0791Hp0.e, this.O.O);
            c0791Hp0.e += min;
            z2 = z && min == this.O.O;
        }
        this.Q.l.i();
        try {
            C0791Hp0 c0791Hp02 = this.Q;
            c0791Hp02.b.z(c0791Hp02.a, z2, this.O, min);
        } finally {
            c0791Hp0 = this.Q;
        }
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        C0791Hp0 c0791Hp0 = this.Q;
        byte[] bArr = AbstractC1013Js2.a;
        synchronized (c0791Hp0) {
            if (this.P) {
                return;
            }
            synchronized (c0791Hp0) {
                z = c0791Hp0.m == 0;
            }
            C0791Hp0 c0791Hp02 = this.Q;
            if (!c0791Hp02.j.N) {
                if (this.O.O > 0) {
                    while (this.O.O > 0) {
                        c(true);
                    }
                } else if (z) {
                    c0791Hp02.b.z(c0791Hp02.a, true, null, 0L);
                }
            }
            synchronized (this.Q) {
                this.P = true;
            }
            this.Q.b.flush();
            this.Q.a();
        }
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final C3655dm2 f() {
        return this.Q.l;
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final void flush() {
        C0791Hp0 c0791Hp0 = this.Q;
        byte[] bArr = AbstractC1013Js2.a;
        synchronized (c0791Hp0) {
            c0791Hp0.b();
        }
        while (this.O.O > 0) {
            c(false);
            this.Q.b.flush();
        }
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        byte[] bArr = AbstractC1013Js2.a;
        C1945Ss c1945Ss2 = this.O;
        c1945Ss2.j(c1945Ss, j);
        while (c1945Ss2.O >= 16384) {
            c(false);
        }
    }
}

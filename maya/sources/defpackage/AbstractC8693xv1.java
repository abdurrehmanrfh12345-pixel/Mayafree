package defpackage;

/* renamed from: xv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8693xv1 {
    public int N;
    public int O;
    public long P = OX2.a(0, 0);
    public long Q = AbstractC8943yv1.a;
    public long R = 0;

    public Object i() {
        return null;
    }

    public abstract int j0(C0683Go0 c0683Go0);

    public int l0() {
        return (int) (this.P & 4294967295L);
    }

    public int m0() {
        return (int) (this.P >> 32);
    }

    public final void n0() {
        this.N = BU2.l((int) (this.P >> 32), JQ.k(this.Q), JQ.i(this.Q));
        int l = BU2.l((int) (this.P & 4294967295L), JQ.j(this.Q), JQ.h(this.Q));
        this.O = l;
        int i = this.N;
        long j = this.P;
        this.R = MX2.a((i - ((int) (j >> 32))) / 2, (l - ((int) (j & 4294967295L))) / 2);
    }

    public abstract void p0(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0);

    public final void q0(long j) {
        if (C0411Dy0.a(this.P, j)) {
            return;
        }
        this.P = j;
        n0();
    }

    public final void s0(long j) {
        if (JQ.c(this.Q, j)) {
            return;
        }
        this.Q = j;
        n0();
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class TK1 implements PW {
    public int N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public long U;
    public long V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public long a0;
    public InterfaceC5352kY1 b0;
    public boolean c0;
    public int d0;
    public long e0;
    public PW f0;
    public HD0 g0;
    public AbstractC3661do1 h0;

    @Override // defpackage.PW
    public final float a() {
        return this.f0.a();
    }

    public final void b(float f) {
        if (this.Q == f) {
            return;
        }
        this.N |= 4;
        this.Q = f;
    }

    public final void c(long j) {
        if (ZK.c(this.U, j)) {
            return;
        }
        this.N |= 64;
        this.U = j;
    }

    public final void e(boolean z) {
        if (this.c0 != z) {
            this.N |= 16384;
            this.c0 = z;
        }
    }

    public final void f(int i) {
        if (C8499x9.p(this.d0, i)) {
            return;
        }
        this.N |= 32768;
        this.d0 = i;
    }

    public final void g(float f) {
        if (this.Y == f) {
            return;
        }
        this.N |= 1024;
        this.Y = f;
    }

    public final void h(float f) {
        if (this.O == f) {
            return;
        }
        this.N |= 1;
        this.O = f;
    }

    public final void i(float f) {
        if (this.P == f) {
            return;
        }
        this.N |= 2;
        this.P = f;
    }

    public final void k(float f) {
        if (this.T == f) {
            return;
        }
        this.N |= 32;
        this.T = f;
    }

    public final void l(InterfaceC5352kY1 interfaceC5352kY1) {
        if (TX2.b(this.b0, interfaceC5352kY1)) {
            return;
        }
        this.N |= 8192;
        this.b0 = interfaceC5352kY1;
    }

    public final void m(long j) {
        if (ZK.c(this.V, j)) {
            return;
        }
        this.N |= 128;
        this.V = j;
    }

    @Override // defpackage.PW
    public final float n() {
        return this.f0.n();
    }

    public final void p(long j) {
        if (C0269Co2.a(this.a0, j)) {
            return;
        }
        this.N |= 4096;
        this.a0 = j;
    }

    public final void q(float f) {
        if (this.R == f) {
            return;
        }
        this.N |= 8;
        this.R = f;
    }

    public final void t(float f) {
        if (this.S == f) {
            return;
        }
        this.N |= 16;
        this.S = f;
    }
}

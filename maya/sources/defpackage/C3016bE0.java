package defpackage;

/* renamed from: bE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3016bE0 {
    public final UD0 a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public boolean o;
    public boolean p;
    public int q;
    public ZD0 s;
    public int c = 5;
    public final C2765aE0 r = new C2765aE0(this);
    public long t = I03.b(0, 0, 15);
    public final C7450sx0 u = new C7450sx0(this, 3);

    public C3016bE0(UD0 ud0) {
        this.a = ud0;
    }

    public final AbstractC8883yg1 a() {
        return (AbstractC8883yg1) this.a.j0.d;
    }

    public final void b(int i) {
        int i2 = this.n;
        this.n = i;
        if ((i2 == 0) != (i == 0)) {
            UD0 s = this.a.s();
            C3016bE0 c3016bE0 = s != null ? s.k0 : null;
            if (c3016bE0 != null) {
                if (i == 0) {
                    c3016bE0.b(c3016bE0.n - 1);
                } else {
                    c3016bE0.b(c3016bE0.n + 1);
                }
            }
        }
    }

    public final void c(int i) {
        int i2 = this.q;
        this.q = i;
        if ((i2 == 0) != (i == 0)) {
            UD0 s = this.a.s();
            C3016bE0 c3016bE0 = s != null ? s.k0 : null;
            if (c3016bE0 != null) {
                if (i == 0) {
                    c3016bE0.c(c3016bE0.q - 1);
                } else {
                    c3016bE0.c(c3016bE0.q + 1);
                }
            }
        }
    }

    public final void d(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.l) {
                b(this.n + 1);
            } else {
                if (z || this.l) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void e(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (z && !this.m) {
                b(this.n + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void f(boolean z) {
        if (this.p != z) {
            this.p = z;
            if (z && !this.o) {
                c(this.q + 1);
            } else {
                if (z || this.o) {
                    return;
                }
                c(this.q - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.o != z) {
            this.o = z;
            if (z && !this.p) {
                c(this.q + 1);
            } else {
                if (z || this.p) {
                    return;
                }
                c(this.q - 1);
            }
        }
    }

    public final void h() {
        C2765aE0 c2765aE0 = this.r;
        Object obj = c2765aE0.e0;
        UD0 ud0 = this.a;
        C3016bE0 c3016bE0 = c2765aE0.u0;
        if ((obj != null || c3016bE0.a().i() != null) && c2765aE0.d0) {
            c2765aE0.d0 = false;
            c2765aE0.e0 = c3016bE0.a().i();
            UD0 s = ud0.s();
            if (s != null) {
                UD0.U(s, false, 7);
            }
        }
        ZD0 zd0 = this.s;
        if (zd0 != null) {
            Object obj2 = zd0.j0;
            C3016bE0 c3016bE02 = zd0.l0;
            if (!(obj2 == null && c3016bE02.a().X0().Y.i() == null) && zd0.i0) {
                zd0.i0 = false;
                zd0.j0 = c3016bE02.a().X0().Y.i();
                if (RY2.b(ud0)) {
                    UD0 s2 = ud0.s();
                    if (s2 != null) {
                        UD0.U(s2, false, 7);
                        return;
                    }
                    return;
                }
                UD0 s3 = ud0.s();
                if (s3 != null) {
                    UD0.S(s3, false, 7);
                }
            }
        }
    }
}

package defpackage;

/* renamed from: bE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3018bE2 {
    public final C5523lE2 a;
    public C0095Ax0[] b;

    public AbstractC3018bE2() {
        this(new C5523lE2());
    }

    public final void a() {
        C0095Ax0[] c0095Ax0Arr = this.b;
        if (c0095Ax0Arr != null) {
            C0095Ax0 c0095Ax0 = c0095Ax0Arr[0];
            C0095Ax0 c0095Ax02 = c0095Ax0Arr[1];
            C5523lE2 c5523lE2 = this.a;
            if (c0095Ax02 == null) {
                c0095Ax02 = c5523lE2.a.f(2);
            }
            if (c0095Ax0 == null) {
                c0095Ax0 = c5523lE2.a.f(1);
            }
            g(C0095Ax0.a(c0095Ax0, c0095Ax02));
            C0095Ax0 c0095Ax03 = this.b[4];
            if (c0095Ax03 != null) {
                f(c0095Ax03);
            }
            C0095Ax0 c0095Ax04 = this.b[5];
            if (c0095Ax04 != null) {
                d(c0095Ax04);
            }
            C0095Ax0 c0095Ax05 = this.b[6];
            if (c0095Ax05 != null) {
                h(c0095Ax05);
            }
        }
    }

    public abstract C5523lE2 b();

    public void c(int i, C0095Ax0 c0095Ax0) {
        char c;
        if (this.b == null) {
            this.b = new C0095Ax0[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                C0095Ax0[] c0095Ax0Arr = this.b;
                if (i2 != 1) {
                    c = 2;
                    if (i2 == 2) {
                        c = 1;
                    } else if (i2 != 4) {
                        c = '\b';
                        if (i2 == 8) {
                            c = 3;
                        } else if (i2 == 16) {
                            c = 4;
                        } else if (i2 == 32) {
                            c = 5;
                        } else if (i2 == 64) {
                            c = 6;
                        } else if (i2 == 128) {
                            c = 7;
                        } else if (i2 != 256) {
                            throw new IllegalArgumentException(AbstractC4244g8.j("type needs to be >= FIRST and <= LAST, type=", i2));
                        }
                    }
                } else {
                    c = 0;
                }
                c0095Ax0Arr[c] = c0095Ax0;
            }
        }
    }

    public void d(C0095Ax0 c0095Ax0) {
    }

    public abstract void e(C0095Ax0 c0095Ax0);

    public void f(C0095Ax0 c0095Ax0) {
    }

    public abstract void g(C0095Ax0 c0095Ax0);

    public void h(C0095Ax0 c0095Ax0) {
    }

    public AbstractC3018bE2(C5523lE2 c5523lE2) {
        this.a = c5523lE2;
    }
}

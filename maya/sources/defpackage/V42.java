package defpackage;

/* loaded from: classes.dex */
public abstract class V42 {
    public Z42 a;
    public int b;
    public boolean c;
    public int d;

    public V42(int i, Z42 z42) {
        int i2;
        int numberOfTrailingZeros;
        this.a = z42;
        this.b = i;
        if (i != 0) {
            Z42 e = e();
            C0556Fi1 c0556Fi1 = AbstractC2731a52.a;
            int[] iArr = e.Q;
            if (iArr != null) {
                i = iArr[0];
            } else {
                long j = e.O;
                int i3 = e.P;
                if (j != 0) {
                    numberOfTrailingZeros = Long.numberOfTrailingZeros(j);
                } else {
                    long j2 = e.N;
                    if (j2 != 0) {
                        i3 += 64;
                        numberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
                    }
                }
                i = numberOfTrailingZeros + i3;
            }
            synchronized (AbstractC2731a52.b) {
                i2 = AbstractC2731a52.e.a(i);
            }
        } else {
            i2 = -1;
        }
        this.d = i2;
    }

    public static void p(V42 v42) {
        AbstractC2731a52.a.x(v42);
    }

    public final void a() {
        synchronized (AbstractC2731a52.b) {
            b();
            o();
        }
    }

    public void b() {
        AbstractC2731a52.c = AbstractC2731a52.c.e(d());
    }

    public abstract void c();

    public int d() {
        return this.b;
    }

    public Z42 e() {
        return this.a;
    }

    public abstract InterfaceC0543Ff0 f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract InterfaceC0543Ff0 i();

    public final V42 j() {
        C0556Fi1 c0556Fi1 = AbstractC2731a52.a;
        V42 v42 = (V42) c0556Fi1.g();
        c0556Fi1.x(this);
        return v42;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(S92 s92);

    public void o() {
        int i = this.d;
        if (i >= 0) {
            AbstractC2731a52.u(i);
            this.d = -1;
        }
    }

    public void q(int i) {
        this.b = i;
    }

    public void r(Z42 z42) {
        this.a = z42;
    }

    public void s(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot".toString());
    }

    public abstract V42 t(InterfaceC0543Ff0 interfaceC0543Ff0);
}

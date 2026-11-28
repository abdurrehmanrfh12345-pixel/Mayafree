package defpackage;

/* renamed from: dx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3696dx0 {
    public final C2199Vd1 a = new C2199Vd1(new C2945ax0[16]);
    public final C3419cq1 b;
    public long c;
    public final C3419cq1 d;

    public C3696dx0() {
        Boolean bool = Boolean.FALSE;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.b = AbstractC6217o03.g(bool, c7562tO2);
        this.c = Long.MIN_VALUE;
        this.d = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
    }

    public final void a(int i, TO to) {
        int i2;
        to.d0(-318043801);
        if ((i & 6) == 0) {
            i2 = (to.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                to.b0(1719915818);
                boolean i3 = to.i(this);
                Object Q2 = to.Q();
                if (i3 || Q2 == c0767Hj0) {
                    Q2 = new C3446cx0(interfaceC1367Nd1, this, null);
                    to.l0(Q2);
                }
                AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, this);
                to.r(false);
            } else {
                to.b0(1721436120);
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(this, i, 9);
        }
    }
}

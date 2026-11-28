package defpackage;

/* renamed from: zm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9157zm1 extends AbstractC2651Zm1 {
    public static final C9157zm1 c = new AbstractC2651Zm1(0, 2, 1);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        int i;
        C0203By0 c0203By0 = (C0203By0) nk.d(0);
        int c2 = c6721q12.c((C3245c9) nk.d(1));
        ZE2.j(c6721q12.t < c2);
        AbstractC5567lP2.c(c6721q12, interfaceC1693Qh, c2);
        int i2 = c6721q12.t;
        int i3 = c6721q12.v;
        while (i3 >= 0) {
            if (PZ2.l(c6721q12.p(i3), c6721q12.b)) {
                break;
            } else {
                i3 = c6721q12.z(i3, c6721q12.b);
            }
        }
        int i4 = i3 + 1;
        int i5 = 0;
        while (i4 < i2) {
            if (c6721q12.r(i2, i4)) {
                if (PZ2.l(c6721q12.p(i4), c6721q12.b)) {
                    i5 = 0;
                }
                i4++;
            } else {
                i5 += PZ2.l(c6721q12.p(i4), c6721q12.b) ? 1 : PZ2.n(c6721q12.p(i4), c6721q12.b);
                i4 += c6721q12.q(i4);
            }
        }
        while (true) {
            i = c6721q12.t;
            if (i >= c2) {
                break;
            }
            if (c6721q12.r(c2, i)) {
                int i6 = c6721q12.t;
                if (i6 < c6721q12.u) {
                    if (PZ2.l(c6721q12.p(i6), c6721q12.b)) {
                        interfaceC1693Qh.b(c6721q12.y(c6721q12.t));
                        i5 = 0;
                    }
                }
                c6721q12.K();
            } else {
                i5 += c6721q12.F();
            }
        }
        ZE2.j(i == c2);
        c0203By0.a = i5;
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        return AbstractC4315gP2.f(i, 0) ? "effectiveNodeIndexOut" : AbstractC4315gP2.f(i, 1) ? "anchor" : super.c(i);
    }
}

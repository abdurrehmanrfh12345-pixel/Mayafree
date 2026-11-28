package defpackage;

/* renamed from: Um1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2131Um1 extends AbstractC2651Zm1 {
    public static final C2131Um1 c = new AbstractC2651Zm1(1, 0, 2);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        int c2 = nk.c(0);
        int o = c6721q12.o();
        int i = c6721q12.v;
        int H = c6721q12.H(c6721q12.p(i), c6721q12.b);
        int f = c6721q12.f(c6721q12.p(i + 1), c6721q12.b);
        for (int max = Math.max(H, f - c2); max < f; max++) {
            Object obj = c6721q12.c[c6721q12.g(max)];
            if (obj instanceof JI1) {
                xo.j(((JI1) obj).a, o - max, -1, -1);
            } else if (obj instanceof C5276kF1) {
                ((C5276kF1) obj).c();
            }
        }
        ZE2.j(c2 > 0);
        int i2 = c6721q12.v;
        int H2 = c6721q12.H(c6721q12.p(i2), c6721q12.b);
        int f2 = c6721q12.f(c6721q12.p(i2 + 1), c6721q12.b) - c2;
        ZE2.j(f2 >= H2);
        c6721q12.E(f2, c2, i2);
        int i3 = c6721q12.i;
        if (i3 >= H2) {
            c6721q12.i = i3 - c2;
        }
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String b(int i) {
        return AbstractC3813eP2.a(i, 0) ? "count" : super.b(i);
    }
}

package defpackage;

import java.util.ArrayList;

/* renamed from: um1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7907um1 extends AbstractC2651Zm1 {
    public static final C7907um1 c = new AbstractC2651Zm1(0, 2, 1);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        C3245c9 c3245c9 = (C3245c9) nk.d(0);
        Object d = nk.d(1);
        if (d instanceof JI1) {
            ((ArrayList) xo.c).add(((JI1) d).a);
        }
        if (c6721q12.n != 0) {
            ZE2.c("Can only append a slot if not current inserting");
            throw null;
        }
        int i = c6721q12.i;
        int i2 = c6721q12.j;
        int c2 = c6721q12.c(c3245c9);
        int f = c6721q12.f(c6721q12.p(c2 + 1), c6721q12.b);
        c6721q12.i = f;
        c6721q12.j = f;
        c6721q12.t(1, c2);
        if (i >= f) {
            i++;
            i2++;
        }
        c6721q12.c[f] = d;
        c6721q12.i = i;
        c6721q12.j = i2;
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String c(int i) {
        return AbstractC4315gP2.f(i, 0) ? "anchor" : AbstractC4315gP2.f(i, 1) ? "value" : super.c(i);
    }
}

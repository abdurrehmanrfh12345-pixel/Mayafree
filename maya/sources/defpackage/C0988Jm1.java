package defpackage;

import java.util.ArrayList;

/* renamed from: Jm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0988Jm1 extends AbstractC2651Zm1 {
    public static final C0988Jm1 c = new AbstractC2651Zm1(1, 0, 2);

    @Override // defpackage.AbstractC2651Zm1
    public final void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        C3245c9 c3245c9;
        int c2;
        int c3 = nk.c(0);
        if (!(c6721q12.n == 0)) {
            ZE2.c("Cannot move a group while inserting");
            throw null;
        }
        if (!(c3 >= 0)) {
            ZE2.c("Parameter offset is out of bounds");
            throw null;
        }
        if (c3 == 0) {
            return;
        }
        int i = c6721q12.t;
        int i2 = c6721q12.v;
        int i3 = c6721q12.u;
        int i4 = i;
        while (c3 > 0) {
            i4 += PZ2.i(c6721q12.p(i4), c6721q12.b);
            if (i4 > i3) {
                ZE2.c("Parameter offset is out of bounds");
                throw null;
            }
            c3--;
        }
        int i5 = PZ2.i(c6721q12.p(i4), c6721q12.b);
        int f = c6721q12.f(c6721q12.p(c6721q12.t), c6721q12.b);
        int f2 = c6721q12.f(c6721q12.p(i4), c6721q12.b);
        int i6 = i4 + i5;
        int f3 = c6721q12.f(c6721q12.p(i6), c6721q12.b);
        int i7 = f3 - f2;
        c6721q12.t(i7, Math.max(c6721q12.t - 1, 0));
        c6721q12.s(i5);
        int[] iArr = c6721q12.b;
        int p = c6721q12.p(i6) * 5;
        AbstractC6140ni.g(c6721q12.p(i) * 5, p, (i5 * 5) + p, iArr, iArr);
        if (i7 > 0) {
            Object[] objArr = c6721q12.c;
            AbstractC6140ni.i(objArr, objArr, f, c6721q12.g(f2 + i7), c6721q12.g(f3 + i7));
        }
        int i8 = f2 + i7;
        int i9 = i8 - f;
        int i10 = c6721q12.k;
        int i11 = c6721q12.l;
        int length = c6721q12.c.length;
        int i12 = c6721q12.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int p2 = c6721q12.p(i14);
            int i15 = i13;
            int i16 = i9;
            iArr[(p2 * 5) + 4] = C6721q12.h(C6721q12.h(c6721q12.f(p2, iArr) - i9, i12 < p2 ? 0 : i10, i11, length), c6721q12.k, c6721q12.l, c6721q12.c.length);
            i14++;
            i9 = i16;
            i13 = i15;
            i10 = i10;
            i11 = i11;
        }
        int i17 = i6 + i5;
        int n = c6721q12.n();
        int m = PZ2.m(i6, n, c6721q12.d);
        ArrayList arrayList = new ArrayList();
        if (m >= 0) {
            while (m < c6721q12.d.size() && (c2 = c6721q12.c((c3245c9 = (C3245c9) c6721q12.d.get(m)))) >= i6 && c2 < i17) {
                arrayList.add(c3245c9);
                c6721q12.d.remove(m);
            }
        }
        int i18 = i - i6;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            C3245c9 c3245c92 = (C3245c9) arrayList.get(i19);
            int c4 = c6721q12.c(c3245c92) + i18;
            if (c4 >= c6721q12.g) {
                c3245c92.a = -(n - c4);
            } else {
                c3245c92.a = c4;
            }
            c6721q12.d.add(PZ2.m(c4, n, c6721q12.d), c3245c92);
        }
        if (!(!c6721q12.D(i6, i5))) {
            ZE2.c("Unexpectedly removed anchors");
            throw null;
        }
        c6721q12.l(i2, c6721q12.u, i);
        if (i7 > 0) {
            c6721q12.E(i8, i7, i6 - 1);
        }
    }

    @Override // defpackage.AbstractC2651Zm1
    public final String b(int i) {
        return AbstractC3813eP2.a(i, 0) ? "offset" : super.b(i);
    }
}

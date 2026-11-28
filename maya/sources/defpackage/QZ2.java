package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class QZ2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    /* JADX WARN: Multi-variable type inference failed */
    public static List a(C6721q12 c6721q12, int i, C6721q12 c6721q122, boolean z, boolean z2, boolean z3) {
        H30 h30;
        boolean D;
        int i2;
        int i3;
        int i4;
        int q = c6721q12.q(i);
        int i5 = i + q;
        int f = c6721q12.f(c6721q12.p(i), c6721q12.b);
        int f2 = c6721q12.f(c6721q12.p(i5), c6721q12.b);
        int i6 = f2 - f;
        boolean z4 = i >= 0 && (c6721q12.b[(c6721q12.p(i) * 5) + 1] & 201326592) != 0;
        c6721q122.s(q);
        c6721q122.t(i6, c6721q122.t);
        if (c6721q12.g < i5) {
            c6721q12.w(i5);
        }
        if (c6721q12.k < f2) {
            c6721q12.x(f2, i5);
        }
        int[] iArr = c6721q122.b;
        int i7 = c6721q122.t;
        int i8 = i7 * 5;
        AbstractC6140ni.g(i8, i * 5, i5 * 5, c6721q12.b, iArr);
        Object[] objArr = c6721q122.c;
        int i9 = c6721q122.i;
        AbstractC6140ni.i(c6721q12.c, objArr, i9, f, f2);
        int i10 = c6721q122.v;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i;
        int i12 = i7 + q;
        int f3 = i9 - c6721q122.f(i7, iArr);
        int i13 = c6721q122.m;
        int i14 = c6721q122.l;
        int length = objArr.length;
        boolean z5 = z4;
        int i15 = i13;
        int i16 = i7;
        while (i16 < i12) {
            if (i16 != i7) {
                int i17 = (i16 * 5) + 2;
                iArr[i17] = iArr[i17] + i11;
            }
            int i18 = i12;
            int f4 = c6721q122.f(i16, iArr) + f3;
            if (i15 < i16) {
                i3 = i7;
                i4 = 0;
            } else {
                i3 = i7;
                i4 = c6721q122.k;
            }
            iArr[(i16 * 5) + 4] = C6721q12.h(f4, i4, i14, length);
            if (i16 == i15) {
                i15++;
            }
            i16++;
            i7 = i3;
            i12 = i18;
        }
        int i19 = i7;
        int i20 = i12;
        c6721q122.m = i15;
        int m = PZ2.m(i, c6721q12.n(), c6721q12.d);
        int m2 = PZ2.m(i5, c6721q12.n(), c6721q12.d);
        if (m < m2) {
            ArrayList arrayList = c6721q12.d;
            ArrayList arrayList2 = new ArrayList(m2 - m);
            for (int i21 = m; i21 < m2; i21++) {
                C3245c9 c3245c9 = (C3245c9) arrayList.get(i21);
                c3245c9.a += i11;
                arrayList2.add(c3245c9);
            }
            c6721q122.d.addAll(PZ2.m(c6721q122.t, c6721q122.n(), c6721q122.d), arrayList2);
            arrayList.subList(m, m2).clear();
            h30 = arrayList2;
        } else {
            h30 = H30.N;
        }
        if (!h30.isEmpty()) {
            HashMap hashMap = c6721q12.e;
            HashMap hashMap2 = c6721q122.e;
            if (hashMap != null && hashMap2 != null) {
                int size = h30.size();
                for (int i22 = 0; i22 < size; i22++) {
                }
            }
        }
        int i23 = c6721q122.v;
        c6721q122.J(i10);
        int z6 = c6721q12.z(i, c6721q12.b);
        if (!z3) {
            i2 = 1;
            D = false;
        } else if (z) {
            boolean z7 = z6 >= 0;
            if (z7) {
                c6721q12.K();
                c6721q12.a(z6 - c6721q12.t);
                c6721q12.K();
            }
            c6721q12.a(i - c6721q12.t);
            boolean C = c6721q12.C();
            if (z7) {
                c6721q12.G();
                c6721q12.i();
                c6721q12.G();
                c6721q12.i();
            }
            D = C;
            i2 = 1;
        } else {
            D = c6721q12.D(i, q);
            i2 = 1;
            c6721q12.E(f, i6, i - 1);
        }
        if (!(!D)) {
            ZE2.c("Unexpectedly removed anchors");
            throw null;
        }
        c6721q122.o += PZ2.l(i19, iArr) ? i2 : PZ2.n(i19, iArr);
        if (z2) {
            c6721q122.t = i20;
            c6721q122.i = i9 + i6;
        }
        if (z5) {
            c6721q122.P(i10);
        }
        return h30;
    }
}

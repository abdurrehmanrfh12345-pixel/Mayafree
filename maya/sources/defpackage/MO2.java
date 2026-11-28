package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class MO2 {
    public static final byte[] a = {48, 49, 53, 0};
    public static final byte[] b = {48, 49, 48, 0};
    public static final byte[] c = {48, 48, 57, 0};
    public static final byte[] d = {48, 48, 53, 0};
    public static final byte[] e = {48, 48, 49, 0};
    public static final byte[] f = {48, 48, 49, 0};
    public static final byte[] g = {48, 48, 50, 0};

    public static final long a(C2332Wk2 c2332Wk2, int i, boolean z, boolean z2) {
        int f2 = c2332Wk2.f(i);
        C2091Uc1 c2091Uc1 = c2332Wk2.b;
        if (f2 >= c2091Uc1.f) {
            return 9205357640488583168L;
        }
        boolean z3 = c2332Wk2.a(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == c2332Wk2.j(i);
        c2091Uc1.k(i);
        int length = ((C9119zd) c2091Uc1.a.b).N.length();
        ArrayList arrayList = c2091Uc1.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i == length ? TK.l(arrayList) : GJ2.d(arrayList, i));
        C0006Ab c0006Ab = c1935Sp1.a;
        int b2 = c1935Sp1.b(i);
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        float h = z3 ? c2124Uk2.h(b2, false) : c2124Uk2.i(b2, false);
        long j = c2332Wk2.c;
        return HO2.a(BU2.k(h, 0.0f, (int) (j >> 32)), BU2.k(c2091Uc1.b(f2), 0.0f, (int) (j & 4294967295L)));
    }

    public abstract String b();
}

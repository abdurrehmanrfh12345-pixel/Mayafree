package defpackage;

/* loaded from: classes.dex */
public abstract class SN2 {
    public static final R50 a = new R50("NO_OWNER", 2);

    public static C4625he1 a() {
        return new C4625he1(false);
    }

    public static final AbstractC0112Bb1 b(InterfaceC8341wW interfaceC8341wW, int i) {
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC8341wW).N.S;
        if (abstractC0112Bb1 == null || (abstractC0112Bb1.Q & i) == 0) {
            return null;
        }
        while (abstractC0112Bb1 != null) {
            int i2 = abstractC0112Bb1.P;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return abstractC0112Bb1;
            }
            abstractC0112Bb1 = abstractC0112Bb1.S;
        }
        return null;
    }

    public static final long c(long j, long j2) {
        int c;
        int e = C4904il2.e(j);
        int d = C4904il2.d(j);
        if (C4904il2.e(j2) >= C4904il2.d(j) || C4904il2.e(j) >= C4904il2.d(j2)) {
            if (d > C4904il2.e(j2)) {
                e -= C4904il2.c(j2);
                c = C4904il2.c(j2);
                d -= c;
            }
        } else if (C4904il2.e(j2) > C4904il2.e(j) || C4904il2.d(j) > C4904il2.d(j2)) {
            if (C4904il2.e(j) > C4904il2.e(j2) || C4904il2.d(j2) > C4904il2.d(j)) {
                int e2 = C4904il2.e(j2);
                if (e >= C4904il2.d(j2) || e2 > e) {
                    d = C4904il2.e(j2);
                } else {
                    e = C4904il2.e(j2);
                    c = C4904il2.c(j2);
                }
            } else {
                c = C4904il2.c(j2);
            }
            d -= c;
        } else {
            e = C4904il2.e(j2);
            d = e;
        }
        return JO2.a(e, d);
    }
}

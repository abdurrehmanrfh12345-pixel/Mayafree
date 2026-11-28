package defpackage;

/* renamed from: Xp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2455Xp1 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        a = C7404sl2.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0034, code lost:
    
        if (defpackage.C7404sl2.a(r12, r14.c) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2351Wp1 a(C2351Wp1 c2351Wp1, int i, int i2, long j, C1189Lk2 c1189Lk2, C0196Bw1 c0196Bw1, LI0 li0, int i3, int i4, C3901el2 c3901el2) {
        long j2;
        int i5 = i;
        int i6 = i2;
        C1189Lk2 c1189Lk22 = c1189Lk2;
        C0196Bw1 c0196Bw12 = c0196Bw1;
        LI0 li02 = li0;
        int i7 = i3;
        int i8 = i4;
        C3901el2 c3901el22 = c3901el2;
        if (C1496Oj2.b(i, Integer.MIN_VALUE) || C1496Oj2.b(i, c2351Wp1.a)) {
            if (!UO2.f(j)) {
                j2 = j;
            } else {
                j2 = j;
            }
            if ((c1189Lk22 == null || c1189Lk22.equals(c2351Wp1.d)) && ((C2536Yj2.a(i6, Integer.MIN_VALUE) || C2536Yj2.a(i6, c2351Wp1.b)) && ((c0196Bw12 == null || c0196Bw12.equals(c2351Wp1.e)) && ((li02 == null || li02.equals(c2351Wp1.f)) && ((i7 == 0 || i7 == c2351Wp1.g) && ((C8180vs0.a(i8, Integer.MIN_VALUE) || C8180vs0.a(i8, c2351Wp1.h)) && (c3901el22 == null || c3901el22.equals(c2351Wp1.i)))))))) {
                return c2351Wp1;
            }
        } else {
            j2 = j;
        }
        long j3 = UO2.f(j) ? c2351Wp1.c : j2;
        if (c1189Lk22 == null) {
            c1189Lk22 = c2351Wp1.d;
        }
        if (C1496Oj2.b(i, Integer.MIN_VALUE)) {
            i5 = c2351Wp1.a;
        }
        if (C2536Yj2.a(i6, Integer.MIN_VALUE)) {
            i6 = c2351Wp1.b;
        }
        C0196Bw1 c0196Bw13 = c2351Wp1.e;
        if (c0196Bw13 != null && c0196Bw12 == null) {
            c0196Bw12 = c0196Bw13;
        }
        if (li02 == null) {
            li02 = c2351Wp1.f;
        }
        if (i7 == 0) {
            i7 = c2351Wp1.g;
        }
        if (C8180vs0.a(i8, Integer.MIN_VALUE)) {
            i8 = c2351Wp1.h;
        }
        if (c3901el22 == null) {
            c3901el22 = c2351Wp1.i;
        }
        return new C2351Wp1(i5, i6, j3, c1189Lk22, c0196Bw12, li02, i7, i8, c3901el22);
    }
}

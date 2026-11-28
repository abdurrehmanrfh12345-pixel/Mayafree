package defpackage;

/* renamed from: oa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6358oa {
    public final int a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public C6358oa(int i, C7116rc0 c7116rc0, long j, int i2, int i3, int i4) {
        this.a = i;
        this.f = c7116rc0;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5617lc0 a(C8893yj c8893yj, boolean z, int i, int i2, int i3, int i4) {
        C5617lc0 c5617lc0;
        F61 f61;
        C7454sy0 c7454sy0;
        AbstractC8693xv1 abstractC8693xv1;
        if (!c8893yj.b) {
            return null;
        }
        C7116rc0 c7116rc0 = (C7116rc0) this.f;
        int C = AbstractC8195vw.C(c7116rc0.a);
        boolean z2 = true;
        if (C != 0 && C != 1) {
            if (C != 2 && C != 3) {
                throw new RuntimeException();
            }
            if (z) {
                f61 = c7116rc0.d;
                c7454sy0 = c7116rc0.h;
                abstractC8693xv1 = c7116rc0.e;
            } else {
                f61 = (i < c7116rc0.b - 1 || i2 < c7116rc0.c) ? null : c7116rc0.f;
                c7454sy0 = c7116rc0.i;
                abstractC8693xv1 = c7116rc0.g;
            }
            if (f61 != null) {
                c5617lc0 = new C5617lc0(f61, abstractC8693xv1, c7454sy0.a);
                if (c5617lc0 != null) {
                    return null;
                }
                if (i < 0 || (i4 != 0 && (i3 - ((int) (c5617lc0.c >> 32)) < 0 || i4 >= this.a))) {
                    z2 = false;
                }
                c5617lc0.d = z2;
                return c5617lc0;
            }
        }
        c5617lc0 = null;
        if (c5617lc0 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x005b, code lost:
    
        if ((((int) (r21 >> 32)) - ((int) (r16 >> 32))) < 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8893yj b(boolean z, int i, long j, C7454sy0 c7454sy0, int i2, int i3, int i4, boolean z2, boolean z3) {
        long j2;
        int i5 = i3 + i4;
        if (c7454sy0 == null) {
            return new C8893yj(true, true);
        }
        C7116rc0 c7116rc0 = (C7116rc0) this.f;
        int i6 = c7116rc0.a;
        long j3 = c7454sy0.a;
        if (i6 != 1 && (i2 >= this.c || ((int) (j & 4294967295L)) - ((int) (j3 & 4294967295L)) < 0)) {
            return new C8893yj(true, true);
        }
        int i7 = this.d;
        int i8 = this.e;
        long j4 = this.b;
        int i9 = this.a;
        if (i != 0) {
            if (i >= i9) {
                j2 = j3;
            } else {
                j2 = j3;
            }
            return z2 ? new C8893yj(true, true) : new C8893yj(true, b(z, 0, C7454sy0.a(JQ.i(j4), (((int) (j & 4294967295L)) - i8) - i4), new C7454sy0(C7454sy0.a(((int) (j2 >> 32)) - i7, (int) (j2 & 4294967295L))), i2 + 1, i5, 0, true, false).b);
        }
        j2 = j3;
        int i10 = (int) (j2 & 4294967295L);
        int max = Math.max(i4, i10) + i3;
        C7454sy0 a = z3 ? null : c7116rc0.a(i2, max, z);
        if (a == null || (i + 1 < i9 && ((((int) (j >> 32)) - ((int) (j2 >> 32))) - i7) - ((int) (a.a >> 32)) >= 0)) {
            return new C8893yj(false, false);
        }
        if (z3) {
            return new C8893yj(true, true);
        }
        boolean z4 = b(false, 0, C7454sy0.a(JQ.i(j4), (((int) (j & 4294967295L)) - i8) - Math.max(i4, i10)), a, i2 + 1, max, 0, true, true).b;
        return new C8893yj(z4, z4);
    }

    public C6358oa(C7581tT1 c7581tT1, int i, int i2, int i3, int i4, long j) {
        this.f = c7581tT1;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.b = j;
    }
}

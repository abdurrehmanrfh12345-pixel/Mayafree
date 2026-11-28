package defpackage;

/* renamed from: n02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5966n02 extends AbstractC0112Bb1 implements OD0 {
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public boolean e0;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r5 != Integer.MAX_VALUE) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long Q0(PW pw) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (LZ.a(this.c0, Float.NaN)) {
            i = Integer.MAX_VALUE;
        } else {
            i = pw.T(this.c0);
            if (i < 0) {
                i = 0;
            }
        }
        if (LZ.a(this.d0, Float.NaN)) {
            i2 = Integer.MAX_VALUE;
        } else {
            i2 = pw.T(this.d0);
            if (i2 < 0) {
                i2 = 0;
            }
        }
        if (!LZ.a(this.a0, Float.NaN)) {
            i3 = pw.T(this.a0);
            if (i3 > i) {
                i3 = i;
            }
            if (i3 < 0) {
                i3 = 0;
            }
        }
        i3 = 0;
        if (!LZ.a(this.b0, Float.NaN)) {
            int T = pw.T(this.b0);
            if (T > i2) {
                T = i2;
            }
            if (T < 0) {
                T = 0;
            }
            if (T != Integer.MAX_VALUE) {
                i4 = T;
            }
        }
        return I03.a(i3, i, i4, i2);
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        long Q0 = Q0(interfaceC5459kz0);
        return JQ.g(Q0) ? JQ.i(Q0) : I03.i(f61.d0(i), Q0);
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        long Q0 = Q0(interfaceC5459kz0);
        return JQ.g(Q0) ? JQ.i(Q0) : I03.i(f61.X(i), Q0);
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        long Q0 = Q0(interfaceC5459kz0);
        return JQ.f(Q0) ? JQ.h(Q0) : I03.h(f61.i0(i), Q0);
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        int k;
        int i;
        int j2;
        int h;
        long a;
        long Q0 = Q0(k61);
        if (this.e0) {
            a = I03.g(j, Q0);
        } else {
            if (LZ.a(this.a0, Float.NaN)) {
                k = JQ.k(j);
                int i2 = JQ.i(Q0);
                if (k > i2) {
                    k = i2;
                }
            } else {
                k = JQ.k(Q0);
            }
            if (LZ.a(this.c0, Float.NaN)) {
                i = JQ.i(j);
                int k2 = JQ.k(Q0);
                if (i < k2) {
                    i = k2;
                }
            } else {
                i = JQ.i(Q0);
            }
            if (LZ.a(this.b0, Float.NaN)) {
                j2 = JQ.j(j);
                int h2 = JQ.h(Q0);
                if (j2 > h2) {
                    j2 = h2;
                }
            } else {
                j2 = JQ.j(Q0);
            }
            if (LZ.a(this.d0, Float.NaN)) {
                h = JQ.h(j);
                int j3 = JQ.j(Q0);
                if (h < j3) {
                    h = j3;
                }
            } else {
                h = JQ.h(Q0);
            }
            a = I03.a(k, i, j2, h);
        }
        AbstractC8693xv1 b = f61.b(a);
        return k61.o(b.N, b.O, I30.N, new C2189Vb(b, 10));
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        long Q0 = Q0(interfaceC5459kz0);
        return JQ.f(Q0) ? JQ.h(Q0) : I03.h(f61.e(i), Q0);
    }
}

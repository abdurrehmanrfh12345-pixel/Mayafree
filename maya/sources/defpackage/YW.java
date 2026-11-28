package defpackage;

/* loaded from: classes.dex */
public final class YW extends V92 {
    public static final Object h = new Object();
    public int c;
    public int d;
    public C8871yd1 e = AbstractC2886ai1.a;
    public Object f = h;
    public int g;

    @Override // defpackage.V92
    public final void a(V92 v92) {
        YW yw = (YW) v92;
        this.e = yw.e;
        this.f = yw.f;
        this.g = yw.g;
    }

    @Override // defpackage.V92
    public final V92 b() {
        return new YW();
    }

    public final boolean c(C2840aX c2840aX, V42 v42) {
        boolean z;
        boolean z2;
        Object obj = AbstractC2731a52.b;
        synchronized (obj) {
            z = true;
            if (this.c == v42.d()) {
                if (this.d == v42.h()) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        if (this.f == h || (z2 && this.g != d(c2840aX, v42))) {
            z = false;
        }
        if (z && z2) {
            synchronized (obj) {
                this.c = v42.d();
                this.d = v42.h();
            }
        }
        return z;
    }

    public final int d(C2840aX c2840aX, V42 v42) {
        C8871yd1 c8871yd1;
        int i;
        int i2;
        int i3;
        int i4;
        V92 j;
        synchronized (AbstractC2731a52.b) {
            c8871yd1 = this.e;
        }
        char c = 7;
        if (c8871yd1.e == 0) {
            return 7;
        }
        C2199Vd1 d = AbstractC6217o03.d();
        int i5 = d.P;
        int i6 = 1;
        if (i5 > 0) {
            Object[] objArr = d.N;
            int i7 = 0;
            do {
                ((SO) objArr[i7]).b();
                i7++;
            } while (i7 < i5);
        }
        try {
            Object[] objArr2 = c8871yd1.b;
            int[] iArr = c8871yd1.c;
            long[] jArr = c8871yd1.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i8 = 7;
                int i9 = 0;
                while (true) {
                    long j2 = jArr[i9];
                    if ((((~j2) << c) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8;
                        int i11 = 8 - ((~(i9 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j2 & 255) < 128) {
                                int i13 = (i9 << 3) + i12;
                                S92 s92 = (S92) objArr2[i13];
                                if (iArr[i13] == i6) {
                                    if (s92 instanceof C2840aX) {
                                        C2840aX c2840aX2 = (C2840aX) s92;
                                        i = 0;
                                        try {
                                            j = c2840aX2.h((YW) AbstractC2731a52.j(c2840aX2.Q, v42), v42, false, c2840aX2.O);
                                        } catch (Throwable th) {
                                            th = th;
                                            int i14 = d.P;
                                            if (i14 > 0) {
                                                Object[] objArr3 = d.N;
                                                int i15 = i;
                                                do {
                                                    ((SO) objArr3[i15]).a();
                                                    i15++;
                                                } while (i15 < i14);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        i = 0;
                                        j = AbstractC2731a52.j(s92.d(), v42);
                                    }
                                    i8 = (((i8 * 31) + System.identityHashCode(j)) * 31) + j.a;
                                }
                                i4 = 8;
                            } else {
                                i4 = i10;
                            }
                            j2 >>= i4;
                            i12++;
                            i10 = i4;
                            i6 = 1;
                        }
                        i2 = 0;
                        if (i11 != i10) {
                            break;
                        }
                    } else {
                        i2 = 0;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    c = 7;
                    i6 = 1;
                }
                i3 = i8;
            } else {
                i2 = 0;
                i3 = 7;
            }
            int i16 = d.P;
            if (i16 <= 0) {
                return i3;
            }
            Object[] objArr4 = d.N;
            int i17 = i2;
            do {
                ((SO) objArr4[i17]).a();
                i17++;
            } while (i17 < i16);
            return i3;
        } catch (Throwable th2) {
            th = th2;
            i = 0;
        }
    }
}

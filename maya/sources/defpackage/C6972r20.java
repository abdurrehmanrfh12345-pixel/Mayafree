package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* renamed from: r20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6972r20 implements InterfaceC6473p20, InterfaceC2594Yy0 {
    public final C5973n20 a;
    public final C2979b5 b;
    public int d;
    public int e;
    public volatile boolean g;
    public volatile boolean i;
    public volatile String j;
    public float c = Float.NaN;
    public float f = Float.NaN;
    public final C2239Vn1 h = new C2239Vn1();

    public C6972r20(C5973n20 c5973n20, C2979b5 c2979b5) {
        this.a = c5973n20;
        this.b = c2979b5;
    }

    @Override // defpackage.InterfaceC6473p20
    public final void a(long j) {
        this.a.c(2, j);
        C2979b5 c2979b5 = this.b;
        if (c2979b5.b()) {
            try {
                c2979b5.a.a(j);
            } catch (Throwable th) {
                c2979b5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(2, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    @Override // defpackage.InterfaceC6473p20
    public final void b(long j) {
        this.a.c(3, j);
        C2979b5 c2979b5 = this.b;
        if (c2979b5.b()) {
            try {
                c2979b5.a.b(j);
            } catch (Throwable th) {
                c2979b5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(3, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    public final boolean c() {
        return this.g && this.b.b();
    }

    public final float d() {
        return c() ? this.b.a.t : this.a.t;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List e(long j, byte[] bArr, int i, int i2) {
        int i3;
        long j2;
        int i4;
        C6972r20 c6972r20;
        int i5;
        float f;
        C5973n20 c5973n20;
        int i6;
        long j3;
        int i7;
        boolean z;
        int i8 = 1;
        C5973n20 c5973n202 = this.a;
        if (!c5973n202.z) {
            c5973n202.y = j - 10000000000L;
            c5973n202.z = true;
        }
        if (c5973n202.i) {
            synchronized (c5973n202.h) {
                i3 = c5973n202.m;
                System.arraycopy(c5973n202.j, 0, c5973n202.n, 0, i3);
                System.arraycopy(c5973n202.k, 0, c5973n202.o, 0, i3);
                System.arraycopy(c5973n202.l, 0, c5973n202.p, 0, i3);
                c5973n202.m = 0;
                c5973n202.i = false;
            }
        } else {
            i3 = 0;
        }
        C2778aH1 c2778aH1 = c5973n202.g;
        long j4 = c2778aH1.i - c2778aH1.m;
        int i9 = 0;
        while (j4 > 0) {
            long j5 = c5973n202.g.m;
            while (i9 < i3 && c5973n202.p[i9] <= j5) {
                c5973n202.a(c5973n202.n[i9], c5973n202.o[i9]);
                i9 += i8;
            }
            C2778aH1 c2778aH12 = c5973n202.g;
            int b = c2778aH12.b();
            long j6 = c2778aH12.m;
            int i10 = c2778aH12.f;
            int i11 = c2778aH12.e[(int) (i10 & j6)];
            int i12 = i3;
            long j7 = c2778aH12.c[(int) (i10 & j6)];
            if (4000 > i11 || i11 >= 192001) {
                c5973n20 = c5973n202;
                i6 = i9;
                j3 = j4;
                long b2 = c2778aH12.n + c2778aH12.b();
                c2778aH12.n = b2;
                c2778aH12.m++;
                c2778aH12.j = b2;
                c2778aH12.k = c2778aH12.m;
            } else {
                int i13 = b / 2;
                if (c5973n202.I.length < i13) {
                    c5973n202.I = new float[i13];
                }
                c2778aH12.c(c5973n202.I);
                long j8 = (i13 * 16000) / i11;
                int i14 = (int) (64 + j8);
                c5973n20 = c5973n202;
                if (c5973n20.J.length < i14) {
                    c5973n20.J = new float[i14];
                }
                long j9 = c5973n20.j(j7);
                if (c5973n20.K && j9 >= c5973n20.M) {
                    c5973n20.K = false;
                }
                boolean z2 = c5973n20.E;
                C5723m20 c5723m20 = c5973n20.a;
                ZG1 zg1 = c5973n20.D;
                if (z2 && i11 == c5973n20.H) {
                    long j10 = c5973n20.F;
                    if (j9 >= j10) {
                        j3 = j4;
                        long j11 = c5973n20.G + j10;
                        i7 = i13;
                        i6 = i9;
                        long f2 = AbstractC4078fT0.f((zg1.j * 16000.0d) / i11) + j10;
                        if (j9 + j8 <= j11 + 24 && ((float) Math.abs(j9 - f2)) > c5723m20.H * 16.0f) {
                        }
                        z = c5973n20.E;
                        if (z || i11 != c5973n20.H) {
                            if (z) {
                                c5973n20.b(c5973n20.D.b(c5973n20.J));
                                c5973n20.E = false;
                            }
                            c5973n20.D.e(i11);
                            c5973n20.E = true;
                            c5973n20.F = j9;
                            c5973n20.G = 0L;
                            c5973n20.H = i11;
                        } else if (((float) Math.abs(j9 - (AbstractC4078fT0.f((zg1.j * 16000.0d) / i11) + c5973n20.F))) > c5723m20.H * 16.0f) {
                            if (c5973n20.E) {
                                c5973n20.b(c5973n20.D.b(c5973n20.J));
                                c5973n20.E = false;
                            }
                            c5973n20.D.e(i11);
                            c5973n20.E = true;
                            c5973n20.F = j9;
                            c5973n20.G = 0L;
                            c5973n20.H = i11;
                        }
                        c5973n20.b(zg1.d(c5973n20.I, i7, c5973n20.J));
                        if (!c5973n20.K) {
                            c5973n20.h(c5973n20.L);
                            c5973n20.E = false;
                        }
                    } else {
                        i7 = i13;
                    }
                } else {
                    i7 = i13;
                }
                i6 = i9;
                j3 = j4;
                z = c5973n20.E;
                if (z) {
                }
                if (z) {
                }
                c5973n20.D.e(i11);
                c5973n20.E = true;
                c5973n20.F = j9;
                c5973n20.G = 0L;
                c5973n20.H = i11;
                c5973n20.b(zg1.d(c5973n20.I, i7, c5973n20.J));
                if (!c5973n20.K) {
                }
            }
            j4 = j3 - 1;
            c5973n202 = c5973n20;
            i3 = i12;
            i9 = i6;
            i8 = 1;
        }
        C5973n20 c5973n203 = c5973n202;
        int i15 = i3;
        while (i9 < i15) {
            c5973n203.a(c5973n203.n[i9], c5973n203.o[i9]);
            i9++;
        }
        int i16 = i2 / 2;
        ArrayList arrayList = new ArrayList((i16 / 160) + 1);
        if (i16 <= 0) {
            i4 = 0;
            c6972r20 = this;
            j2 = j;
        } else {
            c5973n203.v = 0.0f;
            c5973n203.w = 0.0f;
            c5973n203.x = 0.0f;
            j2 = j;
            long j12 = c5973n203.j(j2);
            long j13 = 16;
            long j14 = Long.MIN_VALUE;
            if (c5973n203.O) {
                long j15 = j12 - c5973n203.P;
                if (Math.abs(j15) > 800) {
                    c5973n203.P = j12;
                    c5973n203.S = 0;
                    c5973n203.R = 0;
                    AbstractC6140ni.r(c5973n203.Q, 0.0f);
                    c5973n203.W = Long.MIN_VALUE;
                    c5973n203.X = 0.0f;
                    c5973n203.Y = 0;
                    c5973n203.f0 = Long.MIN_VALUE;
                } else if (Math.abs(j15) > 16) {
                    c5973n203.P += j15;
                }
            } else {
                c5973n203.O = true;
                c5973n203.P = j12;
            }
            int i17 = i;
            int i18 = 0;
            while (i18 < i16) {
                float f3 = ((short) ((bArr[i17 + 1] << 8) | (bArr[i17] & 255))) / 32768.0f;
                i17 += 2;
                float[] fArr = c5973n203.Q;
                int i19 = c5973n203.R;
                fArr[i19 & 511] = f3;
                c5973n203.R = i19 + 1;
                float f4 = f3 - (c5973n203.V * 0.9f);
                c5973n203.V = f3;
                long floorDiv = Math.floorDiv(c5973n203.P, j13);
                long j16 = c5973n203.W;
                if (floorDiv != j16) {
                    if (j16 != j14 && (i5 = c5973n203.Y) != 0) {
                        int i20 = (int) (j16 & 1023);
                        float f5 = C5973n20.h1;
                        c5973n203.Z[i20] = Math.max(-80.0f, AbstractC5797mK2.c(c5973n203.X / i5));
                        c5973n203.a0[i20] = c5973n203.W;
                        c5973n203.X = 0.0f;
                        c5973n203.Y = 0;
                    }
                    c5973n203.W = floorDiv;
                }
                c5973n203.X = (f4 * f4) + c5973n203.X;
                c5973n203.Y++;
                long j17 = c5973n203.P + 1;
                c5973n203.P = j17;
                int i21 = c5973n203.S + 1;
                c5973n203.S = i21;
                if (i21 == 160) {
                    c5973n203.S = 0;
                    arrayList.add(c5973n203.d(j17));
                }
                i18++;
                j14 = Long.MIN_VALUE;
                j13 = 16;
            }
            i4 = 0;
            if (!arrayList.isEmpty()) {
                float f6 = C5973n20.h1;
                AbstractC5797mK2.c(c5973n203.v);
                c5973n203.t = AbstractC5797mK2.c(c5973n203.w);
                c5973n203.u = AbstractC5797mK2.c(c5973n203.x);
            }
            c6972r20 = this;
        }
        if (c6972r20.a.r) {
            float f7 = c6972r20.a.q;
            if (!Float.isNaN(f7) && f7 >= 10.0f && f7 <= 250.0f) {
                Y4 y4 = c6972r20.b.a;
                float f8 = f7 - (Float.isNaN(c6972r20.c) ? y4.h : c6972r20.c);
                if (Math.abs(f8) >= 8.0f) {
                    y4.getClass();
                    if (Z4.D.C) {
                        try {
                            f = Y4.e(y4, j2 - 500000000, j2);
                        } catch (Throwable unused) {
                            f = Float.NaN;
                        }
                        float f9 = y4.y;
                        String str = null;
                        if (Float.isNaN(f9)) {
                            if (Math.abs(f8) >= 40.0f && !Float.isNaN(f) && f >= 30.0f) {
                                str = "cancelling";
                            }
                        } else if (Math.abs(f7 - f9) > 16.0f) {
                            str = "confirmed";
                        }
                        if (str != null) {
                            if (f7 != c6972r20.f) {
                                c6972r20.e++;
                                c6972r20.f = f7;
                            }
                        }
                    }
                    c6972r20.c = f7;
                    c6972r20.d++;
                    C2979b5 c2979b5 = c6972r20.b;
                    if (c2979b5.b()) {
                        try {
                            Y4 y42 = c2979b5.a;
                            int rint = (int) Math.rint(f7);
                            y42.getClass();
                            if (rint >= 0) {
                                i4 = rint;
                            }
                            y42.b.e(6, i4);
                        } catch (Throwable th) {
                            c2979b5.a("threw ".concat(th.getClass().getSimpleName()));
                        }
                    }
                }
            }
        }
        C2979b5 c2979b52 = c6972r20.b;
        boolean b3 = c2979b52.b();
        List list = H30.N;
        if (b3) {
            try {
                List h = c2979b52.a.h(j, bArr, i, i2);
                String str2 = c2979b52.a.i;
                if (str2 != null) {
                    c2979b52.a(str2);
                } else {
                    if (c2979b52.h.size() + h.size() > 200) {
                        c2979b52.h.clear();
                    }
                    c2979b52.h.addAll(h);
                    list = h;
                }
            } catch (Throwable th2) {
                c2979b52.a("threw ".concat(th2.getClass().getSimpleName()));
            }
        }
        if (c6972r20.j == null) {
            try {
                C2239Vn1 c2239Vn1 = c6972r20.h;
                c2239Vn1.B = c6972r20.b.a.h;
                c2239Vn1.b(bArr, i, i2, j, c6972r20.i);
            } catch (Throwable th3) {
                c6972r20.j = th3.getClass().getSimpleName();
            }
        }
        return c() ? list : arrayList;
    }

    public final void f(long j) {
        this.a.c(1, j);
        C2979b5 c2979b5 = this.b;
        if (c2979b5.b()) {
            try {
                c2979b5.a.b.e(1, j);
            } catch (Throwable th) {
                c2979b5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(1, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    public final void g(byte[] bArr, int i, int i2, int i3, long j) {
        this.a.g.a(bArr, i, i2, i3, j);
        C2979b5 c2979b5 = this.b;
        if (c2979b5.b()) {
            try {
                c2979b5.a.b.d.a(bArr, i, i2, i3, j);
            } catch (Throwable th) {
                c2979b5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.d.a(bArr, i, i2, i3, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    public final boolean h(long j) {
        if (this.j == null) {
            long j2 = this.h.C;
            if (j2 != Long.MIN_VALUE) {
                long j3 = 200 * 1000000;
                if (j - j2 <= j3 && j2 - j <= j3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String i() {
        C2239Vn1 c2239Vn1 = this.h;
        int i = (int) c2239Vn1.E;
        int i2 = (int) c2239Vn1.F;
        String format = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c2239Vn1.D)}, 1));
        StringBuilder p = AbstractC5894mj.p(i, i2, " f0=", " her_f0=", " score=");
        p.append(format);
        return p.toString();
    }

    public final void j() {
        this.a.c(5, 0L);
        this.c = Float.NaN;
        this.f = Float.NaN;
        C2979b5 c2979b5 = this.b;
        if (c2979b5.b()) {
            try {
                c2979b5.a.b.e(5, 0L);
            } catch (Throwable th) {
                c2979b5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(5, 0L);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }
}

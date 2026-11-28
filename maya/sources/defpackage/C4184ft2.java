package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: ft2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4184ft2 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final C0336Df1 e;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public float m;
    public final C3886ei n;
    public int o;

    public C4184ft2(C0336Df1 c0336Df1, int i) {
        c0336Df1 = (i & 16) != 0 ? null : c0336Df1;
        this.a = 800L;
        this.b = 150L;
        this.c = 400;
        this.d = 30000L;
        this.e = c0336Df1;
        this.m = 0.005f;
        this.n = new C3886ei();
    }

    public final void a() {
        C0336Df1 c0336Df1 = this.e;
        if (c0336Df1 != null) {
            float f = c0336Df1.i;
            float f2 = c0336Df1.k > 0 ? c0336Df1.j : Float.NaN;
            if (!Float.isNaN(f) && (Float.isNaN(f2) || f >= f2 - c0336Df1.a)) {
                c0336Df1.j = f;
                c0336Df1.k = c0336Df1.d;
            }
            c0336Df1.b();
        }
        this.f = false;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.n.clear();
        this.o = 0;
    }

    public final AbstractC5825mR2 b(byte[] bArr) {
        int length = bArr.length;
        C3432ct2 c3432ct2 = C3432ct2.a;
        if (length < 2) {
            return c3432ct2;
        }
        long f = BU2.f(bArr.length / 32, 1L);
        C0336Df1 c0336Df1 = this.e;
        if (c0336Df1 != null) {
            long j = c0336Df1.k;
            if (j > 0) {
                c0336Df1.k = j - f;
            }
        }
        double d = 0.0d;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= bArr.length) {
                break;
            }
            int i4 = (bArr[i3] << 8) | (bArr[i] & 255);
            d += i4 * i4;
            i2++;
            i += 2;
        }
        float k = i2 != 0 ? BU2.k((float) (Math.sqrt(d / i2) / 32768.0d), 0.0f, 1.0f) : 0.0f;
        float max = Math.max(0.012f, this.m * 3.0f);
        float max2 = Math.max(0.008f, this.m * 1.8f);
        if (this.f) {
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            this.l += f;
            int d2 = k < max2 ? 0 : c0336Df1 == null ? 1 : c0336Df1.d(k);
            int i5 = d2 == 0 ? -1 : AbstractC3933et2.a[AbstractC8195vw.C(d2)];
            if (i5 == -1) {
                this.h += f;
            } else if (i5 != 1) {
                this.h = 0L;
                this.i += f;
                if (d2 == 1) {
                    this.j += f;
                }
                if (c0336Df1 != null) {
                    c0336Df1.h += f;
                    c0336Df1.a(bArr, max2);
                    c0336Df1.i = c0336Df1.c();
                }
            } else {
                this.h += f;
                this.k += f;
            }
            long j2 = this.h;
            boolean z = j2 >= this.a;
            boolean z2 = this.l >= this.d;
            if (!z && !z2) {
                return new C3182bt2(copyOf, this.i, this.j);
            }
            long j3 = this.i;
            long j4 = this.k;
            float c = c();
            a();
            return new C2931at2(copyOf, j3, z2 && !z, j2, j4, c);
        }
        byte[] copyOf2 = Arrays.copyOf(bArr, bArr.length);
        C3886ei c3886ei = this.n;
        c3886ei.h(copyOf2);
        this.o += bArr.length;
        int i6 = this.c * 32;
        while (true) {
            int i7 = this.o;
            if (i7 <= i6 || c3886ei.P <= 1) {
                break;
            }
            this.o = i7 - ((byte[]) c3886ei.o()).length;
        }
        if (k >= max) {
            long j5 = this.g + f;
            this.g = j5;
            if (j5 >= this.b) {
                this.f = true;
                this.h = 0L;
                this.i = j5;
                this.k = 0L;
                List q0 = SK.q0(c3886ei);
                if (c0336Df1 != null) {
                    long j6 = this.g;
                    c0336Df1.b();
                    c0336Df1.h = j6;
                    Iterator it = q0.iterator();
                    while (it.hasNext()) {
                        c0336Df1.a((byte[]) it.next(), max2);
                    }
                    c0336Df1.i = c0336Df1.c();
                }
                this.j = (c0336Df1 == null || c0336Df1.d(k) == 1) ? this.g : 0L;
                this.l = this.o / 32;
                c3886ei.clear();
                this.o = 0;
                return new C3682dt2(q0);
            }
        } else {
            this.g = 0L;
            float f2 = this.m;
            this.m = BU2.k(k < f2 ? AbstractC4244g8.c(k, f2, 0.25f, f2) : AbstractC4244g8.c(k, f2, 0.02f, f2), 0.002f, 0.08f);
        }
        return c3432ct2;
    }

    public final float c() {
        C0336Df1 c0336Df1;
        if (!this.f || (c0336Df1 = this.e) == null) {
            return Float.NaN;
        }
        return c0336Df1.i;
    }
}

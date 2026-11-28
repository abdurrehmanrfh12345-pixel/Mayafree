package defpackage;

import android.content.Context;

/* renamed from: Oa2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1460Oa2 {
    public final InterfaceC0543Ff0 a;
    public final InterfaceC0543Ff0 b;
    public final WY1 c;
    public final float[] d;
    public int e;
    public long f;
    public long g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public int l;
    public long m;
    public float n;

    public C1460Oa2(Context context, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        WY1 wy1;
        this.a = interfaceC0543Ff0;
        this.b = interfaceC0543Ff02;
        try {
            wy1 = new WY1(context);
        } catch (Throwable unused) {
            wy1 = null;
        }
        this.c = wy1;
        this.d = new float[512];
        this.n = 0.003f;
    }

    public final float a() {
        float[] fArr = this.d;
        boolean z = false;
        float f = fArr[0];
        int length = fArr.length;
        double d = 0.0d;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            float f2 = fArr[i];
            d += f2 * f2;
            if ((f2 >= 0.0f) != (f >= 0.0f)) {
                i2++;
            }
            i++;
            f = f2;
        }
        float sqrt = (float) Math.sqrt(d / 512);
        float f3 = i2 / 512;
        if (0.012f <= f3 && f3 <= 0.45f && sqrt > this.n * 3.0f) {
            z = true;
        }
        if (!z) {
            this.n = (sqrt * 0.005f) + (this.n * 0.995f);
        }
        return z ? 1.0f : 0.0f;
    }

    public final void b(long j, boolean z) {
        long j2 = this.i;
        C5687lt2 c5687lt2 = new C5687lt2(j2, j, this.j * 32, z);
        this.h = false;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        if (z) {
            this.h = true;
            this.i = j;
        }
        if (((int) (j - j2)) > 0) {
            try {
                this.b.l(c5687lt2);
            } catch (Throwable unused) {
            }
        }
    }

    public final void c(int i, byte[] bArr) {
        float a;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= i) {
                return;
            }
            short s = (short) ((bArr[i3] << 8) | (bArr[i2] & 255));
            int i4 = this.e;
            int i5 = i4 + 1;
            this.e = i5;
            float[] fArr = this.d;
            fArr[i4] = s / 32768.0f;
            i2 += 2;
            if (i5 == 512) {
                WY1 wy1 = this.c;
                if (wy1 != null) {
                    try {
                        a = wy1.a(fArr, 0);
                    } catch (Throwable unused) {
                        a = a();
                    }
                } else {
                    a = a();
                }
                long j = this.g + 512;
                this.g = j;
                long j2 = (j * 1000) / 16000;
                this.f = j2;
                long j3 = 32;
                long j4 = j2 - j3;
                if (a >= 0.5f) {
                    int i6 = this.k;
                    if (i6 == 0) {
                        this.m = j4;
                    }
                    int i7 = i6 + 1;
                    this.k = i7;
                    this.l = 0;
                    if (this.h) {
                        this.j++;
                    } else if (i7 * 32 >= 250) {
                        this.h = true;
                        long j5 = this.m;
                        this.i = j5;
                        this.j = i7;
                        this.a.l(Long.valueOf(j5));
                    }
                } else {
                    this.k = 0;
                    if (this.h) {
                        int i8 = this.l + 1;
                        this.l = i8;
                        if (i8 * 32 >= 600) {
                            b(j2 - (i8 * j3), false);
                        }
                    }
                }
                if (this.h) {
                    long j6 = this.f;
                    if (j6 - this.i >= 12000) {
                        b(j6, true);
                    }
                }
                this.e = 0;
            }
        }
    }
}

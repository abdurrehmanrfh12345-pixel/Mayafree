package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: u30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7726u30 {
    public final boolean a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;

    public C7726u30() {
        int i;
        this.a = false;
        this.b = 1;
        int C = AbstractC8195vw.C(1);
        if (C == 0) {
            i = 3;
        } else {
            if (C != 1) {
                throw new RuntimeException();
            }
            i = 2;
        }
        this.c = i;
        this.e = new EU[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [EU, java.lang.Object] */
    public void a(float f, long j) {
        int i = (this.d + 1) % 20;
        this.d = i;
        EU[] euArr = (EU[]) this.e;
        EU eu = euArr[i];
        if (eu != 0) {
            eu.a = j;
            eu.b = f;
        } else {
            ?? obj = new Object();
            obj.a = j;
            obj.b = f;
            euArr[i] = obj;
        }
    }

    public float b(float f) {
        int i;
        float[] fArr;
        float[] fArr2;
        boolean z;
        float f2;
        float f3;
        float f4 = 0.0f;
        if (f <= 0.0f) {
            EX2.e("maximumVelocity should be a positive value. You specified=" + f);
            throw null;
        }
        int i2 = this.d;
        EU[] euArr = (EU[]) this.e;
        EU eu = euArr[i2];
        if (eu == null) {
            f2 = 0.0f;
        } else {
            int i3 = 0;
            EU eu2 = eu;
            while (true) {
                EU eu3 = euArr[i2];
                boolean z2 = this.a;
                i = this.b;
                fArr = (float[]) this.f;
                fArr2 = (float[]) this.g;
                if (eu3 != null) {
                    long j = eu.a;
                    int i4 = i2;
                    long j2 = eu3.a;
                    float f5 = (float) (j - j2);
                    z = z2;
                    float abs = (float) Math.abs(j2 - eu2.a);
                    eu2 = (i == 1 || z) ? eu3 : eu;
                    if (f5 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    fArr[i3] = eu3.b;
                    fArr2[i3] = -f5;
                    i2 = (i4 == 0 ? 20 : i4) - 1;
                    i3++;
                    if (i3 >= 20) {
                        break;
                    }
                } else {
                    z = z2;
                    break;
                }
            }
            if (i3 >= this.c) {
                int C = AbstractC8195vw.C(i);
                if (C == 0) {
                    try {
                        float[] fArr3 = (float[]) this.h;
                        HR2.i(fArr2, fArr, i3, fArr3);
                        f3 = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        f3 = 0.0f;
                    }
                } else {
                    if (C != 1) {
                        throw new RuntimeException();
                    }
                    int i5 = i3 - 1;
                    float f6 = fArr2[i5];
                    int i6 = i5;
                    float f7 = 0.0f;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float f8 = fArr2[i7];
                        if (f6 != f8) {
                            float f9 = (z ? -fArr[i7] : fArr[i6] - fArr[i7]) / (f6 - f8);
                            f7 += Math.abs(f9) * (f9 - (Math.signum(f7) * ((float) Math.sqrt(Math.abs(f7) * 2))));
                            if (i6 == i5) {
                                f7 *= 0.5f;
                            }
                        }
                        i6--;
                        f6 = f8;
                    }
                    f3 = Math.signum(f7) * ((float) Math.sqrt(Math.abs(f7) * 2));
                }
                f4 = f3 * 1000;
            } else {
                f4 = 0.0f;
            }
            f2 = 0.0f;
        }
        return (f4 == f2 || Float.isNaN(f4)) ? f2 : f4 > f2 ? BU2.h(f4, f) : BU2.e(f4, -f);
    }

    public void c() {
        this.b = 1;
        this.f = (G91) this.e;
        this.d = 0;
    }

    public boolean d() {
        int[] iArr;
        E91 c = ((G91) this.f).b.c();
        int a = c.a(6);
        if ((a == 0 || ((ByteBuffer) c.Q).get(a + c.N) == 0) && this.c != 65039) {
            return this.a && ((iArr = (int[]) this.h) == null || Arrays.binarySearch(iArr, ((G91) this.f).b.a(0)) < 0);
        }
        return true;
    }

    public C7726u30(G91 g91, boolean z, int[] iArr) {
        this.b = 1;
        this.e = g91;
        this.f = g91;
        this.a = z;
        this.h = iArr;
    }
}

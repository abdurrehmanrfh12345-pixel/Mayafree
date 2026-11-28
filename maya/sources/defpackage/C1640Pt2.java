package defpackage;

/* renamed from: Pt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1640Pt2 {
    public final int a;
    public final int b;
    public final float[] c;
    public final int d;
    public int e;
    public final float[] f;
    public float g;
    public final float h;

    public C1640Pt2() {
        float f = 24000;
        int i = (int) ((42.0f * f) / 1000.0f);
        this.a = i;
        int i2 = (int) ((f * 18.0f) / 1000.0f);
        this.b = i2;
        int i3 = 1;
        while (i3 < (i / 2) + i2 + i + 4) {
            i3 <<= 1;
        }
        this.c = new float[i3];
        this.d = i3 - 1;
        int i4 = this.a;
        float[] fArr = new float[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[i5] = (float) Math.sin((i5 * 3.141592653589793d) / this.a);
        }
        this.f = fArr;
        float[] fArr2 = new float[1024];
        for (int i6 = 0; i6 < 1024; i6++) {
            fArr2[i6] = (float) Math.sin((i6 * 6.283185307179586d) / 1024);
        }
        this.h = 1.0f / C3160bo0.b(2.0f);
    }

    public final void a(int i, byte[] bArr) {
        int i2 = i & (-2);
        int i3 = this.a;
        int i4 = i3 / 2;
        for (int i5 = 0; i5 < i2; i5 += 2) {
            int i6 = i5 + 1;
            float f = ((bArr[i5] & 255) | (bArr[i6] << 8)) * 3.0517578E-5f;
            int i7 = this.e;
            this.c[i7] = f;
            this.e = (i7 + 1) & this.d;
            float f2 = i3;
            float k = BU2.k(this.g, 0.0f, f2 - 1.0f);
            float f3 = i4 + k;
            if (f3 >= f2) {
                f3 -= f2;
            }
            float f4 = this.b;
            float b = b(f4 + k);
            float[] fArr = this.f;
            float b2 = (b(f4 + f3) * fArr[(int) f3]) + (b * fArr[(int) k]);
            float f5 = k + 0.5f;
            if (f5 >= f2) {
                f5 -= f2;
            }
            this.g = f5;
            int l = BU2.l((int) (C3160bo0.b(((b2 * 0.4f) + (f * 1.0f)) * 2.0f) * this.h * 0.9f * 32767.0f), -32768, 32767);
            bArr[i5] = (byte) (l & 255);
            bArr[i6] = (byte) ((l >> 8) & 255);
        }
    }

    public final float b(float f) {
        int i = (int) f;
        float f2 = f - i;
        int i2 = (this.e - i) - 1;
        int i3 = this.d;
        int i4 = i2 & i3;
        float[] fArr = this.c;
        float f3 = fArr[i4];
        return AbstractC4244g8.c(fArr[i3 & (i4 - 1)], f3, f2, f3);
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class Y91 {
    public final int a;
    public final int b;
    public final float c;
    public final float d = 6.0f;
    public final float[] e;
    public final float[][] f;
    public final float[] g;
    public int h;
    public int i;
    public boolean j;
    public int k;

    public Y91(float f, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
        float[] fArr = new float[i];
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = Float.POSITIVE_INFINITY;
        }
        this.e = fArr;
        float[][] fArr2 = new float[5];
        for (int i4 = 0; i4 < 5; i4++) {
            int i5 = this.a;
            float[] fArr3 = new float[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                fArr3[i6] = Float.POSITIVE_INFINITY;
            }
            fArr2[i4] = fArr3;
        }
        this.f = fArr2;
        int i7 = this.a;
        float[] fArr4 = new float[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            fArr4[i8] = Float.NaN;
        }
        this.g = fArr4;
    }

    public final void a() {
        if (this.j) {
            this.j = false;
            this.k++;
            int i = this.h + 1;
            this.h = i;
            if (i >= this.b) {
                float[] fArr = this.f[this.i];
                int i2 = this.a;
                float[] fArr2 = this.e;
                System.arraycopy(fArr2, 0, fArr, 0, i2);
                this.i = (this.i + 1) % 5;
                AbstractC6140ni.r(fArr2, Float.POSITIVE_INFINITY);
                this.h = 0;
            }
        }
    }

    public final void b(float f, int i) {
        if (f <= -100.0f) {
            return;
        }
        this.j = true;
        float[] fArr = this.e;
        if (f < fArr[i]) {
            fArr[i] = f;
        }
        float f2 = fArr[i];
        for (float[] fArr2 : this.f) {
            float f3 = fArr2[i];
            if (f3 < f2) {
                f2 = f3;
            }
        }
        float[] fArr3 = this.g;
        if (Float.isNaN(fArr3[i])) {
            fArr3[i] = f;
        } else if (f < this.d + f2) {
            float f4 = fArr3[i];
            fArr3[i] = AbstractC4244g8.c(f, f4, this.c, f4);
        }
        if (fArr3[i] < f2) {
            fArr3[i] = f2;
        }
    }

    public final void c() {
        AbstractC6140ni.r(this.e, Float.POSITIVE_INFINITY);
        for (float[] fArr : this.f) {
            AbstractC6140ni.r(fArr, Float.POSITIVE_INFINITY);
        }
        AbstractC6140ni.r(this.g, Float.NaN);
        this.h = 0;
        this.i = 0;
        this.k = 0;
        this.j = false;
    }
}

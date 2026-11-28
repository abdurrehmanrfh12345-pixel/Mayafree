package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class A70 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float[] f;

    public A70(float f, float f2, float f3, float f4, float f5, float[] fArr) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = fArr;
    }

    public final float a() {
        float[] fArr = this.f;
        float f = fArr[2] - fArr[0];
        float f2 = fArr[3] - fArr[1];
        return (float) Math.sqrt((f2 * f2) + (f * f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A70)) {
            return false;
        }
        A70 a70 = (A70) obj;
        return Float.compare(this.a, a70.a) == 0 && Float.compare(this.b, a70.b) == 0 && Float.compare(this.c, a70.c) == 0 && Float.compare(this.d, a70.d) == 0 && Float.compare(this.e, a70.e) == 0 && TX2.b(this.f, a70.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "FaceDetection(score=" + this.a + ", x=" + this.b + ", y=" + this.c + ", w=" + this.d + ", h=" + this.e + ", landmarks=" + Arrays.toString(this.f) + ")";
    }
}

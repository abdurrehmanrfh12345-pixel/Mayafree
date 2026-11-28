package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class QO1 {
    public static final C2566Yr0 d = new Object();
    public static final float[] e = new float[0];
    public static final HashMap f = new HashMap();
    public static final HashSet g = new HashSet();
    public final float[][] a;
    public final float b;
    public final float c;

    public QO1(float[][] fArr, float f2, float f3) {
        this.a = fArr;
        this.b = f2;
        this.c = f3;
    }

    public final float[] a(float[] fArr) {
        float[][] fArr2 = this.a;
        if (fArr2.length != 0) {
            if (fArr.length == (fArr2.length == 0 ? 0 : fArr2[0].length)) {
                int length = fArr2.length;
                float[] fArr3 = new float[length];
                int length2 = fArr2.length;
                for (int i = 0; i < length2; i++) {
                    float[] fArr4 = fArr2[i];
                    int length3 = fArr.length;
                    float f2 = 0.0f;
                    for (int i2 = 0; i2 < length3; i2++) {
                        f2 += fArr[i2] * fArr4[i2];
                    }
                    fArr3[i] = f2;
                }
                int min = Math.min(50, length);
                if (length > 1) {
                    Arrays.sort(fArr3);
                }
                int i3 = length - min;
                double d2 = 0.0d;
                double d3 = 0.0d;
                for (int i4 = i3; i4 < length; i4++) {
                    d3 += fArr3[i4];
                }
                double d4 = min;
                double d5 = d3 / d4;
                while (i3 < length) {
                    double d6 = fArr3[i3] - d5;
                    d2 += d6 * d6;
                    i3++;
                }
                return new float[]{(float) d5, ((float) Math.sqrt(d2 / d4)) + 1.0E-6f};
            }
        }
        return e;
    }
}

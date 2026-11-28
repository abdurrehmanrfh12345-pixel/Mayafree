package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class I72 {
    public static final H72 g = new Object();
    public static final O72 h;
    public static final O72 i;
    public static final List j;
    public static final ArrayList k;
    public static final C0021Ae2 l;
    public static final C0021Ae2 m;
    public static final HashMap n;
    public static final HashSet o;
    public final Interpreter a;
    public final J72 b;
    public final int c;
    public final String d;
    public final Object e = new Object();
    public boolean f;

    /* JADX WARN: Type inference failed for: r0v0, types: [H72, java.lang.Object] */
    static {
        O72 o72 = new O72("guardian/ecapa6s.tflite", "guardian/cohort.bin", 4.1612f, 3.6431f);
        h = o72;
        O72 o722 = new O72("guardian/rdn2b6s.tflite", "guardian/cohort_rdn2b6s.bin", 3.6055f, 2.785f);
        i = o722;
        O72 o723 = new O72("guardian/mvid1.tflite", "guardian/cohort_mvid1.bin", 1.26081f, 0.9495209f, 2, 298);
        List m2 = TK.m(o722, o72);
        j = m2;
        k = SK.e0(o723, m2);
        l = new C0021Ae2(FL1.n0);
        m = new C0021Ae2(FL1.o0);
        n = new HashMap();
        o = new HashSet();
    }

    public I72(Interpreter interpreter, J72 j72, int i2, String str) {
        this.a = interpreter;
        this.b = j72;
        this.c = i2;
        this.d = str;
    }

    public final float[] a(float[] fArr) {
        float[] d;
        if (fArr.length < 8000) {
            return null;
        }
        try {
            synchronized (this.e) {
                try {
                    if (this.f) {
                        d = null;
                    } else {
                        int C = AbstractC8195vw.C(this.b.a);
                        if (C == 0) {
                            d = d(fArr);
                        } else if (C == 1) {
                            d = b(fArr);
                        } else {
                            if (C != 2) {
                                throw new RuntimeException();
                            }
                            d = c(fArr);
                        }
                    }
                } finally {
                }
            }
            return d;
        } catch (Exception unused) {
            return null;
        }
    }

    public final float[] b(float[] fArr) {
        int i2;
        float[][] fArr2;
        int i3;
        double d;
        int length = fArr.length;
        float[] fArr3 = new float[512 + length];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = 1;
            if (i5 >= 256) {
                break;
            }
            fArr3[i5] = fArr[BU2.l(256 - i5, 0, fArr.length - 1)];
            i5++;
        }
        System.arraycopy(fArr, 0, fArr3, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, fArr.length);
        for (int i6 = 0; i6 < 256; i6++) {
            fArr3[fArr.length + MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE + i6] = fArr[BU2.l((fArr.length - 2) - i6, 0, fArr.length - 1)];
        }
        int i7 = (length / 160) + 1;
        int i8 = 80;
        if (i7 <= 0) {
            fArr2 = new float[][]{new float[80]};
        } else {
            float[][] fArr4 = new float[i7];
            for (int i9 = 0; i9 < i7; i9++) {
                fArr4[i9] = new float[80];
            }
            double[] dArr = new double[512];
            double[] dArr2 = new double[512];
            double[] dArr3 = new double[257];
            int i10 = 0;
            while (i10 < i7) {
                int i11 = i10 * 160;
                int i12 = i4;
                while (i12 < 512) {
                    if (i12 < 400) {
                        i3 = i7;
                        d = fArr3[i11 + i12] * ((double[]) l.getValue())[i12];
                    } else {
                        i3 = i7;
                        d = 0.0d;
                    }
                    dArr[i12] = d;
                    dArr2[i12] = 0.0d;
                    i12++;
                    i7 = i3;
                }
                int i13 = i7;
                int i14 = 0;
                for (int i15 = i2; i15 < 512; i15++) {
                    int i16 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    while ((i14 & i16) != 0) {
                        i14 ^= i16;
                        i16 >>= 1;
                    }
                    i14 |= i16;
                    if (i15 < i14) {
                        double d2 = dArr[i15];
                        dArr[i15] = dArr[i14];
                        dArr[i14] = d2;
                        double d3 = dArr2[i15];
                        dArr2[i15] = dArr2[i14];
                        dArr2[i14] = d3;
                    }
                }
                for (int i17 = 2; i17 <= 512; i17 <<= 1) {
                    double d4 = (-6.283185307179586d) / i17;
                    double cos = Math.cos(d4);
                    double sin = Math.sin(d4);
                    for (int i18 = 0; i18 < 512; i18 += i17) {
                        int i19 = i17 / 2;
                        double d5 = 1.0d;
                        double d6 = 0.0d;
                        int i20 = 0;
                        while (i20 < i19) {
                            int i21 = i18 + i20;
                            double d7 = dArr[i21];
                            double d8 = dArr2[i21];
                            int i22 = i21 + i19;
                            double d9 = dArr[i22];
                            double d10 = dArr2[i22];
                            double d11 = (d9 * d5) - (d10 * d6);
                            double d12 = (d10 * d5) + (d9 * d6);
                            dArr[i21] = d7 + d11;
                            dArr2[i21] = d8 + d12;
                            dArr[i22] = d7 - d11;
                            dArr2[i22] = d8 - d12;
                            double d13 = (d5 * cos) - (d6 * sin);
                            d6 = (d6 * cos) + (d5 * sin);
                            i20++;
                            d5 = d13;
                        }
                    }
                }
                for (int i23 = 0; i23 < 257; i23++) {
                    double d14 = dArr[i23];
                    double d15 = dArr2[i23];
                    dArr3[i23] = (d15 * d15) + (d14 * d14);
                }
                int i24 = 0;
                for (int i25 = 80; i24 < i25; i25 = 80) {
                    double[] dArr4 = ((double[][]) m.getValue())[i24];
                    int length2 = dArr4.length;
                    double d16 = 0.0d;
                    for (int i26 = 0; i26 < length2; i26++) {
                        d16 = (dArr4[i26] * dArr3[i26]) + d16;
                    }
                    float[] fArr5 = fArr4[i10];
                    if (d16 < 1.0E-10d) {
                        d16 = 1.0E-10d;
                    }
                    fArr5[i24] = (float) Math.log(d16);
                    i24++;
                }
                i10++;
                i7 = i13;
                i8 = 80;
                i4 = 0;
                i2 = 1;
            }
            int i27 = i7;
            int i28 = 0;
            while (i28 < i8) {
                double d17 = 0.0d;
                int i29 = i27;
                for (int i30 = 0; i30 < i29; i30++) {
                    d17 += fArr4[i30][i28];
                }
                float f = (float) (d17 / i29);
                for (int i31 = 0; i31 < i29; i31++) {
                    float[] fArr6 = fArr4[i31];
                    fArr6[i28] = fArr6[i28] - f;
                }
                i28++;
                i27 = i29;
                i8 = 80;
            }
            fArr2 = fArr4;
        }
        int[] iArr = {1, fArr2.length, 80};
        Interpreter interpreter = this.a;
        interpreter.resizeInput(0, iArr);
        interpreter.allocateTensors();
        float[][][] fArr7 = {fArr2};
        float[][] fArr8 = {new float[this.c]};
        interpreter.run(fArr7, fArr8);
        float[] fArr9 = fArr8[0];
        H72.a(fArr9);
        return fArr9;
    }

    public final float[] c(float[] fArr) {
        float[][] fArr2;
        int i2;
        J72 j72;
        char c;
        float[] fArr3 = fArr;
        int i3 = 80;
        int i4 = 1;
        J72 j722 = this.b;
        int i5 = j722.b;
        int i6 = 0;
        if (i5 > 0 && fArr3.length != i5) {
            float[] fArr4 = new float[i5];
            if (fArr3.length > i5) {
                System.arraycopy(fArr3, (fArr3.length - i5) / 2, fArr4, 0, i5);
            } else if (!(fArr3.length == 0)) {
                int i7 = 0;
                while (i7 < i5) {
                    int min = Math.min(fArr3.length, i5 - i7);
                    System.arraycopy(fArr3, 0, fArr4, i7, min);
                    i7 += min;
                }
            }
            fArr3 = fArr4;
        }
        C0021Ae2 c0021Ae2 = YA0.a;
        int length = fArr3.length;
        int i8 = 400;
        int i9 = length < 400 ? 0 : ((length - 400) / 160) + 1;
        if (i9 == 0) {
            fArr2 = new float[0];
            i2 = 1;
            j72 = j722;
        } else {
            double[] dArr = new double[i9 * 80];
            double[] dArr2 = new double[512];
            double[] dArr3 = new double[512];
            double[] dArr4 = new double[257];
            double[] dArr5 = (double[]) YA0.a.getValue();
            XA0[] xa0Arr = (XA0[]) YA0.b.getValue();
            while (i6 < i9) {
                int i10 = i6 * 160;
                double d = 0.0d;
                int i11 = 0;
                while (i11 < i8) {
                    d += fArr3[i10 + i11];
                    i11 += i4;
                    dArr2 = dArr2;
                }
                double[] dArr6 = dArr2;
                double d2 = d / i8;
                double d3 = fArr3[i10] - d2;
                int i12 = 0;
                while (i12 < i8) {
                    double d4 = fArr3[i10 + i12] - d2;
                    dArr6[i12] = (d4 - (d3 * 0.97d)) * dArr5[i12];
                    dArr3[i12] = 0.0d;
                    i12 += i4;
                    d3 = d4;
                    dArr = dArr;
                    i8 = 400;
                }
                double[] dArr7 = dArr;
                for (int i13 = 400; i13 < 512; i13 += i4) {
                    dArr6[i13] = 0.0d;
                    dArr3[i13] = 0.0d;
                }
                int[] iArr = (int[]) YA0.c.getValue();
                int i14 = 0;
                for (int i15 = 512; i14 < i15; i15 = 512) {
                    int i16 = iArr[i14];
                    if (i14 < i16) {
                        double d5 = dArr6[i14];
                        dArr6[i14] = dArr6[i16];
                        dArr6[i16] = d5;
                        double d6 = dArr3[i14];
                        dArr3[i14] = dArr3[i16];
                        dArr3[i16] = d6;
                    }
                    i14 += i4;
                }
                double[] dArr8 = (double[]) YA0.d.getValue();
                double[] dArr9 = (double[]) YA0.e.getValue();
                int i17 = 512;
                int i18 = 2;
                while (i18 <= i17) {
                    int i19 = i18 / 2;
                    int i20 = i17 / i18;
                    int i21 = 0;
                    while (i21 < i17) {
                        for (int i22 = 0; i22 < i19; i22 += i4) {
                            int i23 = i22 * i20;
                            double d7 = dArr8[i23];
                            double d8 = dArr9[i23];
                            int i24 = i21 + i22;
                            int i25 = i24 + i19;
                            double d9 = dArr6[i25];
                            double d10 = dArr3[i25];
                            double d11 = (d9 * d7) - (d10 * d8);
                            double d12 = (d10 * d7) + (d9 * d8);
                            dArr6[i25] = dArr6[i24] - d11;
                            dArr3[i25] = dArr3[i24] - d12;
                            dArr6[i24] = dArr6[i24] + d11;
                            dArr3[i24] = dArr3[i24] + d12;
                        }
                        i21 += i18;
                        i17 = 512;
                    }
                    i18 <<= i4;
                    i17 = 512;
                }
                for (int i26 = 0; i26 < 257; i26 += i4) {
                    double d13 = dArr6[i26];
                    double d14 = dArr3[i26];
                    dArr4[i26] = (d14 * d14) + (d13 * d13);
                }
                int i27 = i6 * 80;
                int i28 = 0;
                for (int i29 = 80; i28 < i29; i29 = 80) {
                    XA0 xa0 = xa0Arr[i28];
                    int i30 = xa0.a;
                    J72 j723 = j722;
                    double d15 = 0.0d;
                    for (double d16 : xa0.b) {
                        d15 = (d16 * dArr4[i30]) + d15;
                        i30++;
                    }
                    dArr7[i27 + i28] = Math.log(Math.max(d15, 1.1920928955078125E-7d));
                    i28++;
                    i4 = 1;
                    j722 = j723;
                }
                i6++;
                dArr2 = dArr6;
                dArr = dArr7;
                i3 = 80;
                i8 = 400;
            }
            J72 j724 = j722;
            double[] dArr10 = dArr;
            int i31 = 0;
            for (int i32 = i3; i31 < i32; i32 = 80) {
                double d17 = 0.0d;
                for (int i33 = 0; i33 < i9; i33++) {
                    d17 += dArr10[(i33 * 80) + i31];
                }
                double d18 = d17 / i9;
                for (int i34 = 0; i34 < i9; i34++) {
                    int i35 = (i34 * 80) + i31;
                    dArr10[i35] = dArr10[i35] - d18;
                }
                i31++;
            }
            fArr2 = new float[i9];
            for (int i36 = 0; i36 < i9; i36++) {
                float[] fArr5 = new float[80];
                int i37 = 0;
                for (int i38 = 80; i37 < i38; i38 = 80) {
                    fArr5[i37] = (float) dArr10[(i36 * 80) + i37];
                    i37++;
                }
                fArr2[i36] = fArr5;
            }
            i2 = 1;
            j72 = j724;
        }
        int i39 = j72.b;
        Interpreter interpreter = this.a;
        if (i39 <= 0) {
            int[] iArr2 = {i2, fArr2.length, 80};
            c = 0;
            interpreter.resizeInput(0, iArr2);
            interpreter.allocateTensors();
        } else {
            c = 0;
        }
        float[][] fArr6 = {new float[this.c]};
        interpreter.run(new float[][][]{fArr2}, fArr6);
        float[] fArr7 = fArr6[c];
        H72.a(fArr7);
        return fArr7;
    }

    public final float[] d(float[] fArr) {
        int i2 = this.b.b;
        Interpreter interpreter = this.a;
        if (i2 <= 0) {
            interpreter.resizeInput(0, new int[]{1, fArr.length});
            interpreter.allocateTensors();
        } else if (fArr.length != i2) {
            float[] fArr2 = new float[i2];
            if (fArr.length > i2) {
                System.arraycopy(fArr, (fArr.length - i2) / 2, fArr2, 0, i2);
            } else {
                if (true ^ (fArr.length == 0)) {
                    int i3 = 0;
                    while (i3 < i2) {
                        int min = Math.min(fArr.length, i2 - i3);
                        System.arraycopy(fArr, 0, fArr2, i3, min);
                        i3 += min;
                    }
                }
            }
            fArr = fArr2;
        }
        float[][] fArr3 = {new float[this.c]};
        interpreter.run(new float[][]{fArr}, fArr3);
        float[] fArr4 = fArr3[0];
        H72.a(fArr4);
        return fArr4;
    }

    public final float[] e(float[] fArr) {
        float sqrt;
        float[] a;
        int i2 = this.b.b;
        if (i2 <= 0) {
            i2 = 48000;
        }
        int i3 = i2 / 2;
        if (fArr.length <= i2 + i3) {
            return a(fArr);
        }
        int i4 = this.c;
        double[] dArr = new double[i4];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = i5 + i2;
            if (i7 > fArr.length) {
                break;
            }
            PT2.a(i7, fArr.length);
            float[] copyOfRange = Arrays.copyOfRange(fArr, i5, i7);
            if (copyOfRange.length == 0) {
                sqrt = 0.0f;
            } else {
                double d = 0.0d;
                for (float f : copyOfRange) {
                    d += f * f;
                }
                sqrt = (float) Math.sqrt(d / copyOfRange.length);
            }
            if (sqrt >= 0.006f && (a = a(copyOfRange)) != null) {
                for (int i8 = 0; i8 < i4; i8++) {
                    dArr[i8] = dArr[i8] + a[i8];
                }
                i6++;
            }
            i5 += i3;
        }
        if (i6 == 0) {
            return a(fArr);
        }
        float[] fArr2 = new float[i4];
        for (int i9 = 0; i9 < i4; i9++) {
            fArr2[i9] = (float) dArr[i9];
        }
        H72.a(fArr2);
        return fArr2;
    }
}

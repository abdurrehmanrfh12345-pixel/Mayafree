package defpackage;

import android.util.Range;
import java.util.HashMap;
import org.tensorflow.lite.Interpreter;

/* renamed from: Si, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1905Si implements InterfaceC2296Wb2 {
    public int N;
    public int O;
    public Object P;
    public Object Q;
    public Object R;

    public C1905Si(Interpreter interpreter) {
        int i;
        this.P = interpreter;
        int[] shapeSignature = interpreter.getInputTensor(0).shapeSignature();
        if (shapeSignature.length == 1 && shapeSignature[0] != 15600) {
            interpreter.resizeInput(0, new int[]{15600});
        }
        interpreter.allocateTensors();
        int outputTensorCount = interpreter.getOutputTensorCount();
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= outputTensorCount) {
                i2 = -1;
                break;
            }
            int[] shape = ((Interpreter) this.P).getOutputTensor(i2).shape();
            if ((!(shape.length == 0)) && shape[shape.length - 1] == 521) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("no 521-class output".toString());
        }
        this.N = i2;
        int i3 = ((Interpreter) this.P).getOutputTensor(i2).shape()[0];
        float[][] fArr = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[i4] = new float[521];
        }
        this.Q = fArr;
        int outputTensorCount2 = ((Interpreter) this.P).getOutputTensorCount();
        int i5 = 0;
        while (true) {
            if (i5 >= outputTensorCount2) {
                break;
            }
            int[] shape2 = ((Interpreter) this.P).getOutputTensor(i5).shape();
            if (shape2.length == 2 && shape2[0] == 1 && shape2[1] == 1024) {
                i = i5;
                break;
            }
            i5++;
        }
        this.O = i;
        this.R = new float[][]{new float[i >= 0 ? 1024 : 0]};
    }

    public int a(int i) {
        int i2 = this.N + 1;
        int[] iArr = (int[]) this.P;
        int length = iArr.length;
        if (i2 > length) {
            int i3 = length * 2;
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            AbstractC6140ni.j(0, 0, 14, iArr, iArr2);
            AbstractC6140ni.j(0, 0, 14, (int[]) this.Q, iArr3);
            this.P = iArr2;
            this.Q = iArr3;
        }
        int i4 = this.N;
        this.N = i4 + 1;
        int length2 = ((int[]) this.R).length;
        if (this.O >= length2) {
            int i5 = length2 * 2;
            int[] iArr4 = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int i7 = i6 + 1;
                iArr4[i6] = i7;
                i6 = i7;
            }
            AbstractC6140ni.j(0, 0, 14, (int[]) this.R, iArr4);
            this.R = iArr4;
        }
        int i8 = this.O;
        int[] iArr5 = (int[]) this.R;
        this.O = iArr5[i8];
        int[] iArr6 = (int[]) this.P;
        iArr6[i4] = i;
        ((int[]) this.Q)[i4] = i8;
        iArr5[i8] = i4;
        int i9 = iArr6[i4];
        while (i4 > 0) {
            int i10 = ((i4 + 1) >> 1) - 1;
            if (iArr6[i10] <= i9) {
                break;
            }
            c(i10, i4);
            i4 = i10;
        }
        return i8;
    }

    public synchronized void b() {
        ((C3886ei) this.P).clear();
        this.O = 0;
        this.Q = null;
        this.R = null;
    }

    public void c(int i, int i2) {
        int[] iArr = (int[]) this.P;
        int[] iArr2 = (int[]) this.Q;
        int[] iArr3 = (int[]) this.R;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = iArr2[i];
        iArr2[i] = iArr2[i2];
        iArr2[i2] = i4;
        iArr3[iArr2[i]] = i;
        iArr3[iArr2[i2]] = i2;
    }

    public C2338Wm0 d(long j, float[] fArr) {
        float f;
        int i;
        HashMap hashMap = new HashMap();
        hashMap.put(Integer.valueOf(this.N), (float[][]) this.Q);
        C6745q72 c6745q72 = C6745q72.a;
        AD0 ad0 = C6745q72.g;
        if (ad0 != null && (i = this.O) >= 0) {
            hashMap.put(Integer.valueOf(i), (float[][]) this.R);
        }
        ((Interpreter) this.P).runForMultipleInputsOutputs(new Object[]{fArr}, hashMap);
        float[] fArr2 = ((float[][]) this.Q)[0];
        int[] iArr = C6745q72.b;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < 6; i2++) {
            float f3 = fArr2[iArr[i2]];
            if (f3 > f2) {
                f2 = f3;
            }
        }
        if (ad0 == null || this.O < 0) {
            f = Float.NaN;
        } else {
            float[] fArr3 = ((float[][]) this.R)[0];
            int length = fArr3.length;
            int i3 = ad0.a;
            if (length < i3) {
                throw new IllegalArgumentException(AbstractC3637di0.k(fArr3.length, i3, "embedding of ", ", head of ").toString());
            }
            double d = ad0.f;
            for (int i4 = 0; i4 < i3; i4++) {
                d += ad0.e[i4] * fArr3[i4];
            }
            f = (float) (1.0d / (Math.exp(-BU2.j(d, -30.0d, 30.0d)) + 1.0d));
        }
        float f4 = f;
        int[] iArr2 = C6745q72.c;
        float f5 = 0.0f;
        for (int i5 = 0; i5 < 4; i5++) {
            float f6 = fArr2[iArr2[i5]];
            if (f6 > f5) {
                f5 = f6;
            }
        }
        double d2 = 0.0d;
        for (float f7 : fArr) {
            d2 += f7 * f7;
        }
        return new C2338Wm0(f2, f5, fArr2[0], (float) (Math.log10((d2 / fArr.length) + 1.0E-12d) * 10.0d), f4, j);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [af, java.lang.Object] */
    @Override // defpackage.InterfaceC2296Wb2
    public Object get() {
        Range range = ((C1393Nk) this.Q).a;
        C1289Mk c1289Mk = (C1289Mk) this.R;
        int b = AbstractC5086jU2.b(156000, c1289Mk.c, 2, c1289Mk.b, 48000, range);
        ?? obj = new Object();
        obj.c = -1;
        String str = (String) this.P;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        obj.b = str;
        obj.c = Integer.valueOf(this.N);
        int i = this.O;
        if (i == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        obj.a = i;
        obj.f = Integer.valueOf(c1289Mk.c);
        obj.e = Integer.valueOf(c1289Mk.b);
        obj.d = Integer.valueOf(b);
        return obj.j();
    }
}

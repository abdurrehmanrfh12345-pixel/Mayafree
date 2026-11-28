package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Map;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class WY1 {
    public final Interpreter a;
    public final float[] b = new float[128];
    public final float[] c = new float[128];
    public final float[][] d = {new float[512]};
    public final float[][][] e = {new float[][]{new float[64]}, new float[][]{new float[64]}};
    public final float[][][] f = {new float[][]{new float[64]}, new float[][]{new float[64]}};
    public final float[][] g = {new float[1]};
    public final float[][][] h;
    public final float[][][] i;
    public final Object[] j;
    public final Map k;

    public WY1(Context context) {
        float[][] fArr = new float[2];
        for (int i = 0; i < 2; i++) {
            fArr[i] = new float[64];
        }
        this.h = new float[][][]{fArr};
        float[][] fArr2 = new float[2];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = new float[64];
        }
        float[][][] fArr3 = {fArr2};
        this.i = fArr3;
        this.j = new Object[]{this.d, this.e, this.f};
        this.k = CP0.f(new C1727Qp1(0, this.g), new C1727Qp1(1, this.h), new C1727Qp1(2, fArr3));
        InputStream open = context.getAssets().open("guardian/silero_vad.tflite");
        try {
            byte[] g = TX2.g(open);
            PZ2.s(open, null);
            ByteBuffer order = ByteBuffer.allocateDirect(g.length).order(ByteOrder.nativeOrder());
            order.put(g);
            order.rewind();
            Interpreter interpreter = new Interpreter(order, C8363wb1.a.d(1));
            try {
                if (interpreter.getInputTensorCount() == 3 && interpreter.getOutputTensorCount() == 3) {
                    b(interpreter.getInputTensor(0).shape(), new int[]{1, 512}, "input x");
                    b(interpreter.getInputTensor(1).shape(), new int[]{2, 1, 64}, "input h");
                    b(interpreter.getInputTensor(2).shape(), new int[]{2, 1, 64}, "input c");
                    b(interpreter.getOutputTensor(0).shape(), new int[]{1, 1}, "output prob");
                    b(interpreter.getOutputTensor(1).shape(), new int[]{1, 2, 64}, "output h");
                    b(interpreter.getOutputTensor(2).shape(), new int[]{1, 2, 64}, "output c");
                    this.a = interpreter;
                    return;
                }
                throw new IllegalArgumentException(("silero: expected 3 in / 3 out, got " + interpreter.getInputTensorCount() + "/" + interpreter.getOutputTensorCount()).toString());
            } catch (Throwable th) {
                interpreter.close();
                throw th;
            }
        } finally {
        }
    }

    public static void b(int[] iArr, int[] iArr2, String str) {
        if (Arrays.equals(iArr, iArr2)) {
            return;
        }
        throw new IllegalArgumentException(("silero: " + str + " shape " + AbstractC6140ni.J(iArr) + ", expected " + AbstractC6140ni.J(iArr2)).toString());
    }

    public final float a(float[] fArr, int i) {
        System.arraycopy(fArr, i, this.d[0], 0, 512);
        float[][][] fArr2 = this.e;
        float[] fArr3 = fArr2[0][0];
        float[] fArr4 = this.b;
        System.arraycopy(fArr4, 0, fArr3, 0, 64);
        System.arraycopy(fArr4, 64, fArr2[1][0], 0, 64);
        float[][][] fArr5 = this.f;
        float[] fArr6 = fArr5[0][0];
        float[] fArr7 = this.c;
        System.arraycopy(fArr7, 0, fArr6, 0, 64);
        System.arraycopy(fArr7, 64, fArr5[1][0], 0, 64);
        this.a.runForMultipleInputsOutputs(this.j, this.k);
        float[][][] fArr8 = this.h;
        System.arraycopy(fArr8[0][0], 0, fArr4, 0, 64);
        System.arraycopy(fArr8[0][1], 0, fArr4, 64, 64);
        float[][][] fArr9 = this.i;
        System.arraycopy(fArr9[0][0], 0, fArr7, 0, 64);
        System.arraycopy(fArr9[0][1], 0, fArr7, 64, 64);
        return this.g[0][0];
    }
}

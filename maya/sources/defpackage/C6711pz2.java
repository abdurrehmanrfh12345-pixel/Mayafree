package defpackage;

import android.content.Context;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Interpreter;

/* renamed from: pz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6711pz2 {
    public static final C6711pz2 a = new Object();
    public static volatile C6961qz2 b;

    public static Interpreter a(Context context, String str, Interpreter.Options options) {
        InputStream open = context.getAssets().open(str);
        try {
            byte[] g = TX2.g(open);
            PZ2.s(open, null);
            ByteBuffer order = ByteBuffer.allocateDirect(g.length).order(ByteOrder.nativeOrder());
            order.put(g);
            order.rewind();
            return new Interpreter(order, options);
        } finally {
        }
    }

    public static C1727Qp1 c(Context context, Interpreter.Options options) {
        Object rk1;
        Interpreter interpreter;
        try {
            String[] list = context.getAssets().list("wakeword");
            rk1 = Boolean.valueOf(list != null && AbstractC6140ni.f(list, "stage2_v7.tflite"));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        if (!((Boolean) rk1).booleanValue()) {
            return new C1727Qp1(null, "missing");
        }
        try {
            interpreter = a(context, "wakeword/stage2_v7.tflite", options);
            try {
                int[] shape = interpreter.getInputTensor(0).shape();
                int[] shape2 = interpreter.getOutputTensor(0).shape();
                DataType dataType = DataType.FLOAT32;
                if (Arrays.equals(shape, new int[]{1, 32, 96}) && Arrays.equals(shape2, new int[]{1, 4}) && interpreter.getInputTensor(0).dataType() == dataType && interpreter.getOutputTensor(0).dataType() == dataType) {
                    float[][] fArr = {new float[4]};
                    float[][] fArr2 = new float[32];
                    for (int i = 0; i < 32; i++) {
                        fArr2[i] = new float[96];
                    }
                    interpreter.run(new float[][][]{fArr2}, fArr);
                    if (!Float.isNaN(I03.o(fArr[0]))) {
                        return new C1727Qp1(interpreter, null);
                    }
                    interpreter.close();
                    return new C1727Qp1(null, "nan");
                }
                interpreter.close();
                return new C1727Qp1(null, "shape");
            } catch (Throwable th2) {
                th = th2;
                if (interpreter != null) {
                    try {
                        interpreter.close();
                    } catch (Throwable unused) {
                    }
                }
                return new C1727Qp1(null, "load_".concat(th.getClass().getSimpleName()));
            }
        } catch (Throwable th3) {
            th = th3;
            interpreter = null;
        }
    }

    public final synchronized C6961qz2 b(Context context) {
        try {
            C6961qz2 c6961qz2 = b;
            if (c6961qz2 != null) {
                return c6961qz2;
            }
            Interpreter.Options d = C8363wb1.a.d(1);
            String[] list = context.getAssets().list("wakeword");
            boolean z = list != null && AbstractC6140ni.f(list, "hello_maya.tflite");
            C1727Qp1 c = c(context, d);
            try {
                Interpreter a2 = a(context, "wakeword/melspectrogram.tflite", d);
                C6961qz2 c6961qz22 = new C6961qz2(a2, a(context, "wakeword/embedding_model.tflite", d), a(context, "wakeword/hey_maya.tflite", d), a(context, "wakeword/wake_up_maya.tflite", d), z ? a(context, "wakeword/hello_maya.tflite", d) : null, (Interpreter) c.N, (String) c.O);
                a2.resizeInput(0, new int[]{1, 1760});
                a2.allocateTensors();
                try {
                    W5.c("WAKE models=v7");
                } catch (Throwable unused) {
                }
                String str = c6961qz22.g;
                if (str != null) {
                    try {
                        File file = W5.a;
                        W5.c("WAKE stage2 off why=".concat(str));
                    } catch (Throwable unused2) {
                    }
                }
                b = c6961qz22;
                return c6961qz22;
            } catch (Throwable th) {
                Interpreter interpreter = (Interpreter) c.N;
                if (interpreter != null) {
                    try {
                        interpreter.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

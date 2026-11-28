package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class G10 {
    public static final ByteBuffer a(int i) {
        return ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder());
    }

    public static final int b(int i, String str) {
        String str2;
        Integer k;
        C3577dT0 a = YV2.a(Pattern.compile("(\\d+)$").matcher(str), 0, str);
        return (a == null || (str2 = (String) ((C3076bT0) a.a()).get(1)) == null || (k = AbstractC2292Wa2.k(10, str2)) == null) ? i : k.intValue();
    }

    public static final int c(Interpreter interpreter, int i) {
        int outputTensorCount = interpreter.getOutputTensorCount();
        for (int i2 = 0; i2 < outputTensorCount; i2++) {
            int[] shape = interpreter.getOutputTensor(i2).shape();
            if (shape.length == 3 && shape[2] == i) {
                return i2;
            }
        }
        throw new IllegalStateException(("no output of length " + i).toString());
    }

    /* JADX WARN: Type inference failed for: r10v7, types: [H10, java.lang.Object] */
    public static final H10 d(Interpreter interpreter, int i) {
        if (interpreter.getInputTensorCount() != 3) {
            throw new IllegalArgumentException(AbstractC4244g8.j("expected 3 inputs, got ", interpreter.getInputTensorCount()).toString());
        }
        ArrayList arrayList = new ArrayList();
        int i2 = -1;
        for (int i3 = 0; i3 < 3; i3++) {
            int[] shape = interpreter.getInputTensor(i3).shape();
            if (shape.length == 4) {
                i2 = i3;
            } else if (shape.length == 3 && shape[2] == i) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        if (i2 < 0 || arrayList.size() != 2) {
            throw new IllegalArgumentException("unexpected input shapes".toString());
        }
        List k0 = SK.k0(arrayList, new F10(interpreter, 0));
        int intValue = ((Number) k0.get(0)).intValue();
        int intValue2 = ((Number) k0.get(1)).intValue();
        ?? obj = new Object();
        obj.a = intValue;
        obj.b = intValue2;
        obj.c = i2;
        return obj;
    }

    public static final void e(ByteBuffer byteBuffer, float[] fArr) {
        byteBuffer.rewind();
        byteBuffer.asFloatBuffer().put(fArr);
        byteBuffer.rewind();
    }

    public static final int f(Interpreter interpreter) {
        int outputTensorCount = interpreter.getOutputTensorCount();
        for (int i = 0; i < outputTensorCount; i++) {
            if (interpreter.getOutputTensor(i).shape().length == 4) {
                return i;
            }
        }
        throw new IllegalStateException("no state output".toString());
    }

    public static MappedByteBuffer g(Context context, String str) {
        AssetFileDescriptor openFd = context.getAssets().openFd(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(openFd.getFileDescriptor());
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, openFd.getStartOffset(), openFd.getDeclaredLength());
                PZ2.s(fileInputStream, null);
                PZ2.s(openFd, null);
                return map;
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(openFd, th);
                throw th2;
            }
        }
    }

    public static I10 h(Context context) {
        MappedByteBuffer g = g(context, "dtln/dtln_aec_128_1.tflite");
        C8363wb1 c8363wb1 = C8363wb1.a;
        Interpreter interpreter = new Interpreter(g, c8363wb1.d(1));
        try {
            try {
                return new I10(interpreter, new Interpreter(g(context, "dtln/dtln_aec_128_2.tflite"), c8363wb1.d(1)));
            } catch (Throwable th) {
                interpreter.close();
                throw th;
            }
        } finally {
            interpreter.close();
        }
    }
}

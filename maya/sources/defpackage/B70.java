package defpackage;

import android.content.Context;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class B70 {
    public static MappedByteBuffer c(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
            PZ2.s(randomAccessFile, null);
            return map;
        } finally {
        }
    }

    public final synchronized D70 a(Context context) {
        Interpreter interpreter;
        List J;
        try {
            D70 d70 = D70.n;
            if (d70 != null) {
                return d70;
            }
            D70 d702 = D70.p;
            if (d702 != null) {
                return d702;
            }
            D70 d703 = null;
            if (!Y80.f(context)) {
                return null;
            }
            C8363wb1 c8363wb1 = C8363wb1.a;
            if (!c8363wb1.f()) {
                return null;
            }
            try {
                interpreter = new Interpreter(c(Y80.e(context, Y80.a)), c8363wb1.d(2));
                J = AbstractC6140ni.J(interpreter.getInputTensor(0).shape());
            } catch (Throwable th) {
                File file = W5.a;
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                W5.c("FACE detector load failed " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(160, message) : null));
            }
            if (!J.equals(TK.m(1, 640, 640, 3))) {
                throw new IllegalStateException(("detector input " + J).toString());
            }
            File file2 = W5.a;
            W5.c("FACE detector loaded alone det=" + J);
            D70 d704 = new D70(interpreter, null);
            D70.p = d704;
            d703 = d704;
            return d703;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized D70 b(Context context) {
        D70 d70;
        try {
            d70 = D70.n;
        } catch (Throwable th) {
            D70.o = true;
            File file = W5.a;
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            W5.c("FACE engine load failed " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(160, message) : null));
        } finally {
        }
        if (d70 != null) {
            return d70;
        }
        D70 d702 = null;
        if (!D70.o && Y80.g(context)) {
            if (!C8363wb1.a.f()) {
                return null;
            }
            Interpreter interpreter = new Interpreter(c(Y80.e(context, Y80.a)), C8363wb1.a.d(2));
            Interpreter interpreter2 = new Interpreter(c(Y80.e(context, Y80.b)), C8363wb1.a.d(2));
            List J = AbstractC6140ni.J(interpreter.getInputTensor(0).shape());
            List J2 = AbstractC6140ni.J(interpreter2.getInputTensor(0).shape());
            if (!J.equals(TK.m(1, 640, 640, 3))) {
                throw new IllegalStateException(("detector input " + J).toString());
            }
            if (!J2.equals(TK.m(1, 112, 112, 3))) {
                throw new IllegalStateException(("embedder input " + J2).toString());
            }
            File file2 = W5.a;
            W5.c("FACE engine loaded det=" + J + " emb=" + J2);
            D70 d703 = new D70(interpreter, interpreter2);
            D70.n = d703;
            d702 = d703;
            return d702;
        }
        return null;
    }
}

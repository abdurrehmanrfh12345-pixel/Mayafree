package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class H72 {
    public static final void a(float[] fArr) {
        H72 h72 = I72.g;
        double d = 0.0d;
        for (float f : fArr) {
            d += f * f;
        }
        double sqrt = Math.sqrt(d);
        if (sqrt < 1.0E-9d) {
            return;
        }
        float f2 = (float) (1.0d / sqrt);
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr[i] = fArr[i] * f2;
        }
    }

    public static boolean b(Context context, String str) {
        Object rk1;
        Object rk12;
        try {
            context.getAssets().openFd(str).close();
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            H72 h72 = I72.g;
            try {
                context.getAssets().open(str).close();
                rk12 = Boolean.TRUE;
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            Object obj = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj;
            }
            rk1 = (Boolean) rk12;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static float d(float[] fArr, float[] fArr2) {
        if (fArr.length == fArr2.length && fArr.length != 0) {
            int length = fArr.length;
            double d = 0.0d;
            double d2 = 0.0d;
            double d3 = 0.0d;
            for (int i = 0; i < length; i++) {
                float f = fArr[i];
                float f2 = fArr2[i];
                d2 += f * f2;
                d += f * f;
                d3 += f2 * f2;
            }
            if (d >= 1.0E-9d && d3 >= 1.0E-9d) {
                return (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
            }
        }
        return 0.0f;
    }

    public static I72 e(Context context, String str) {
        if (AbstractC2396Xa2.p(str)) {
            str = I72.h.a();
        }
        O72 k = k(str);
        if (k != null) {
            return I72.g.h(context, k);
        }
        return null;
    }

    public static ByteBuffer i(Context context, O72 o72) {
        C0979Jk0 c0979Jk0 = C0979Jk0.a;
        if (C0979Jk0.j(context, o72.a())) {
            File file = new File(C0979Jk0.k(context, o72.a()), "model.tflite");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                PZ2.s(fileInputStream, null);
                return map;
            } finally {
            }
        } else {
            String str = o72.a;
            if (!b(context, str)) {
                return null;
            }
            try {
                AssetFileDescriptor openFd = context.getAssets().openFd(str);
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(openFd.getFileDescriptor());
                    try {
                        MappedByteBuffer map2 = fileInputStream2.getChannel().map(FileChannel.MapMode.READ_ONLY, openFd.getStartOffset(), openFd.getDeclaredLength());
                        PZ2.s(fileInputStream2, null);
                        PZ2.s(openFd, null);
                        return map2;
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
            } catch (FileNotFoundException e) {
                e.getMessage();
                InputStream open = context.getAssets().open(str);
                try {
                    byte[] g = TX2.g(open);
                    PZ2.s(open, null);
                    ByteBuffer order = ByteBuffer.allocateDirect(g.length).order(ByteOrder.nativeOrder());
                    order.put(g);
                    order.rewind();
                    return order;
                } finally {
                }
            }
        }
    }

    public static O72 j(Context context) {
        O72 k = k(AbstractC2827aT2.d(context));
        return k == null ? I72.i : k;
    }

    public static O72 k(String str) {
        Object obj;
        Iterator it = I72.k.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((O72) obj).a().equals(str)) {
                break;
            }
        }
        return (O72) obj;
    }

    public final synchronized int c(Context context, O72 o72) {
        int i;
        if (I72.o.contains(o72.a())) {
            i = 3;
        } else {
            if (!I72.n.containsKey(o72.a())) {
                C0979Jk0 c0979Jk0 = C0979Jk0.a;
                if (!C0979Jk0.j(context, o72.a())) {
                    if (!b(context, o72.a)) {
                        i = 2;
                    }
                }
            }
            i = 1;
        }
        return i;
    }

    public final void f(String str) {
        I72 i72;
        synchronized (this) {
            I72.o.remove(str);
            i72 = (I72) I72.n.remove(str);
        }
        if (i72 != null) {
            synchronized (i72.e) {
                if (i72.f) {
                    return;
                }
                i72.f = true;
                try {
                    i72.a.close();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final I72 g(Context context) {
        Object obj;
        O72 j = j(context);
        I72 h = h(context, j);
        if (h != null) {
            return h;
        }
        Iterator it = I72.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            O72 o72 = (O72) obj;
            if (!TX2.b(o72, j) && I72.g.c(context, o72) == 1) {
                break;
            }
        }
        O72 o722 = (O72) obj;
        if (o722 != null) {
            return I72.g.h(context, o722);
        }
        return null;
    }

    public final synchronized I72 h(Context context, O72 o72) {
        ByteBuffer i;
        I72 i72 = (I72) I72.n.get(o72.a());
        if (i72 != null) {
            return i72;
        }
        I72 i722 = null;
        if (I72.o.contains(o72.a())) {
            return null;
        }
        C8363wb1 c8363wb1 = C8363wb1.a;
        if (!c8363wb1.f()) {
            return null;
        }
        try {
            i = i(context, o72);
        } catch (Throwable th) {
            try {
                File file = W5.a;
                String a = o72.a();
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                W5.c("GUARDIAN model " + a + " load failed " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(120, message) : null));
            } catch (Throwable unused) {
            }
            I72.o.add(o72.a());
        }
        if (i == null) {
            o72.a();
            return null;
        }
        Interpreter interpreter = new Interpreter(i, c8363wb1.d(4));
        int[] shape = interpreter.getInputTensor(0).shape();
        int[] shape2 = interpreter.getOutputTensor(0).shape();
        J72 a2 = AbstractC8966z03.a(o72, shape);
        if (a2 == null) {
            try {
                interpreter.close();
            } catch (Throwable unused2) {
            }
            String a3 = o72.a();
            List J = AbstractC6140ni.J(shape);
            int i2 = o72.e;
            throw new IllegalStateException(a3 + ": input " + J + " is not what its spec (" + AbstractC8232w42.o(i2) + ", " + o72.f + " frames) expects");
        }
        int B = AbstractC6140ni.B(shape2);
        String a4 = o72.a();
        List J2 = AbstractC6140ni.J(shape);
        List J3 = AbstractC6140ni.J(shape2);
        J2.toString();
        J3.toString();
        a2.toString();
        try {
            File file2 = W5.a;
            W5.c("GUARDIAN model " + a4 + " loaded in=" + AbstractC6140ni.J(shape));
        } catch (Throwable unused3) {
        }
        I72 i723 = new I72(interpreter, a2, B, a4);
        I72.n.put(a4, i723);
        i722 = i723;
        return i722;
    }
}

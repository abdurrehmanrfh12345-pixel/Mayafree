package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class D70 {
    public static final B70 m = new Object();
    public static volatile D70 n;
    public static volatile boolean o;
    public static volatile D70 p;
    public final Interpreter a;
    public final Interpreter b;
    public final Object c = new Object();
    public final Bitmap d;
    public final int[] e;
    public final ByteBuffer f;
    public final HashMap g;
    public final Bitmap h;
    public final int[] i;
    public final ByteBuffer j;
    public final float[][] k;
    public final Paint l;

    public D70(Interpreter interpreter, Interpreter interpreter2) {
        this.a = interpreter;
        this.b = interpreter2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.d = Bitmap.createBitmap(640, 640, config);
        this.e = new int[409600];
        this.f = ByteBuffer.allocateDirect(4915200).order(ByteOrder.nativeOrder());
        this.h = Bitmap.createBitmap(112, 112, config);
        this.i = new int[12544];
        this.j = ByteBuffer.allocateDirect(150528).order(ByteOrder.nativeOrder());
        this.k = new float[][]{new float[128]};
        this.l = new Paint(3);
        HashMap hashMap = new HashMap();
        int outputTensorCount = interpreter.getOutputTensorCount();
        for (int i = 0; i < outputTensorCount; i++) {
            hashMap.put(Integer.valueOf(i), ByteBuffer.allocateDirect(this.a.getOutputTensor(i).numElements() * 4).order(ByteOrder.nativeOrder()));
        }
        this.g = hashMap;
    }

    public static final void a(D70 d70) {
        synchronized (d70.c) {
            try {
                d70.a.close();
            } catch (Throwable unused) {
            }
            try {
                Interpreter interpreter = d70.b;
                if (interpreter != null) {
                    interpreter.close();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList b(D70 d70, Bitmap bitmap, List list) {
        M80 m80;
        Object next;
        M80 m802;
        Iterator it;
        float f;
        d70.getClass();
        List<A70> l0 = SK.l0(SK.k0(c(d70, bitmap), new IT(11)), 5);
        ArrayList arrayList = new ArrayList();
        for (Object obj : l0) {
            if (((A70) obj).a() >= 16.0f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(d70.d(bitmap, (A70) it2.next()));
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (true) {
            boolean hasNext = it3.hasNext();
            m80 = M80.P;
            if (!hasNext) {
                break;
            }
            float[] fArr = (float[]) it3.next();
            Iterator it4 = list.iterator();
            N80 n80 = null;
            float f2 = -1.0f;
            float f3 = -1.0f;
            while (it4.hasNext()) {
                N80 n802 = (N80) it4.next();
                float f4 = -1.0f;
                for (float[] fArr2 : n802.d) {
                    if (fArr.length != fArr2.length || fArr.length == 0) {
                        it = it3;
                    } else {
                        double d = 0.0d;
                        int i = 0;
                        double d2 = 0.0d;
                        double d3 = 0.0d;
                        for (int length = fArr.length; i < length; length = length) {
                            float f5 = fArr[i];
                            float f6 = fArr2[i];
                            d2 += f5 * f6;
                            d += f5 * f5;
                            d3 += f6 * f6;
                            i++;
                            it3 = it3;
                        }
                        it = it3;
                        if (d >= 1.0E-12d && d3 >= 1.0E-12d) {
                            f = (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
                            f4 = Math.max(f4, f);
                            it3 = it;
                        }
                    }
                    f = 0.0f;
                    f4 = Math.max(f4, f);
                    it3 = it;
                }
                Iterator it5 = it3;
                if (f4 > f2) {
                    f3 = f2;
                    n80 = n802;
                    it3 = it5;
                    f2 = f4;
                } else {
                    if (f4 > f3) {
                        f3 = f4;
                    }
                    it3 = it5;
                }
            }
            Iterator it6 = it3;
            if (n80 != null) {
                if (f2 >= 0.4f && f2 - f3 >= 0.05f) {
                    m802 = M80.N;
                } else if (f2 >= 0.33f) {
                    m802 = M80.O;
                }
                arrayList3.add(new O80(m802, m802 != m80 ? null : n80, f2, f3));
                it3 = it6;
            }
            m802 = m80;
            arrayList3.add(new O80(m802, m802 != m80 ? null : n80, f2, f3));
            it3 = it6;
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        C9204zy0 k = TK.k(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        C8954yy0 it7 = k.iterator();
        while (it7.P) {
            Object next2 = it7.next();
            if (((O80) arrayList4.get(((Number) next2).intValue())).b != null) {
                arrayList5.add(next2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it8 = arrayList5.iterator();
        while (it8.hasNext()) {
            Object next3 = it8.next();
            String str = ((O80) arrayList4.get(((Number) next3).intValue())).b.a;
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(str, obj2);
            }
            ((List) obj2).add(next3);
        }
        Iterator it9 = linkedHashMap.entrySet().iterator();
        while (it9.hasNext()) {
            List list2 = (List) ((Map.Entry) it9.next()).getValue();
            if (list2.size() >= 2) {
                Iterator it10 = list2.iterator();
                if (it10.hasNext()) {
                    next = it10.next();
                    if (it10.hasNext()) {
                        float f7 = ((O80) arrayList4.get(((Number) next).intValue())).c;
                        do {
                            Object next4 = it10.next();
                            float f8 = ((O80) arrayList4.get(((Number) next4).intValue())).c;
                            if (Float.compare(f7, f8) < 0) {
                                next = next4;
                                f7 = f8;
                            }
                        } while (it10.hasNext());
                    }
                } else {
                    next = null;
                }
                Integer num = (Integer) next;
                if (num != null) {
                    int intValue = num.intValue();
                    Iterator it11 = list2.iterator();
                    while (it11.hasNext()) {
                        int intValue2 = ((Number) it11.next()).intValue();
                        if (intValue2 != intValue) {
                            arrayList4.set(intValue2, O80.a((O80) arrayList4.get(intValue2), m80, 12));
                        }
                    }
                }
            }
        }
        Map l = CP0.l(SK.w0(arrayList, arrayList4));
        ArrayList arrayList6 = new ArrayList(UK.t(l0, 10));
        for (A70 a70 : l0) {
            O80 o80 = (O80) l.get(a70);
            if (o80 == null) {
                o80 = new O80(M80.Q, null, 0.0f, 0.0f);
            }
            arrayList6.add(new C70(a70, o80));
        }
        return arrayList6;
    }

    public static ArrayList c(D70 d70, Bitmap bitmap) {
        ArrayList j;
        float[] fArr;
        List list;
        float[] fArr2;
        int i;
        synchronized (d70.c) {
            try {
                Bitmap copy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.ARGB_8888, false) : bitmap;
                int max = Math.max(copy.getWidth(), copy.getHeight());
                if (max < 1) {
                    max = 1;
                }
                float f = 640.0f / max;
                Canvas canvas = new Canvas(d70.d);
                canvas.drawColor(-16777216);
                Matrix matrix = new Matrix();
                matrix.setScale(f, f);
                canvas.drawBitmap(copy, matrix, d70.l);
                d70.d.getPixels(d70.e, 0, 640, 0, 0, 640, 640);
                d70.f.rewind();
                FloatBuffer asFloatBuffer = d70.f.asFloatBuffer();
                for (int i2 : d70.e) {
                    asFloatBuffer.put(i2 & 255);
                    asFloatBuffer.put((i2 >> 8) & 255);
                    asFloatBuffer.put((i2 >> 16) & 255);
                }
                Iterator it = d70.g.values().iterator();
                while (it.hasNext()) {
                    ((ByteBuffer) it.next()).rewind();
                }
                d70.a.runForMultipleInputsOutputs(new Object[]{d70.f}, d70.g);
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : d70.g.entrySet()) {
                    int intValue = ((Number) entry.getKey()).intValue();
                    ByteBuffer byteBuffer = (ByteBuffer) entry.getValue();
                    int[] shape = d70.a.getOutputTensor(intValue).shape();
                    int i3 = 1 <= shape.length - 1 ? shape[1] : 0;
                    if (i3 == 400) {
                        i = 32;
                    } else if (i3 == 1600) {
                        i = 16;
                    } else if (i3 == 6400) {
                        i = 8;
                    }
                    float[] fArr3 = new float[byteBuffer.capacity() / 4];
                    byteBuffer.rewind();
                    byteBuffer.asFloatBuffer().get(fArr3);
                    Integer valueOf = Integer.valueOf(i);
                    Object obj = hashMap.get(valueOf);
                    if (obj == null) {
                        obj = new HashMap();
                        hashMap.put(valueOf, obj);
                    }
                    Map map = (Map) obj;
                    Integer valueOf2 = Integer.valueOf(AbstractC6140ni.B(shape));
                    Object obj2 = map.get(valueOf2);
                    if (obj2 == null) {
                        obj2 = new ArrayList();
                        map.put(valueOf2, obj2);
                    }
                    ((List) obj2).add(fArr3);
                }
                HashMap hashMap2 = new HashMap();
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int intValue2 = ((Number) entry2.getKey()).intValue();
                    Map map2 = (Map) entry2.getValue();
                    List list2 = (List) map2.get(1);
                    if (list2 != null && list2.size() >= 2) {
                        Integer valueOf3 = Integer.valueOf(intValue2);
                        float[] fArr4 = (float[]) list2.get(0);
                        float[] fArr5 = (float[]) list2.get(1);
                        List list3 = (List) map2.get(4);
                        if (list3 != null && (fArr = (float[]) SK.M(list3)) != null && (list = (List) map2.get(10)) != null && (fArr2 = (float[]) SK.M(list)) != null) {
                            hashMap2.put(valueOf3, new ZG2(fArr4, fArr5, fArr, fArr2));
                        }
                    }
                }
                j = C7363sb1.j(hashMap2, f, 0.6f);
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    public final float[] d(Bitmap bitmap, A70 a70) {
        Object obj;
        float[] fArr;
        double d;
        int i;
        double d2;
        Object obj2 = this.c;
        synchronized (obj2) {
            try {
                try {
                    if (this.b == null) {
                        throw new IllegalStateException("detector-only engine: no prints".toString());
                    }
                    Bitmap copy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.ARGB_8888, false) : bitmap;
                    float[] fArr2 = a70.f;
                    float[] fArr3 = IJ2.a;
                    int length = fArr2.length / 2;
                    double d3 = 0.0d;
                    double d4 = 0.0d;
                    double d5 = 0.0d;
                    double d6 = 0.0d;
                    for (int i2 = 0; i2 < length; i2++) {
                        try {
                            d3 += fArr2[r24];
                            int i3 = (i2 * 2) + 1;
                            d4 += fArr2[i3];
                            d5 += fArr3[r24];
                            d6 += fArr3[i3];
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                            throw th;
                        }
                    }
                    double d7 = length;
                    double d8 = d3 / d7;
                    double d9 = d4 / d7;
                    double d10 = d5 / d7;
                    double d11 = d6 / d7;
                    int i4 = 0;
                    double d12 = 0.0d;
                    double d13 = 0.0d;
                    double d14 = 0.0d;
                    while (i4 < length) {
                        int i5 = i4 * 2;
                        try {
                            d = fArr2[i5] - d8;
                            i = i5 + 1;
                            obj = obj2;
                            d2 = fArr2[i] - d9;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                            throw th;
                        }
                        try {
                            float f = fArr3[i5];
                            Bitmap bitmap2 = copy;
                            double d15 = f - d10;
                            double d16 = fArr3[i] - d11;
                            d12 = (d2 * d2) + (d * d) + d12;
                            d13 = (d2 * d16) + (d * d15) + d13;
                            d14 = ((d * d16) - (d2 * d15)) + d14;
                            i4++;
                            fArr2 = fArr2;
                            copy = bitmap2;
                            obj2 = obj;
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    }
                    obj = obj2;
                    Bitmap bitmap3 = copy;
                    if (d12 < 1.0E-9d) {
                        fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
                    } else {
                        double d17 = d13 / d12;
                        double d18 = d14 / d12;
                        double d19 = d10 - ((d17 * d8) - (d18 * d9));
                        double d20 = d11 - ((d9 * d17) + (d8 * d18));
                        float f2 = (float) d17;
                        fArr = new float[]{f2, (float) (-d18), (float) d19, (float) d18, f2, (float) d20};
                    }
                    Canvas canvas = new Canvas(this.h);
                    canvas.drawColor(-16777216);
                    Matrix matrix = new Matrix();
                    matrix.setValues(new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], 0.0f, 0.0f, 1.0f});
                    canvas.drawBitmap(bitmap3, matrix, this.l);
                    this.h.getPixels(this.i, 0, 112, 0, 0, 112, 112);
                    float[] e = e(false);
                    float[] e2 = e(true);
                    float[] b = NP2.b(e);
                    float[] b2 = NP2.b(e2);
                    int length2 = b.length;
                    float[] fArr4 = new float[length2];
                    for (int i6 = 0; i6 < length2; i6++) {
                        fArr4[i6] = b[i6] + b2[i6];
                    }
                    float[] b3 = NP2.b(fArr4);
                    return b3;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final float[] e(boolean z) {
        ByteBuffer byteBuffer = this.j;
        byteBuffer.rewind();
        FloatBuffer asFloatBuffer = byteBuffer.asFloatBuffer();
        for (int i = 0; i < 112; i++) {
            for (int i2 = 0; i2 < 112; i2++) {
                int i3 = this.i[(i * 112) + (z ? 111 - i2 : i2)];
                asFloatBuffer.put((i3 >> 16) & 255);
                asFloatBuffer.put((i3 >> 8) & 255);
                asFloatBuffer.put(i3 & 255);
            }
        }
        Interpreter interpreter = this.b;
        if (interpreter == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        float[][] fArr = this.k;
        interpreter.run(byteBuffer, fArr);
        float[] fArr2 = fArr[0];
        return Arrays.copyOf(fArr2, fArr2.length);
    }
}

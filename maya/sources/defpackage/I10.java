package defpackage;

import java.nio.ByteBuffer;
import java.util.HashMap;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class I10 {
    public final Interpreter a;
    public final Interpreter b;
    public final Object[] c;
    public final Object[] d;
    public final HashMap e;
    public final HashMap f;
    public final ByteBuffer g;
    public final ByteBuffer h;
    public final ByteBuffer i;
    public final ByteBuffer j;
    public final ByteBuffer k;
    public final ByteBuffer l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public final ByteBuffer o;
    public final ByteBuffer p;

    public I10(Interpreter interpreter, Interpreter interpreter2) {
        this.a = interpreter;
        this.b = interpreter2;
        HashMap hashMap = new HashMap();
        this.e = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f = hashMap2;
        H10 d = G10.d(interpreter, 257);
        H10 d2 = G10.d(interpreter2, 512);
        ByteBuffer a = G10.a(257);
        this.g = a;
        ByteBuffer a2 = G10.a(257);
        this.h = a2;
        int i = d.c;
        ByteBuffer a3 = G10.a(interpreter.getInputTensor(i).numElements());
        this.i = a3;
        ByteBuffer a4 = G10.a(interpreter.getInputTensor(i).numElements());
        this.j = a4;
        ByteBuffer a5 = G10.a(257);
        this.k = a5;
        ByteBuffer a6 = G10.a(512);
        this.l = a6;
        ByteBuffer a7 = G10.a(512);
        this.m = a7;
        int i2 = d2.c;
        ByteBuffer a8 = G10.a(interpreter2.getInputTensor(i2).numElements());
        this.n = a8;
        ByteBuffer a9 = G10.a(interpreter2.getInputTensor(i2).numElements());
        this.o = a9;
        ByteBuffer a10 = G10.a(512);
        this.p = a10;
        Object[] objArr = new Object[3];
        objArr[d.a] = a;
        objArr[d.b] = a2;
        objArr[i] = a3;
        AbstractC6140ni.E(objArr);
        this.c = objArr;
        Object[] objArr2 = new Object[3];
        objArr2[d2.a] = a6;
        objArr2[d2.b] = a7;
        objArr2[i2] = a8;
        AbstractC6140ni.E(objArr2);
        this.d = objArr2;
        hashMap.put(Integer.valueOf(G10.c(interpreter, 257)), a5);
        hashMap.put(Integer.valueOf(G10.f(interpreter)), a4);
        hashMap2.put(Integer.valueOf(G10.c(interpreter2, 512)), a10);
        hashMap2.put(Integer.valueOf(G10.f(interpreter2)), a9);
    }

    public final void a(float[] fArr, float[] fArr2, float[] fArr3) {
        G10.e(this.l, fArr);
        G10.e(this.m, fArr2);
        ByteBuffer byteBuffer = this.n;
        byteBuffer.rewind();
        ByteBuffer byteBuffer2 = this.p;
        byteBuffer2.rewind();
        ByteBuffer byteBuffer3 = this.o;
        byteBuffer3.rewind();
        this.b.runForMultipleInputsOutputs(this.d, this.f);
        byteBuffer2.rewind();
        byteBuffer2.asFloatBuffer().get(fArr3);
        byteBuffer3.rewind();
        byteBuffer.rewind();
        byteBuffer.put(byteBuffer3);
        byteBuffer.rewind();
        byteBuffer3.rewind();
    }

    public final void b(float[] fArr, float[] fArr2, float[] fArr3) {
        G10.e(this.g, fArr);
        G10.e(this.h, fArr2);
        ByteBuffer byteBuffer = this.i;
        byteBuffer.rewind();
        ByteBuffer byteBuffer2 = this.k;
        byteBuffer2.rewind();
        ByteBuffer byteBuffer3 = this.j;
        byteBuffer3.rewind();
        this.a.runForMultipleInputsOutputs(this.c, this.e);
        byteBuffer2.rewind();
        byteBuffer2.asFloatBuffer().get(fArr3);
        byteBuffer3.rewind();
        byteBuffer.rewind();
        byteBuffer.put(byteBuffer3);
        byteBuffer.rewind();
        byteBuffer3.rewind();
    }
}

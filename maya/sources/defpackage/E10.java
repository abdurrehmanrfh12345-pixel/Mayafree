package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class E10 implements InterfaceC6223o20 {
    public final I10 a;
    public final int b = 20;
    public final C4526hF2 c = new C4526hF2(14);
    public final float[] d = new float[512];
    public final float[] e = new float[512];
    public final float[] f = new float[512];
    public final float[] g = new float[512];
    public final float[] h = new float[512];
    public final float[] i = new float[512];
    public final float[] j = new float[512];
    public final float[] k = new float[257];
    public final float[] l = new float[257];
    public final float[] m = new float[257];
    public final float[] n = new float[512];
    public final float[] o = new float[512];
    public final NK p = new NK(32768);
    public final NK q = new NK(4096);
    public final NK r;
    public int s;
    public boolean t;
    public double u;
    public double v;
    public long w;
    public long x;

    public E10(I10 i10) {
        this.a = i10;
        NK nk = new NK(4096);
        this.r = nk;
        nk.i(128);
    }

    @Override // defpackage.InterfaceC6223o20
    public final void a(int i) {
        int max = Math.max(0, i - this.b) * 16;
        int i2 = max - this.s;
        NK nk = this.p;
        if (i2 > 0) {
            float[] fArr = (float[]) nk.e;
            int min = Math.min(i2, fArr.length - nk.d);
            for (int i3 = 0; i3 < min; i3++) {
                int i4 = (nk.c - 1) & nk.b;
                nk.c = i4;
                fArr[i4] = 0.0f;
                nk.d++;
            }
        } else if (i2 < 0) {
            int min2 = Math.min(-i2, nk.d);
            nk.c = (nk.c + min2) & nk.b;
            nk.d -= min2;
        }
        this.s = max;
    }

    @Override // defpackage.InterfaceC6223o20
    public final boolean b(short[] sArr, short[] sArr2) {
        NK nk;
        NK nk2;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        int i = 0;
        if (this.t || sArr2.length < sArr.length) {
            return false;
        }
        int length = sArr.length;
        int i2 = 0;
        while (true) {
            nk = this.q;
            if (i2 >= length) {
                break;
            }
            nk.h(sArr[i2] / 32768.0f);
            i2++;
        }
        while (true) {
            int i3 = nk.d;
            nk2 = this.r;
            if (i3 < 128) {
                break;
            }
            NK nk3 = this.p;
            if (nk3.d < 128) {
                break;
            }
            float[] fArr7 = this.o;
            float[] fArr8 = this.m;
            I10 i10 = this.a;
            float[] fArr9 = this.d;
            System.arraycopy(fArr9, 128, fArr9, i, 384);
            float[] fArr10 = this.e;
            System.arraycopy(fArr10, 128, fArr10, i, 384);
            int i4 = i;
            for (int i5 = 128; i4 < i5; i5 = 128) {
                int i6 = i4 + 384;
                fArr9[i6] = nk.g();
                fArr10[i6] = nk3.g();
                i4++;
            }
            int i7 = i;
            while (true) {
                fArr = this.j;
                fArr2 = this.i;
                fArr3 = this.h;
                fArr4 = this.g;
                if (i7 >= 512) {
                    break;
                }
                fArr4[i7] = fArr9[i7];
                fArr3[i7] = 0.0f;
                fArr2[i7] = fArr10[i7];
                fArr[i7] = 0.0f;
                i7++;
            }
            C4526hF2 c4526hF2 = this.c;
            c4526hF2.N(fArr4, fArr3, false);
            c4526hF2.N(fArr2, fArr, false);
            double d = 0.0d;
            NK nk4 = nk;
            double d2 = 0.0d;
            int i8 = 0;
            while (true) {
                fArr5 = this.k;
                fArr6 = this.l;
                if (i8 >= 257) {
                    break;
                }
                float f = fArr4[i8];
                float f2 = fArr3[i8];
                float f3 = (f2 * f2) + (f * f);
                C4526hF2 c4526hF22 = c4526hF2;
                fArr5[i8] = (float) Math.sqrt(f3);
                float f4 = fArr2[i8];
                float f5 = fArr[i8];
                float sqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4));
                fArr6[i8] = sqrt;
                double d3 = sqrt;
                d2 = (d3 * d3) + d2;
                i8++;
                c4526hF2 = c4526hF22;
            }
            C4526hF2 c4526hF23 = c4526hF2;
            long nanoTime = System.nanoTime();
            try {
                i10.b(fArr5, fArr6, fArr8);
                for (int i9 = 0; i9 < 257; i9++) {
                    fArr4[i9] = fArr4[i9] * fArr8[i9];
                    fArr3[i9] = fArr3[i9] * fArr8[i9];
                }
                for (int i11 = 1; i11 < 256; i11++) {
                    int i12 = 512 - i11;
                    fArr4[i12] = fArr4[i11];
                    fArr3[i12] = -fArr3[i11];
                }
                c4526hF23.N(fArr4, fArr3, true);
                float f6 = 1.0f / 512;
                for (int i13 = 0; i13 < 512; i13++) {
                    fArr4[i13] = fArr4[i13] * f6;
                    fArr3[i13] = fArr3[i13] * f6;
                }
                float[] fArr11 = this.n;
                System.arraycopy(fArr4, 0, fArr11, 0, 512);
                i10.a(fArr11, fArr10, fArr7);
                this.w = (System.nanoTime() - nanoTime) + this.w;
                this.x++;
                float[] fArr12 = this.f;
                System.arraycopy(fArr12, 128, fArr12, 0, 384);
                for (int i14 = 384; i14 < 512; i14++) {
                    fArr12[i14] = 0.0f;
                }
                for (int i15 = 0; i15 < 512; i15++) {
                    fArr12[i15] = fArr12[i15] + fArr7[i15];
                }
                double d4 = 0.0d;
                for (int i16 = 0; i16 < 128; i16++) {
                    nk2.h(fArr12[i16]);
                    double d5 = fArr9[i16 + 384];
                    d = (d5 * d5) + d;
                    double d6 = fArr12[i16];
                    d4 += d6 * d6;
                }
                if (d2 / 262144.0d > 3.0E-6d) {
                    this.u = (d * 0.02d) + (this.u * 0.98d);
                    this.v = (d4 * 0.02d) + (this.v * 0.98d);
                }
                nk = nk4;
                i = 0;
            } catch (Throwable unused) {
                return false;
            }
        }
        int i17 = nk2.d;
        if (i17 < sArr.length) {
            nk2.i(sArr.length - i17);
        }
        int length2 = sArr.length;
        for (int i18 = 0; i18 < length2; i18++) {
            sArr2[i18] = (short) BU2.l(AbstractC4078fT0.e(nk2.g() * 32768.0f), -32768, 32767);
        }
        return true;
    }

    @Override // defpackage.InterfaceC6223o20
    public final int c() {
        return 512;
    }

    @Override // defpackage.InterfaceC6223o20
    public final void close() {
        if (this.t) {
            return;
        }
        this.t = true;
        try {
            I10 i10 = this.a;
            i10.getClass();
            try {
                i10.a.close();
            } catch (Throwable unused) {
            }
            i10.b.close();
        } catch (Throwable unused2) {
        }
    }

    @Override // defpackage.InterfaceC6223o20
    public final boolean d(float[] fArr) {
        float f = Float.NaN;
        fArr[0] = Float.NaN;
        double d = this.v;
        if (d > 1.0E-14d) {
            double d2 = this.u;
            if (d2 > 1.0E-14d) {
                f = (float) (Math.log10(d2 / d) * 10.0d);
            }
        }
        fArr[1] = f;
        fArr[2] = (this.s / 16) + this.b;
        return true;
    }

    @Override // defpackage.InterfaceC6223o20
    public final float e() {
        if (this.x == 0) {
            return Float.NaN;
        }
        return (float) ((this.w / r0) / 1000.0d);
    }

    @Override // defpackage.InterfaceC6223o20
    public final boolean f(short[] sArr) {
        if (this.t) {
            return false;
        }
        for (short s : sArr) {
            this.p.h(s / 32768.0f);
        }
        return true;
    }

    @Override // defpackage.InterfaceC6223o20
    public final boolean g() {
        if (this.t) {
            return false;
        }
        try {
            I10 i10 = this.a;
            ByteBuffer byteBuffer = i10.i;
            byteBuffer.rewind();
            while (byteBuffer.hasRemaining()) {
                byteBuffer.put((byte) 0);
            }
            byteBuffer.rewind();
            ByteBuffer byteBuffer2 = i10.n;
            byteBuffer2.rewind();
            while (byteBuffer2.hasRemaining()) {
                byteBuffer2.put((byte) 0);
            }
            byteBuffer2.rewind();
            NK nk = this.q;
            nk.c = 0;
            nk.d = 0;
            NK nk2 = this.r;
            nk2.c = 0;
            nk2.d = 0;
            NK nk3 = this.p;
            nk3.c = 0;
            nk3.d = 0;
            nk3.i(this.s);
            AbstractC6140ni.r(this.d, 0.0f);
            AbstractC6140ni.r(this.e, 0.0f);
            AbstractC6140ni.r(this.f, 0.0f);
            nk2.i(128);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}

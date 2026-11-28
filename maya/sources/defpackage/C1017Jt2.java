package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.tensorflow.lite.Interpreter;

/* renamed from: Jt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1017Jt2 implements InterfaceC0705Gt2 {
    public final /* synthetic */ int N;
    public int O;
    public final Object P;
    public final Object Q;
    public final Object R;
    public Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;
    public Object a0;

    public C1017Jt2(C6961qz2 c6961qz2) {
        this.N = 2;
        this.P = c6961qz2;
        this.T = new float[1760];
        this.Q = new C3886ei();
        this.R = new C3222c30(0);
        this.S = new float[][]{new float[1760]};
        float[][] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = new float[32];
        }
        this.U = new float[][][][]{new float[][][]{fArr}};
        float[][][] fArr2 = new float[76][];
        for (int i2 = 0; i2 < 76; i2++) {
            float[][] fArr3 = new float[32];
            for (int i3 = 0; i3 < 32; i3++) {
                fArr3[i3] = new float[1];
            }
            fArr2[i2] = fArr3;
        }
        this.V = new float[][][][]{fArr2};
        this.W = new float[][][][]{new float[][][]{new float[][]{new float[96]}}};
        float[][] fArr4 = new float[25];
        for (int i4 = 0; i4 < 25; i4++) {
            fArr4[i4] = new float[96];
        }
        this.X = new float[][][]{fArr4};
        this.Y = new float[][]{new float[1]};
        this.Z = new float[][]{new float[1]};
        this.a0 = new float[][]{new float[1]};
    }

    public void c() {
        int C = AbstractC8195vw.C(this.O);
        if (C == 0 || C == 1) {
            i();
            return;
        }
        if (C == 2 || C == 3) {
            this.O = 3;
        } else {
            if (C == 4) {
                return;
            }
            throw new IllegalStateException("State " + AbstractC2628Zg2.w(this.O) + " is not handled");
        }
    }

    public int d(int i) {
        int i2;
        C6372od1 c6372od1 = (C6372od1) this.P;
        int i3 = c6372od1.b;
        if (i3 < 0) {
            throw new IllegalArgumentException("fromIndex(0) > toIndex(" + i3 + ')');
        }
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int c = c6372od1.c(i2);
                if (c >= i) {
                    if (c <= i) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = -(i5 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public float e(int i, int i2, boolean z) {
        InterfaceC5223k20 interfaceC5223k20;
        float f;
        C6372od1 c6372od1 = (C6372od1) this.P;
        if (i >= c6372od1.b - 1) {
            f = i2;
        } else {
            int c = c6372od1.c(i);
            int c2 = c6372od1.c(i + 1);
            if (i2 == c) {
                f = c;
            } else {
                int i3 = c2 - c;
                C0913It2 c0913It2 = (C0913It2) ((C6622pd1) this.Q).f(c);
                if (c0913It2 == null || (interfaceC5223k20 = c0913It2.b) == null) {
                    interfaceC5223k20 = (InterfaceC5223k20) this.R;
                }
                float f2 = i3;
                float c3 = interfaceC5223k20.c((i2 - c) / f2);
                if (z) {
                    return c3;
                }
                f = (f2 * c3) + c;
            }
        }
        return f / ((float) 1000);
    }

    @Override // defpackage.InterfaceC0705Gt2
    public int f() {
        return 0;
    }

    public void g(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        float[] fArr;
        float[] fArr2;
        boolean z = ((C4804iM1) this.a0) != null;
        AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) this.W;
        C6622pd1 c6622pd1 = (C6622pd1) this.Q;
        C6372od1 c6372od1 = (C6372od1) this.P;
        if (abstractC7869ud4 == null) {
            this.W = abstractC7869ud.c();
            this.X = abstractC7869ud3.c();
            int i = c6372od1.b;
            float[] fArr3 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr3[i2] = c6372od1.c(i2) / ((float) 1000);
            }
            this.T = fArr3;
            int i3 = c6372od1.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                C0913It2 c0913It2 = (C0913It2) c6622pd1.f(c6372od1.c(i4));
                int i5 = c0913It2 != null ? c0913It2.c : 0;
                if (i5 != 0) {
                    z = true;
                }
                iArr[i4] = i5;
            }
            this.S = iArr;
        }
        if (z) {
            if (((C4804iM1) this.a0) != null) {
                AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) this.Y;
                if (abstractC7869ud5 == null) {
                    abstractC7869ud5 = null;
                }
                if (TX2.b(abstractC7869ud5, abstractC7869ud)) {
                    AbstractC7869ud abstractC7869ud6 = (AbstractC7869ud) this.Z;
                    if (abstractC7869ud6 == null) {
                        abstractC7869ud6 = null;
                    }
                    if (TX2.b(abstractC7869ud6, abstractC7869ud2)) {
                        return;
                    }
                }
            }
            this.Y = abstractC7869ud;
            this.Z = abstractC7869ud2;
            int b = abstractC7869ud.b() + (abstractC7869ud.b() % 2);
            this.U = new float[b];
            this.V = new float[b];
            int i6 = c6372od1.b;
            float[][] fArr4 = new float[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                int c = c6372od1.c(i7);
                if (c != 0) {
                    if (c != this.O) {
                        fArr = new float[b];
                        C0913It2 c0913It22 = (C0913It2) c6622pd1.f(c);
                        for (int i8 = 0; i8 < b; i8++) {
                            fArr[i8] = c0913It22.a.a(i8);
                        }
                    } else if (c6622pd1.b(c)) {
                        fArr = new float[b];
                        C0913It2 c0913It23 = (C0913It2) c6622pd1.f(c);
                        for (int i9 = 0; i9 < b; i9++) {
                            fArr[i9] = c0913It23.a.a(i9);
                        }
                    } else {
                        fArr2 = new float[b];
                        for (int i10 = 0; i10 < b; i10++) {
                            fArr2[i10] = abstractC7869ud2.a(i10);
                        }
                    }
                    fArr2 = fArr;
                } else if (c6622pd1.b(c)) {
                    fArr = new float[b];
                    C0913It2 c0913It24 = (C0913It2) c6622pd1.f(c);
                    for (int i11 = 0; i11 < b; i11++) {
                        fArr[i11] = c0913It24.a.a(i11);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[b];
                    for (int i12 = 0; i12 < b; i12++) {
                        fArr2[i12] = abstractC7869ud.a(i12);
                    }
                }
                fArr4[i7] = fArr2;
            }
            int[] iArr2 = (int[]) this.S;
            if (iArr2 == null) {
                iArr2 = null;
            }
            float[] fArr5 = (float[]) this.T;
            this.a0 = new C4804iM1(iArr2, fArr5 != null ? fArr5 : null, fArr4);
        }
    }

    public C7960uz2 h(short[] sArr) {
        C0589Fq2 c0589Fq2 = null;
        if (sArr.length != 1280 || ((C6961qz2) this.P).i) {
            return null;
        }
        float[] fArr = (float[]) this.T;
        System.arraycopy(fArr, 1280, fArr, 0, 480);
        for (int i = 0; i < 1280; i++) {
            ((float[]) this.T)[i + 480] = sArr[i];
        }
        int i2 = this.O;
        if (i2 < 1760) {
            int i3 = i2 + 1280;
            this.O = i3;
            if (i3 < 1760) {
                return null;
            }
        }
        System.arraycopy((float[]) this.T, 0, ((float[][]) this.S)[0], 0, 1760);
        synchronized (((C6961qz2) this.P).h) {
            if (((C6961qz2) this.P).i) {
                return null;
            }
            ((C6961qz2) this.P).a.run((float[][]) this.S, (float[][][][]) this.U);
            for (int i4 = 0; i4 < 8; i4++) {
                float[] fArr2 = new float[32];
                for (int i5 = 0; i5 < 32; i5++) {
                    fArr2[i5] = (((float[][][][]) this.U)[0][0][i4][i5] / 10.0f) + 2.0f;
                }
                ((C3886ei) this.Q).h(fArr2);
            }
            while (((C3886ei) this.Q).d() > 100) {
                ((C3886ei) this.Q).o();
            }
            if (((C3886ei) this.Q).d() < 76) {
                return null;
            }
            int d = ((C3886ei) this.Q).d() - 76;
            for (int i6 = 0; i6 < 76; i6++) {
                float[] fArr3 = (float[]) ((C3886ei) this.Q).get(d + i6);
                for (int i7 = 0; i7 < 32; i7++) {
                    ((float[][][][]) this.V)[0][i6][i7][0] = fArr3[i7];
                }
            }
            synchronized (((C6961qz2) this.P).h) {
                if (((C6961qz2) this.P).i) {
                    return null;
                }
                ((C6961qz2) this.P).b.run((float[][][][]) this.V, (float[][][][]) this.W);
                C3222c30 c3222c30 = (C3222c30) this.R;
                float[] fArr4 = ((float[][][][]) this.W)[0][0][0];
                float[] copyOf = Arrays.copyOf(fArr4, fArr4.length);
                C3886ei c3886ei = c3222c30.a;
                c3886ei.h(copyOf);
                while (c3886ei.d() > 40) {
                    c3886ei.o();
                }
                if (((C3222c30) this.R).a.d() < 25) {
                    return null;
                }
                int d2 = ((C3222c30) this.R).a.d() - 25;
                for (int i8 = 0; i8 < 25; i8++) {
                    System.arraycopy((float[]) ((C3222c30) this.R).a.get(d2 + i8), 0, ((float[][][]) this.X)[0][i8], 0, 96);
                }
                synchronized (((C6961qz2) this.P).h) {
                    try {
                        if (((C6961qz2) this.P).i) {
                            return null;
                        }
                        ((C6961qz2) this.P).c.run((float[][][]) this.X, (float[][]) this.Y);
                        ((C6961qz2) this.P).d.run((float[][][]) this.X, (float[][]) this.Z);
                        Interpreter interpreter = ((C6961qz2) this.P).e;
                        if (interpreter != null) {
                            interpreter.run((float[][][]) this.X, (float[][]) this.a0);
                            c0589Fq2 = C0589Fq2.a;
                        }
                        if (c0589Fq2 == null) {
                            ((float[][]) this.a0)[0][0] = 0.0f;
                        }
                        return new C7960uz2(((float[][]) this.Y)[0][0], ((float[][]) this.Z)[0][0], ((float[][]) this.a0)[0][0]);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public void i() {
        int C = AbstractC8195vw.C(this.O);
        if (C == 0) {
            this.O = 5;
            return;
        }
        if (C != 1 && C != 2 && C != 3) {
            if (C == 4) {
                return;
            }
            throw new IllegalStateException("State " + AbstractC2628Zg2.w(this.O) + " is not handled");
        }
        this.O = 5;
        ((C2165Uv) this.a0).b((C5731m40) this.S);
        this.U = null;
        C5731m40 c5731m40 = (C5731m40) this.S;
        if (c5731m40 == null) {
            ((C2165Uv) this.Y).b(null);
            return;
        }
        Objects.toString(c5731m40);
        C5731m40 c5731m402 = (C5731m40) this.S;
        c5731m402.getClass();
        c5731m402.h.execute(new RunnableC2725a40(c5731m402, 4));
        ((C5731m40) this.S).i.a(new WB1(this, 18), (Executor) this.Q);
        this.S = null;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        int i = 0;
        long m = BU2.m((j / 1000000) - 0, 0L, n());
        if (m < 0) {
            return abstractC7869ud3;
        }
        g(abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
        if (((C4804iM1) this.a0) == null) {
            AbstractC7869ud o = o((m - 1) * 1000000, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
            AbstractC7869ud o2 = o(m * 1000000, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
            int b = o.b();
            while (i < b) {
                AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) this.X;
                if (abstractC7869ud4 == null) {
                    abstractC7869ud4 = null;
                }
                abstractC7869ud4.e((o.a(i) - o2.a(i)) * 1000.0f, i);
                i++;
            }
            AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) this.X;
            if (abstractC7869ud5 == null) {
                return null;
            }
            return abstractC7869ud5;
        }
        int i2 = (int) m;
        float e = e(d(i2), i2, false);
        C4804iM1 c4804iM1 = (C4804iM1) this.a0;
        if (c4804iM1 == null) {
            c4804iM1 = null;
        }
        float[] fArr = (float[]) this.V;
        if (fArr == null) {
            fArr = null;
        }
        C2005Th[][] c2005ThArr = (C2005Th[][]) c4804iM1.O;
        float f = c2005ThArr[0][0].a;
        if (e < f) {
            e = f;
        } else if (e > c2005ThArr[c2005ThArr.length - 1][0].b) {
            e = c2005ThArr[c2005ThArr.length - 1][0].b;
        }
        int length = c2005ThArr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < fArr.length) {
                C2005Th c2005Th = c2005ThArr[i3][i5];
                if (e <= c2005Th.b) {
                    if (c2005Th.r) {
                        fArr[i4] = c2005Th.n;
                        fArr[i4 + 1] = c2005Th.o;
                    } else {
                        c2005Th.c(e);
                        fArr[i4] = c2005ThArr[i3][i5].a();
                        fArr[i4 + 1] = c2005ThArr[i3][i5].b();
                    }
                    z = true;
                }
                i4 += 2;
                i5++;
            }
            if (z) {
                break;
            }
        }
        float[] fArr2 = (float[]) this.V;
        if (fArr2 == null) {
            fArr2 = null;
        }
        int length2 = fArr2.length;
        while (i < length2) {
            AbstractC7869ud abstractC7869ud6 = (AbstractC7869ud) this.X;
            if (abstractC7869ud6 == null) {
                abstractC7869ud6 = null;
            }
            float[] fArr3 = (float[]) this.V;
            if (fArr3 == null) {
                fArr3 = null;
            }
            abstractC7869ud6.e(fArr3[i], i);
            i++;
        }
        AbstractC7869ud abstractC7869ud7 = (AbstractC7869ud) this.X;
        if (abstractC7869ud7 == null) {
            return null;
        }
        return abstractC7869ud7;
    }

    @Override // defpackage.InterfaceC0705Gt2
    public int n() {
        return this.O;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        int i;
        AbstractC7869ud abstractC7869ud4 = abstractC7869ud;
        AbstractC7869ud abstractC7869ud5 = abstractC7869ud2;
        int i2 = 0;
        int m = (int) BU2.m((j / 1000000) - 0, 0L, n());
        C6622pd1 c6622pd1 = (C6622pd1) this.Q;
        if (c6622pd1.b(m)) {
            return ((C0913It2) c6622pd1.f(m)).a;
        }
        if (m >= this.O) {
            return abstractC7869ud5;
        }
        if (m <= 0) {
            return abstractC7869ud4;
        }
        g(abstractC7869ud4, abstractC7869ud5, abstractC7869ud3);
        if (((C4804iM1) this.a0) == null) {
            int d = d(m);
            float e = e(d, m, true);
            C6372od1 c6372od1 = (C6372od1) this.P;
            int c = c6372od1.c(d);
            if (c6622pd1.b(c)) {
                abstractC7869ud4 = ((C0913It2) c6622pd1.f(c)).a;
            }
            int c2 = c6372od1.c(d + 1);
            if (c6622pd1.b(c2)) {
                abstractC7869ud5 = ((C0913It2) c6622pd1.f(c2)).a;
            }
            AbstractC7869ud abstractC7869ud6 = (AbstractC7869ud) this.W;
            if (abstractC7869ud6 == null) {
                abstractC7869ud6 = null;
            }
            int b = abstractC7869ud6.b();
            while (i2 < b) {
                AbstractC7869ud abstractC7869ud7 = (AbstractC7869ud) this.W;
                if (abstractC7869ud7 == null) {
                    abstractC7869ud7 = null;
                }
                float a = abstractC7869ud4.a(i2);
                float a2 = abstractC7869ud5.a(i2);
                C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
                abstractC7869ud7.e((a2 * e) + ((1 - e) * a), i2);
                i2++;
            }
            AbstractC7869ud abstractC7869ud8 = (AbstractC7869ud) this.W;
            if (abstractC7869ud8 == null) {
                return null;
            }
            return abstractC7869ud8;
        }
        float e2 = e(d(m), m, false);
        C4804iM1 c4804iM1 = (C4804iM1) this.a0;
        if (c4804iM1 == null) {
            c4804iM1 = null;
        }
        float[] fArr = (float[]) this.U;
        if (fArr == null) {
            fArr = null;
        }
        C2005Th[][] c2005ThArr = (C2005Th[][]) c4804iM1.O;
        float f = c2005ThArr[0][0].a;
        if (e2 < f || e2 > c2005ThArr[c2005ThArr.length - 1][0].b) {
            if (e2 > c2005ThArr[c2005ThArr.length - 1][0].b) {
                i = c2005ThArr.length - 1;
                f = c2005ThArr[c2005ThArr.length - 1][0].b;
            } else {
                i = 0;
            }
            float f2 = e2 - f;
            int i3 = 0;
            int i4 = 0;
            while (i3 < fArr.length) {
                C2005Th c2005Th = c2005ThArr[i][i4];
                if (c2005Th.r) {
                    float f3 = c2005Th.a;
                    float f4 = c2005Th.k;
                    float f5 = c2005Th.e;
                    float f6 = c2005Th.c;
                    fArr[i3] = (c2005Th.n * f2) + AbstractC4244g8.c(f5, f6, (f - f3) * f4, f6);
                    float f7 = (f - f3) * f4;
                    float f8 = c2005Th.f;
                    float f9 = c2005Th.d;
                    fArr[i3 + 1] = (c2005Th.o * f2) + AbstractC4244g8.c(f8, f9, f7, f9);
                } else {
                    c2005Th.c(f);
                    C2005Th c2005Th2 = c2005ThArr[i][i4];
                    fArr[i3] = (c2005Th2.a() * f2) + (c2005Th2.l * c2005Th2.h) + c2005Th2.n;
                    C2005Th c2005Th3 = c2005ThArr[i][i4];
                    fArr[i3 + 1] = (c2005Th3.b() * f2) + (c2005Th3.m * c2005Th3.i) + c2005Th3.o;
                }
                i3 += 2;
                i4++;
            }
        } else {
            int length = c2005ThArr.length;
            boolean z = false;
            for (int i5 = 0; i5 < length; i5++) {
                int i6 = 0;
                int i7 = 0;
                while (i6 < fArr.length) {
                    C2005Th c2005Th4 = c2005ThArr[i5][i7];
                    if (e2 <= c2005Th4.b) {
                        if (c2005Th4.r) {
                            float f10 = c2005Th4.a;
                            float f11 = c2005Th4.k;
                            float f12 = c2005Th4.e;
                            float f13 = c2005Th4.c;
                            fArr[i6] = AbstractC4244g8.c(f12, f13, (e2 - f10) * f11, f13);
                            float f14 = c2005Th4.f;
                            float f15 = c2005Th4.d;
                            fArr[i6 + 1] = AbstractC4244g8.c(f14, f15, (e2 - f10) * f11, f15);
                        } else {
                            c2005Th4.c(e2);
                            C2005Th c2005Th5 = c2005ThArr[i5][i7];
                            fArr[i6] = (c2005Th5.l * c2005Th5.h) + c2005Th5.n;
                            fArr[i6 + 1] = (c2005Th5.m * c2005Th5.i) + c2005Th5.o;
                        }
                        z = true;
                    }
                    i6 += 2;
                    i7++;
                }
                if (z) {
                    break;
                }
            }
        }
        float[] fArr2 = (float[]) this.U;
        if (fArr2 == null) {
            fArr2 = null;
        }
        int length2 = fArr2.length;
        while (i2 < length2) {
            AbstractC7869ud abstractC7869ud9 = (AbstractC7869ud) this.W;
            if (abstractC7869ud9 == null) {
                abstractC7869ud9 = null;
            }
            float[] fArr3 = (float[]) this.U;
            if (fArr3 == null) {
                fArr3 = null;
            }
            abstractC7869ud9.e(fArr3[i2], i2);
            i2++;
        }
        AbstractC7869ud abstractC7869ud10 = (AbstractC7869ud) this.W;
        if (abstractC7869ud10 == null) {
            return null;
        }
        return abstractC7869ud10;
    }

    public String toString() {
        switch (this.N) {
            case 1:
                return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString((C5373kd2) this.U, "SURFACE_REQUEST_NOT_CONFIGURED");
            default:
                return super.toString();
        }
    }

    public C1017Jt2(C1961Sw c1961Sw, Executor executor, Executor executor2) {
        this.N = 1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = null;
        this.O = 1;
        this.X = new C5196jw0(new IllegalStateException("Cannot close the encoder before configuring."), 1);
        this.Y = null;
        this.Z = new C5196jw0(new IllegalStateException("Cannot close the encoder before configuring."), 1);
        this.a0 = null;
        this.P = executor2;
        this.Q = executor;
        this.R = c1961Sw;
    }

    public C1017Jt2(C6372od1 c6372od1, C6622pd1 c6622pd1, int i, C3229c5 c3229c5) {
        this.N = 0;
        this.P = c6372od1;
        this.Q = c6622pd1;
        this.O = i;
        this.R = c3229c5;
    }
}

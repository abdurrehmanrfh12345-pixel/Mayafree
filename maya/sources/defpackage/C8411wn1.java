package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;

/* renamed from: wn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8411wn1 extends AbstractC0472En1 {
    public final RuntimeShader e;
    public final Paint f;
    public final float[] g;
    public final float[] h;
    public float i;
    public float j;
    public C0368Dn1 k;
    public RenderNode l;
    public int m;
    public boolean n;
    public final int o;
    public AbstractC0472En1 p;

    public C8411wn1(EnumC0576Fn1 enumC0576Fn1) {
        super(enumC0576Fn1);
        AbstractC2582Yv0.j();
        RuntimeShader a = AbstractC2582Yv0.a(AbstractC8661xn1.b);
        this.e = a;
        Paint paint = new Paint();
        paint.setShader(a);
        this.f = paint;
        this.g = new float[15];
        float[] fArr = new float[15];
        for (int i = 0; i < 15; i++) {
            fArr[i] = Float.NaN;
        }
        this.h = fArr;
        int i2 = enumC0576Fn1.R;
        int i3 = i2 >= 0 ? i2 : 0;
        this.o = i3;
        this.e.setIntUniform("uLook", i3);
        this.e.setFloatUniform("uTilt", 0.0f, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0187  */
    @Override // defpackage.AbstractC0472En1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        int g;
        int f;
        int f2;
        float f3;
        float f4;
        int C;
        int i;
        float f5;
        float[] fArr;
        float f6;
        float f7;
        boolean isHardwareAccelerated;
        char c;
        Object rk1;
        boolean isHardwareAccelerated2 = canvas.isHardwareAccelerated();
        EnumC0576Fn1 enumC0576Fn1 = this.a;
        if (!isHardwareAccelerated2) {
            AbstractC0472En1 abstractC0472En1 = this.p;
            if (abstractC0472En1 == null) {
                abstractC0472En1 = AbstractC5321kQ2.i(enumC0576Fn1.a(), false);
                this.p = abstractC0472En1;
            }
            abstractC0472En1.b(canvas, c0056An1, c0160Bn1);
            return;
        }
        float f8 = c0056An1.d;
        float f9 = f8 - this.j;
        if (f9 < 0.0f) {
            f9 += 1.0f;
        }
        this.j = f8;
        float f10 = ((f9 * enumC0576Fn1.O) / 1000.0f) + this.i;
        this.i = f10;
        if (f10 > 1800.0f) {
            this.i = f10 - 1800.0f;
        }
        this.e.setFloatUniform("uTime", this.i);
        C0368Dn1 c0368Dn1 = c0056An1.p ? C0368Dn1.d : C0368Dn1.e;
        char c2 = 2;
        if (!c0368Dn1.equals(this.k)) {
            this.k = c0368Dn1;
            this.e.setIntUniform("uSteps", BU2.l(c0368Dn1.a, 1, 64));
            this.e.setIntUniform("uInner", BU2.l(c0368Dn1.b, 1, 26));
            this.e.setIntUniform("uOct", BU2.l(2, 1, 4));
            this.e.setIntUniform("uChroma", 0);
        }
        int i2 = c0056An1.i;
        boolean z = i2 == 1;
        float f11 = c0056An1.f;
        int[][] iArr = AbstractC6563pO2.a;
        int i3 = this.o;
        if (z) {
            g = iArr[BU2.l(i3, 0, 2)][0];
            if (!c0056An1.m.a()) {
                g = c0056An1.m.O;
            }
        } else {
            g = c0056An1.g(iArr[BU2.l(i3, 0, 2)][0]);
        }
        int i4 = g;
        if (z) {
            f = iArr[BU2.l(i3, 0, 2)][1];
            if (!c0056An1.m.a()) {
                f = c0056An1.m.P;
            }
        } else {
            f = c0056An1.f(iArr[BU2.l(i3, 0, 2)][1]);
        }
        int i5 = f;
        int a = c0056An1.a(iArr[BU2.l(i3, 0, 2)][2]);
        if (z) {
            f2 = iArr[BU2.l(i3, 0, 2)][3];
            if (!c0056An1.m.a()) {
                f2 = c0056An1.m.P;
            }
        } else {
            f2 = c0056An1.f(iArr[BU2.l(i3, 0, 2)][3]);
        }
        if (c0056An1.g) {
            f4 = 0.72f;
        } else {
            if (!z) {
                f3 = 1.0f;
                f4 = 1.0f;
                float k = BU2.k(f11, 0.0f, f3);
                float[] fArr2 = this.g;
                fArr2[0] = k;
                C = AbstractC8195vw.C(i2);
                if (C != 0) {
                    if (C != 1) {
                        if (C == 2) {
                            i = 1;
                        } else if (C != 3) {
                            if (C == 4) {
                                i = 3;
                            } else if (C != 5) {
                                throw new RuntimeException();
                            }
                        }
                        fArr2[1] = i;
                        AbstractC6563pO2.d(i4, 2, fArr2);
                        AbstractC6563pO2.d(i5, 5, fArr2);
                        AbstractC6563pO2.d(a, 8, fArr2);
                        AbstractC6563pO2.d(f2, 11, fArr2);
                        fArr2[14] = BU2.k(f4, 0.0f, 1.0f);
                        f5 = fArr2[0];
                        fArr = this.h;
                        if (f5 != fArr[0]) {
                            this.e.setFloatUniform("uLevel", f5);
                        }
                        f6 = fArr2[1];
                        if (f6 != fArr[1]) {
                            this.e.setIntUniform("uPhase", (int) f6);
                        }
                        f(2, "uColA");
                        f(5, "uColB");
                        f(8, "uColC");
                        f(11, "uRim");
                        f7 = fArr2[14];
                        if (f7 != fArr[14]) {
                            this.e.setFloatUniform("uGlow", f7);
                        }
                        System.arraycopy(fArr2, 0, fArr, 0, 15);
                        this.e.setFloatUniform("uTilt", c0056An1.q, c0056An1.r);
                        float f12 = c0056An1.c;
                        isHardwareAccelerated = canvas.isHardwareAccelerated();
                        boolean z2 = this.n;
                        float f13 = c0368Dn1.c;
                        if (isHardwareAccelerated) {
                            c = 3;
                            c2 = 3;
                        } else if (f13 >= 1.0f || z2) {
                            c = 3;
                        } else {
                            c = 3;
                            c2 = 1;
                        }
                        if (c2 != c) {
                            if (c2 == 1) {
                                try {
                                    e(canvas, c0056An1, f13);
                                    rk1 = C0589Fq2.a;
                                } catch (Throwable th) {
                                    rk1 = new RK1(th);
                                }
                                if (!(!(rk1 instanceof RK1))) {
                                    this.n = true;
                                }
                            }
                            this.e.setFloatUniform("uCenter", c0056An1.a, c0056An1.b);
                            this.e.setFloatUniform("uRadius", f12);
                            float f14 = c0056An1.a;
                            float f15 = c0056An1.b;
                            canvas.drawRect(f14 - f12, f15 - f12, f14 + f12, f15 + f12, this.f);
                        }
                        AbstractC3066bQ2.e(canvas, c0056An1, c0160Bn1, c0056An1.c * 0.84f);
                    }
                    i = 2;
                    fArr2[1] = i;
                    AbstractC6563pO2.d(i4, 2, fArr2);
                    AbstractC6563pO2.d(i5, 5, fArr2);
                    AbstractC6563pO2.d(a, 8, fArr2);
                    AbstractC6563pO2.d(f2, 11, fArr2);
                    fArr2[14] = BU2.k(f4, 0.0f, 1.0f);
                    f5 = fArr2[0];
                    fArr = this.h;
                    if (f5 != fArr[0]) {
                    }
                    f6 = fArr2[1];
                    if (f6 != fArr[1]) {
                    }
                    f(2, "uColA");
                    f(5, "uColB");
                    f(8, "uColC");
                    f(11, "uRim");
                    f7 = fArr2[14];
                    if (f7 != fArr[14]) {
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, 15);
                    this.e.setFloatUniform("uTilt", c0056An1.q, c0056An1.r);
                    float f122 = c0056An1.c;
                    isHardwareAccelerated = canvas.isHardwareAccelerated();
                    boolean z22 = this.n;
                    float f132 = c0368Dn1.c;
                    if (isHardwareAccelerated) {
                    }
                    if (c2 != c) {
                    }
                    AbstractC3066bQ2.e(canvas, c0056An1, c0160Bn1, c0056An1.c * 0.84f);
                }
                i = 0;
                fArr2[1] = i;
                AbstractC6563pO2.d(i4, 2, fArr2);
                AbstractC6563pO2.d(i5, 5, fArr2);
                AbstractC6563pO2.d(a, 8, fArr2);
                AbstractC6563pO2.d(f2, 11, fArr2);
                fArr2[14] = BU2.k(f4, 0.0f, 1.0f);
                f5 = fArr2[0];
                fArr = this.h;
                if (f5 != fArr[0]) {
                }
                f6 = fArr2[1];
                if (f6 != fArr[1]) {
                }
                f(2, "uColA");
                f(5, "uColB");
                f(8, "uColC");
                f(11, "uRim");
                f7 = fArr2[14];
                if (f7 != fArr[14]) {
                }
                System.arraycopy(fArr2, 0, fArr, 0, 15);
                this.e.setFloatUniform("uTilt", c0056An1.q, c0056An1.r);
                float f1222 = c0056An1.c;
                isHardwareAccelerated = canvas.isHardwareAccelerated();
                boolean z222 = this.n;
                float f1322 = c0368Dn1.c;
                if (isHardwareAccelerated) {
                }
                if (c2 != c) {
                }
                AbstractC3066bQ2.e(canvas, c0056An1, c0160Bn1, c0056An1.c * 0.84f);
            }
            f4 = 0.85f;
        }
        f3 = 1.0f;
        float k2 = BU2.k(f11, 0.0f, f3);
        float[] fArr22 = this.g;
        fArr22[0] = k2;
        C = AbstractC8195vw.C(i2);
        if (C != 0) {
        }
        i = 0;
        fArr22[1] = i;
        AbstractC6563pO2.d(i4, 2, fArr22);
        AbstractC6563pO2.d(i5, 5, fArr22);
        AbstractC6563pO2.d(a, 8, fArr22);
        AbstractC6563pO2.d(f2, 11, fArr22);
        fArr22[14] = BU2.k(f4, 0.0f, 1.0f);
        f5 = fArr22[0];
        fArr = this.h;
        if (f5 != fArr[0]) {
        }
        f6 = fArr22[1];
        if (f6 != fArr[1]) {
        }
        f(2, "uColA");
        f(5, "uColB");
        f(8, "uColC");
        f(11, "uRim");
        f7 = fArr22[14];
        if (f7 != fArr[14]) {
        }
        System.arraycopy(fArr22, 0, fArr, 0, 15);
        this.e.setFloatUniform("uTilt", c0056An1.q, c0056An1.r);
        float f12222 = c0056An1.c;
        isHardwareAccelerated = canvas.isHardwareAccelerated();
        boolean z2222 = this.n;
        float f13222 = c0368Dn1.c;
        if (isHardwareAccelerated) {
        }
        if (c2 != c) {
        }
        AbstractC3066bQ2.e(canvas, c0056An1, c0160Bn1, c0056An1.c * 0.84f);
    }

    @Override // defpackage.AbstractC0472En1
    public final void d(float f) {
        this.m = 0;
    }

    public final void e(Canvas canvas, C0056An1 c0056An1, float f) {
        RecordingCanvas beginRecording;
        float f2 = c0056An1.c;
        float f3 = 2.0f * f2;
        int ceil = (int) Math.ceil(f3 * f);
        if (ceil < 1) {
            ceil = 1;
        }
        RenderNode renderNode = this.l;
        if (renderNode == null) {
            renderNode = AbstractC1702Qj0.g();
            renderNode.setUseCompositingLayer(true, null);
            this.l = renderNode;
        }
        if (ceil != this.m) {
            renderNode.setPosition(0, 0, ceil, ceil);
            this.m = ceil;
        }
        beginRecording = renderNode.beginRecording(ceil, ceil);
        try {
            beginRecording.scale(f, f);
            this.e.setFloatUniform("uCenter", f2, f2);
            this.e.setFloatUniform("uRadius", f2);
            beginRecording.drawRect(0.0f, 0.0f, f3, f3, this.f);
            renderNode.endRecording();
            canvas.save();
            canvas.translate(c0056An1.a - f2, c0056An1.b - f2);
            float f4 = 1.0f / f;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(renderNode);
            canvas.restore();
        } catch (Throwable th) {
            renderNode.endRecording();
            throw th;
        }
    }

    public final void f(int i, String str) {
        float[] fArr = this.g;
        float f = fArr[i];
        float[] fArr2 = this.h;
        if (f == fArr2[i]) {
            int i2 = i + 1;
            if (fArr[i2] == fArr2[i2]) {
                int i3 = i + 2;
                if (fArr[i3] == fArr2[i3]) {
                    return;
                }
            }
        }
        this.e.setFloatUniform(str, f, fArr[i + 1], fArr[i + 2]);
    }
}

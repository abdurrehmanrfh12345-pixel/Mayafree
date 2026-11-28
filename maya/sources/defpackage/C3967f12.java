package defpackage;

/* renamed from: f12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3967f12 implements S00 {
    public final int N;
    public InterfaceC0439Ef0 O;
    public final ZG P;
    public final C2559Yp1 Q;
    public InterfaceC0543Ff0 R;
    public final float[] S;
    public final C2663Zp1 T;
    public boolean U;
    public final C2559Yp1 V;
    public final C2559Yp1 W;
    public final C3419cq1 X;
    public final C5776mF1 Y;
    public final C2559Yp1 Z;
    public final C2559Yp1 a0;
    public final C8249w9 b0;
    public final C3371ce1 c0;

    public C3967f12(float f, int i, InterfaceC0439Ef0 interfaceC0439Ef0, ZG zg) {
        float[] fArr;
        this.N = i;
        this.O = interfaceC0439Ef0;
        this.P = zg;
        this.Q = JT2.k(f);
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.S = fArr;
        this.T = AbstractC5717m03.i(0);
        this.V = JT2.k(0.0f);
        this.W = JT2.k(0.0f);
        this.X = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
        this.Y = new C5776mF1(this, 12);
        ZG zg2 = this.P;
        float f2 = zg2.a;
        float f3 = zg2.b - f2;
        this.Z = JT2.k(G03.k(0.0f, 0.0f, BU2.k(f3 == 0.0f ? 0.0f : (f - f2) / f3, 0.0f, 1.0f)));
        this.a0 = JT2.k(0.0f);
        this.b0 = new C8249w9(this, 1);
        this.c0 = new C3371ce1();
    }

    @Override // defpackage.S00
    public final Object a(O00 o00, CS cs) {
        Object c = AbstractC5815mP0.c(new C3716e12(this, o00, null), cs);
        return c == EnumC7579tT.N ? c : C0589Fq2.a;
    }

    public final void b(float f) {
        float h = this.T.h();
        C2559Yp1 c2559Yp1 = this.W;
        float f2 = 2;
        float max = Math.max(h - (c2559Yp1.h() / f2), 0.0f);
        float min = Math.min(c2559Yp1.h() / f2, max);
        C2559Yp1 c2559Yp12 = this.Z;
        float h2 = c2559Yp12.h() + f;
        C2559Yp1 c2559Yp13 = this.a0;
        c2559Yp12.i(c2559Yp13.h() + h2);
        c2559Yp13.i(0.0f);
        float e = AbstractC3466d12.e(c2559Yp12.h(), min, max, this.S);
        ZG zg = this.P;
        float f3 = max - min;
        float k = G03.k(zg.a, zg.b, BU2.k(f3 == 0.0f ? 0.0f : (e - min) / f3, 0.0f, 1.0f));
        if (k == this.Q.h()) {
            return;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.R;
        if (interfaceC0543Ff0 != null) {
            interfaceC0543Ff0.l(Float.valueOf(k));
        } else {
            d(k);
        }
    }

    public final float c() {
        ZG zg = this.P;
        float f = zg.a;
        float h = this.Q.h();
        float f2 = zg.a;
        float f3 = zg.b;
        float k = BU2.k(h, f2, f3);
        float f4 = f3 - f;
        return BU2.k(f4 == 0.0f ? 0.0f : (k - f) / f4, 0.0f, 1.0f);
    }

    public final void d(float f) {
        ZG zg = this.P;
        float f2 = zg.a;
        float f3 = zg.b;
        this.Q.i(AbstractC3466d12.e(BU2.k(f, f2, f3), zg.a, f3, this.S));
    }
}

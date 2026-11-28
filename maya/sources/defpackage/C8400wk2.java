package defpackage;

/* renamed from: wk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8400wk2 {
    public static final C4275gF2 f = EZ2.a(C8807yN1.o0, C3893ej2.X);
    public final C2559Yp1 a;
    public final C2559Yp1 b = JT2.k(0.0f);
    public WF1 c = WF1.e;
    public long d = C4904il2.b;
    public final C3419cq1 e;

    public C8400wk2(EnumC2135Un1 enumC2135Un1, float f2) {
        this.a = JT2.k(f2);
        this.e = AbstractC6217o03.g(enumC2135Un1, C7562tO2.d0);
    }

    public final float a() {
        return this.a.h();
    }

    public final void b(EnumC2135Un1 enumC2135Un1, WF1 wf1, int i, int i2) {
        float f2 = i2 - i;
        this.b.i(f2);
        WF1 wf12 = this.c;
        float f3 = wf12.a;
        float f4 = wf1.a;
        C2559Yp1 c2559Yp1 = this.a;
        float f5 = wf1.b;
        if (f4 != f3 || f5 != wf12.b) {
            boolean z = enumC2135Un1 == EnumC2135Un1.N;
            if (z) {
                f4 = f5;
            }
            float f6 = z ? wf1.d : wf1.c;
            float h = c2559Yp1.h();
            float f7 = i;
            float f8 = h + f7;
            c2559Yp1.i(c2559Yp1.h() + ((f6 <= f8 && (f4 >= h || f6 - f4 <= f7)) ? (f4 >= h || f6 - f4 > f7) ? 0.0f : f4 - h : f6 - f8));
            this.c = wf1;
        }
        c2559Yp1.i(BU2.k(c2559Yp1.h(), 0.0f, f2));
    }
}

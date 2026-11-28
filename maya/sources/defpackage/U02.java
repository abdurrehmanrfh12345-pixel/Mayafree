package defpackage;

/* loaded from: classes.dex */
public final class U02 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C3967f12 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ float T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC0959Jf0 V;
    public final /* synthetic */ InterfaceC1063Kf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U02(C3967f12 c3967f12, long j, long j2, long j3, long j4, float f, float f2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0) {
        super(1);
        this.O = c3967f12;
        this.P = j;
        this.Q = j2;
        this.R = j3;
        this.S = j4;
        this.T = f;
        this.U = f2;
        this.V = interfaceC0959Jf0;
        this.W = interfaceC1063Kf0;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0197  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        float f;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        float f2;
        boolean z;
        float e;
        long j;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        W02 w02 = W02.a;
        C3967f12 c3967f12 = this.O;
        float[] fArr = c3967f12.S;
        float c = c3967f12.c();
        float B0 = interfaceC2712a10.B0(c3967f12.V.h());
        float y0 = interfaceC2712a10.y0(0);
        float B02 = interfaceC2712a10.B0(c3967f12.W.h());
        long a = HO2.a(0.0f, C7891ui1.f(interfaceC2712a10.Y()));
        long a2 = HO2.a(C5716m02.d(interfaceC2712a10.d()), C7891ui1.f(interfaceC2712a10.Y()));
        float B = interfaceC2712a10.B(B0);
        long a3 = HO2.a(((C7891ui1.e(a2) - C7891ui1.e(a)) * c) + C7891ui1.e(a), C7891ui1.f(interfaceC2712a10.Y()));
        long a4 = HO2.a(((C7891ui1.e(a2) - C7891ui1.e(a)) * 0.0f) + C7891ui1.e(a), C7891ui1.f(interfaceC2712a10.Y()));
        float f3 = 2;
        float f4 = B / f3;
        float B2 = interfaceC2712a10.B(this.U);
        float f5 = this.T;
        if (Float.compare(f5, 0) > 0) {
            interfaceC2712a10.B(y0);
            interfaceC2712a10.B(f5);
            f = interfaceC2712a10.B(f5) + (interfaceC2712a10.B(B02) / f3);
        } else {
            f = 0.0f;
        }
        float e2 = C7891ui1.e(a3);
        float e3 = (C7891ui1.e(a2) - f) - f4;
        InterfaceC0959Jf0 interfaceC0959Jf02 = this.V;
        if (e2 < e3) {
            float e4 = C7891ui1.e(a3) + f;
            float e5 = C7891ui1.e(a2);
            interfaceC0959Jf0 = interfaceC0959Jf02;
            f2 = B;
            W02.d(interfaceC2712a10, HO2.a(e4, 0.0f), KZ2.a(e5 - e4, B), this.P, B2, f4);
            if (interfaceC0959Jf0 != null) {
                interfaceC0959Jf0.j(interfaceC2712a10, new C7891ui1(HO2.a(e5 - f4, C7891ui1.f(interfaceC2712a10.Y()))));
            }
        } else {
            interfaceC0959Jf0 = interfaceC0959Jf02;
            f2 = B;
        }
        float e6 = (C7891ui1.e(a3) - f) - 0.0f;
        if (e6 > f4) {
            W02.d(interfaceC2712a10, HO2.a(0.0f, 0.0f), KZ2.a(e6, f2), this.Q, f4, B2);
        }
        long a5 = HO2.a(C7891ui1.e(a) + f4, C7891ui1.f(a));
        long a6 = HO2.a(C7891ui1.e(a2) - f4, C7891ui1.f(a2));
        C7891ui1.e(a4);
        C7891ui1.e(a4);
        float e7 = C7891ui1.e(a3) - f;
        float e8 = C7891ui1.e(a3) + f;
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            float f6 = fArr[i];
            int i3 = i2 + 1;
            if (interfaceC0959Jf0 == null || i2 != fArr.length - 1) {
                if (f6 <= c && f6 >= 0.0f) {
                    z = false;
                    long a7 = HO2.a(C7891ui1.e(HO2.h(f6, a5, a6)), C7891ui1.f(interfaceC2712a10.Y()));
                    e = C7891ui1.e(a7);
                    if (e >= e7 || e > e8) {
                        j = a5;
                        this.W.i(interfaceC2712a10, new C7891ui1(a7), new ZK(!z ? this.R : this.S));
                        i++;
                        i2 = i3;
                        a5 = j;
                    }
                }
                z = true;
                long a72 = HO2.a(C7891ui1.e(HO2.h(f6, a5, a6)), C7891ui1.f(interfaceC2712a10.Y()));
                e = C7891ui1.e(a72);
                if (e >= e7) {
                }
                j = a5;
                this.W.i(interfaceC2712a10, new C7891ui1(a72), new ZK(!z ? this.R : this.S));
                i++;
                i2 = i3;
                a5 = j;
            }
            j = a5;
            i++;
            i2 = i3;
            a5 = j;
        }
        return C0589Fq2.a;
    }
}

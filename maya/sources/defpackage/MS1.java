package defpackage;

/* loaded from: classes.dex */
public final class MS1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ C5582lT1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ J92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MS1(boolean z, C5582lT1 c5582lT1, long j, float f, J92 j92, C2945ax0 c2945ax0) {
        super(1);
        this.O = z;
        this.P = c5582lT1;
        this.Q = j;
        this.R = f;
        this.S = j92;
        this.T = c2945ax0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        float f;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float d = C5716m02.d(interfaceC2712a10.d()) * 0.62f;
        float b = C5716m02.b(interfaceC2712a10.d()) * 0.56f;
        WF1 a = XU2.a(HO2.a((C5716m02.d(interfaceC2712a10.d()) - d) / 2.0f, (C5716m02.b(interfaceC2712a10.d()) * 0.44f) - (b / 2.0f)), KZ2.a(d, b));
        C0526Fb a2 = TS2.a();
        a2.l(1);
        InterfaceC5424kq1.b(a2, XU2.a(0L, interfaceC2712a10.d()));
        InterfaceC5424kq1.a(a2, a);
        InterfaceC2712a10.O(interfaceC2712a10, a2, ZK.b(0.3f, ZK.b), null, 60);
        boolean z = this.O;
        if (z) {
            j = XS1.a;
            f = 0.9f;
        } else {
            j = ZK.d;
            f = 0.55f;
        }
        interfaceC2712a10.A0(ZK.b(f, j), a.f(), a.e(), 1.0f, (r20 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(interfaceC2712a10.B(3), 0.0f, 0, 0, null, 30), null, 3);
        if (z) {
            J92 j92 = this.S;
            if (((Number) j92.getValue()).floatValue() > 0.0f) {
                float f2 = 9;
                float f3 = 18;
                WF1 a3 = XU2.a(C7891ui1.h(a.f(), HO2.a(interfaceC2712a10.B(f2), interfaceC2712a10.B(f2))), KZ2.a(interfaceC2712a10.B(f3) + a.g(), interfaceC2712a10.B(f3) + a.d()));
                interfaceC2712a10.h0(XS1.a, -90.0f, 360.0f * ((Number) j92.getValue()).floatValue(), a3.f(), a3.e(), 1.0f, new C2500Ya2(interfaceC2712a10.B(5), 0.0f, 1, 0, null, 26), null, 3);
            }
        }
        C5582lT1 c5582lT1 = this.P;
        C4079fT1 c4079fT1 = c5582lT1.c;
        if (c4079fT1 != null) {
            EnumC4330gT1 enumC4330gT1 = EnumC4330gT1.T;
            EnumC4330gT1 enumC4330gT12 = c5582lT1.b;
            if (enumC4330gT12 == enumC4330gT1 || enumC4330gT12 == EnumC4330gT1.R || enumC4330gT12 == EnumC4330gT1.S) {
                float f4 = 1.0f;
                long a4 = HO2.a(C5716m02.d(interfaceC2712a10.d()) * (1.0f - c4079fT1.a), C5716m02.b(interfaceC2712a10.d()) * c4079fT1.b);
                long h = C7891ui1.h(a.c(), a4);
                float e = BU2.e((float) Math.sqrt((C7891ui1.f(h) * C7891ui1.f(h)) + (C7891ui1.e(h) * C7891ui1.e(h))), 1.0f);
                long a5 = HO2.a(C7891ui1.e(h) / e, C7891ui1.f(h) / e);
                float B = interfaceC2712a10.B(14);
                int i = 0;
                int i2 = 3;
                while (i < i2) {
                    float floatValue = ((i / 3.0f) + ((Number) this.T.getValue()).floatValue()) % f4;
                    long i3 = C7891ui1.i(a4, C7891ui1.j((interfaceC2712a10.B(36) * floatValue) + interfaceC2712a10.B(24), a5));
                    float f5 = (f4 - floatValue) * 0.95f;
                    long j2 = C7891ui1.j(-B, a5);
                    long j3 = a5;
                    long j4 = C7891ui1.j(B, HO2.a(-C7891ui1.f(a5), C7891ui1.e(a5)));
                    long j5 = this.Q;
                    float f6 = 4;
                    interfaceC2712a10.w(ZK.b(f5, j5), i3, C7891ui1.i(C7891ui1.i(i3, j2), j4), interfaceC2712a10.B(f6), (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                    interfaceC2712a10.w(ZK.b(f5, j5), i3, C7891ui1.h(C7891ui1.i(i3, j2), j4), interfaceC2712a10.B(f6), (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                    i++;
                    a5 = j3;
                    B = B;
                    i2 = 3;
                    a4 = a4;
                    f4 = 1.0f;
                }
            }
        }
        float f7 = this.R;
        if (f7 > 0.0f) {
            InterfaceC2712a10.b0(interfaceC2712a10, ZK.b(f7, ZK.d), 0L, 0L, 0.0f, null, 126);
        }
        return C0589Fq2.a;
    }
}

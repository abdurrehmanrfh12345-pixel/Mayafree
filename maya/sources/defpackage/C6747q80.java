package defpackage;

/* renamed from: q80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6747q80 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ SL0 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ J92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6747q80(SL0 sl0, long j, long j2, C2945ax0 c2945ax0, J92 j92, C2945ax0 c2945ax02) {
        super(1);
        this.O = sl0;
        this.P = j;
        this.Q = j2;
        this.R = c2945ax0;
        this.S = j92;
        this.T = c2945ax02;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        long j2;
        InterfaceC2712a10 interfaceC2712a10;
        float f;
        InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
        float d = C5716m02.d(interfaceC2712a102.d()) * 0.66f;
        float b = C5716m02.b(interfaceC2712a102.d()) * 0.62f;
        WF1 a = XU2.a(HO2.a((C5716m02.d(interfaceC2712a102.d()) - d) / 2.0f, ((C5716m02.b(interfaceC2712a102.d()) - b) / 2.0f) - (C5716m02.b(interfaceC2712a102.d()) * 0.03f)), KZ2.a(d, b));
        C0526Fb a2 = TS2.a();
        a2.l(1);
        InterfaceC5424kq1.b(a2, XU2.a(0L, interfaceC2712a102.d()));
        InterfaceC5424kq1.a(a2, a);
        InterfaceC2712a10.O(interfaceC2712a102, a2, ZK.b(0.45f, ZK.b), null, 60);
        SL0 sl0 = this.O;
        int ordinal = sl0.a.ordinal();
        long j3 = this.Q;
        if (ordinal != 3) {
            long j4 = this.P;
            j = ordinal != 4 ? ordinal != 5 ? sl0.b == 5 ? ZK.b(0.8f, j4) : j3 : ZK.b(0.5f, ZK.d) : j4;
        } else {
            j = AbstractC6996r80.a;
        }
        interfaceC2712a102.A0(j, a.f(), a.e(), 1.0f, (r20 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(interfaceC2712a102.B(3), 0.0f, 0, 0, null, 30), null, 3);
        EnumC1931So1 enumC1931So1 = sl0.a;
        if (enumC1931So1.a()) {
            j2 = j3;
        } else {
            float floatValue = (((Number) this.R.getValue()).floatValue() * a.d()) + a.b;
            float f2 = 8;
            j2 = j3;
            interfaceC2712a102.w(ZK.b(0.35f, j3), HO2.a(interfaceC2712a102.B(f2) + a.a, floatValue), HO2.a(a.c - interfaceC2712a102.B(f2), floatValue), interfaceC2712a102.B(2), (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        }
        float f3 = 10;
        float f4 = 20;
        WF1 a3 = XU2.a(C7891ui1.h(a.f(), HO2.a(interfaceC2712a102.B(f3), interfaceC2712a102.B(f3))), KZ2.a(interfaceC2712a102.B(f4) + a.g(), interfaceC2712a102.B(f4) + a.d()));
        float f5 = 5;
        interfaceC2712a102.h0(ZK.b(0.15f, ZK.d), -90.0f, 360.0f, a3.f(), a3.e(), 1.0f, new C2500Ya2(interfaceC2712a102.B(f5), 0.0f, 1, 0, null, 26), null, 3);
        J92 j92 = this.S;
        if (((Number) j92.getValue()).floatValue() > 0.0f) {
            long j5 = enumC1931So1 == EnumC1931So1.Q ? AbstractC6996r80.a : j2;
            float floatValue2 = ((Number) j92.getValue()).floatValue() * 360.0f;
            long f6 = a3.f();
            long e = a3.e();
            C2500Ya2 c2500Ya2 = new C2500Ya2(interfaceC2712a102.B(f5), 0.0f, 1, 0, null, 26);
            interfaceC2712a10 = interfaceC2712a102;
            f = 0.0f;
            interfaceC2712a102.h0(j5, -90.0f, floatValue2, f6, e, 1.0f, c2500Ya2, null, 3);
        } else {
            interfaceC2712a10 = interfaceC2712a102;
            f = 0.0f;
        }
        if (enumC1931So1 == EnumC1931So1.P) {
            C2945ax0 c2945ax0 = (C2945ax0) this.T;
            AbstractC6996r80.e(interfaceC2712a10, a, ((Number) c2945ax0.Q.getValue()).floatValue(), this.Q, HO2.a(-1.0f, f));
            AbstractC6996r80.e(interfaceC2712a10, a, ((Number) c2945ax0.Q.getValue()).floatValue(), this.Q, HO2.a(1.0f, f));
        }
        return C0589Fq2.a;
    }
}

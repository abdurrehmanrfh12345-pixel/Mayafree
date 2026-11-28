package defpackage;

import java.util.Iterator;

/* renamed from: l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5484l5 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ J92 Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ J92 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5484l5(float f, boolean z, C2945ax0 c2945ax0, C2945ax0 c2945ax02, C2945ax0 c2945ax03) {
        super(1);
        this.O = f;
        this.P = z;
        this.Q = c2945ax0;
        this.R = c2945ax02;
        this.S = c2945ax03;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        C4526hF2 c4526hF2;
        C0433Ed2 c0433Ed2;
        long a;
        float f;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float B = interfaceC2712a10.B(this.O);
        float floatValue = 1.0f - (((Number) ((C2945ax0) this.Q).Q.getValue()).floatValue() * 0.25f);
        float f2 = B * 0.08f;
        interfaceC2712a10.A0(AbstractC5216k03.b(1493436440), HO2.a((0.5f - (0.21f * floatValue)) * B, 0.9f * B), KZ2.a(0.42f * B * floatValue, f2), 1.0f, (r20 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        if (this.P) {
            float floatValue2 = ((Number) this.R.getValue()).floatValue();
            long Y = interfaceC2712a10.Y();
            C4526hF2 F = interfaceC2712a10.F();
            long C = F.C();
            F.t().o();
            try {
                ((CP) F.O).A(floatValue2, Y);
                c0433Ed2 = new C0433Ed2(9205357640488583168L, TK.m(new ZK(AbstractC5216k03.d(4282098687L)), new ZK(AbstractC5216k03.d(4294930392L)), new ZK(AbstractC5216k03.d(4287613951L)), new ZK(AbstractC5216k03.d(4282098687L))), null);
                float f3 = 0.04f * B;
                a = HO2.a(f3, f3);
                f = 0.92f * B;
                j = C;
            } catch (Throwable th) {
                th = th;
                j = C;
                c4526hF2 = F;
            }
            try {
                interfaceC2712a10.r(c0433Ed2, a, KZ2.a(f, f), 1.0f, new C2500Ya2(B * 0.045f, 0.0f, 0, 0, null, 30), null, 3);
                F.t().k();
                F.U(j);
                Iterator it = TK.m(new C7891ui1(HO2.a(0.82f, 0.16f)), new C7891ui1(HO2.a(0.14f, 0.7f))).iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    long j2 = ((C7891ui1) it.next()).a;
                    float floatValue3 = ((i * 0.5f) + ((Number) this.S.getValue()).floatValue()) % 1.0f;
                    if (floatValue3 >= 0.5f) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float f4 = floatValue3 * 2.0f;
                    float f5 = f4 + 0.5f;
                    interfaceC2712a10.D(ZK.b(f4, ZK.d), 0.035f * B * f5, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(C7891ui1.e(j2) * B, C7891ui1.f(j2) * B), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    interfaceC2712a10.D(ZK.b(f4 * 0.4f, AbstractC5216k03.d(4287613951L)), f2 * f5, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(C7891ui1.e(j2) * B, C7891ui1.f(j2) * B), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    i = i2;
                }
            } catch (Throwable th2) {
                th = th2;
                c4526hF2 = F;
                AbstractC5894mj.r(c4526hF2, j);
                throw th;
            }
        }
        return C0589Fq2.a;
    }
}

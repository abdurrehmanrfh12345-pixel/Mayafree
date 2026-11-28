package defpackage;

/* renamed from: Rk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1810Rk0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ float P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1810Rk0(float f, Object obj, int i) {
        super(1);
        this.O = i;
        this.P = f;
        this.Q = obj;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float f = this.P;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Q;
                C4526hF2 F = interfaceC2712a10.F();
                long C = F.C();
                F.t().o();
                try {
                    ((CP) F.O).C(f, f, 0L);
                    interfaceC0543Ff0.l(interfaceC2712a10);
                    AbstractC5894mj.r(F, C);
                    return C0589Fq2.a;
                } catch (Throwable th) {
                    AbstractC5894mj.r(F, C);
                    throw th;
                }
            case 1:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                int d = (int) C5716m02.d(interfaceC2712a102.d());
                int b = (int) C5716m02.b(interfaceC2712a102.d());
                for (int i = 0; i < 9; i++) {
                    C0692Gq1 c0692Gq1 = (C0692Gq1) this.Q;
                    float b2 = (((((i % 3) * 2) + 1) / 6.0f) * c0692Gq1.b()) + c0692Gq1.a;
                    float a = ((((((i / 3) * 2) + 1) / 6.0f) * c0692Gq1.a()) + c0692Gq1.b) * b;
                    C1589Ph.a.a();
                    interfaceC2712a102.D(ZK.b(0.8f, C1589Ph.c().k), this.P, (r19 & 4) != 0 ? interfaceC2712a102.Y() : HO2.a(b2 * d, a), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                }
                return C0589Fq2.a;
            case 2:
                long j = ((C5716m02) obj).a;
                float d2 = C5716m02.d(j);
                float f2 = this.P;
                float f3 = d2 * f2;
                float b3 = C5716m02.b(j) * f2;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
                if (C5716m02.d(((C5716m02) interfaceC1367Nd1.getValue()).a) != f3 || C5716m02.b(((C5716m02) interfaceC1367Nd1.getValue()).a) != b3) {
                    interfaceC1367Nd1.setValue(new C5716m02(KZ2.a(f3, b3)));
                }
                return C0589Fq2.a;
            default:
                long longValue = ((Number) obj).longValue();
                C1620Po2 c1620Po2 = (C1620Po2) this.Q;
                if (!c1620Po2.g()) {
                    C2918aq1 c2918aq1 = c1620Po2.g;
                    if (c2918aq1.h() == Long.MIN_VALUE) {
                        c2918aq1.i(longValue);
                        c1620Po2.a.a.setValue(Boolean.TRUE);
                    }
                    long h = longValue - c2918aq1.h();
                    float f4 = this.P;
                    if (f4 != 0.0f) {
                        h = AbstractC4078fT0.f(h / f4);
                    }
                    if (c1620Po2.b == null) {
                        c1620Po2.f.i(h);
                    }
                    c1620Po2.h(h, f4 == 0.0f);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1810Rk0(Object obj, float f, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.P = f;
    }
}

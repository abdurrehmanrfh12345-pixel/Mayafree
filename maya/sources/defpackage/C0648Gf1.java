package defpackage;

/* renamed from: Gf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0648Gf1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ float O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0648Gf1(float f) {
        super(1);
        this.O = f;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        long a = AbstractC7583tU.a(C5716m02.b(interfaceC2712a10.d()) / 2.0f, C5716m02.b(interfaceC2712a10.d()) / 2.0f);
        InterfaceC2712a10.a0(interfaceC2712a10, AbstractC5216k03.b(1712330291), 0L, 0L, a, null, 246);
        InterfaceC2712a10.a0(interfaceC2712a10, AbstractC5216k03.b(861699327), 0L, 0L, a, new C2500Ya2(interfaceC2712a10.B(1), 0.0f, 0, 0, null, 30), 230);
        float d = C5716m02.d(interfaceC2712a10.d()) * 0.38f;
        float d2 = ((C5716m02.d(interfaceC2712a10.d()) + d) * this.O) + (-d);
        OI0 oi0 = new OI0(TK.m(new ZK(ZK.g), new ZK(AbstractC5216k03.d(4284134655L)), new ZK(AbstractC5216k03.d(4294930392L))), null, HO2.a(d2, 0.0f), HO2.a(d2 + d, 0.0f), 0);
        for (C1727Qp1 c1727Qp1 : TK.m(new C1727Qp1(Float.valueOf(6.0f), Float.valueOf(0.18f)), new C1727Qp1(Float.valueOf(3.0f), Float.valueOf(0.35f)), new C1727Qp1(Float.valueOf(0.0f), Float.valueOf(1.0f)))) {
            float floatValue = ((Number) c1727Qp1.N).floatValue();
            float floatValue2 = ((Number) c1727Qp1.O).floatValue();
            float f = 2 * floatValue;
            InterfaceC2712a10.o0(interfaceC2712a10, oi0, HO2.a(d2 - floatValue, -floatValue), KZ2.a(d + f, C5716m02.b(interfaceC2712a10.d()) + f), AbstractC7583tU.a((C5716m02.b(interfaceC2712a10.d()) / 2.0f) + floatValue, (C5716m02.b(interfaceC2712a10.d()) / 2.0f) + floatValue), floatValue2, null, 224);
        }
        return C0589Fq2.a;
    }
}

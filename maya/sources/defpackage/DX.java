package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class DX extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ J92 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DX(J92 j92, int i) {
        super(1);
        this.O = i;
        this.P = j92;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        J92 j92 = this.P;
        switch (this.O) {
            case 0:
                ((InterfaceC0543Ff0) j92.getValue()).l(((G2) obj).N == -1 ? BX.N : BX.O);
                return c0589Fq2;
            case 1:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                long a = HO2.a(C5716m02.d(interfaceC2712a10.d()) / 2.0f, C5716m02.b(interfaceC2712a10.d()) / 2.0f);
                float B = interfaceC2712a10.B(AbstractC0443Eg0.c0);
                float c = C5716m02.c(interfaceC2712a10.d()) / 2.0f;
                interfaceC2712a10.D(C0651Gg0.d, c, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                long j2 = C0651Gg0.g;
                float f = B / 2.0f;
                interfaceC2712a10.D(j2, c - f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(B, 0.0f, 0, 0, null, 30), null, 3);
                interfaceC2712a10.D(j2, (c - interfaceC2712a10.B(AbstractC0443Eg0.d0)) - f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(B, 0.0f, 0, 0, null, 30), null, 3);
                interfaceC2712a10.D(j2, (c - interfaceC2712a10.B(AbstractC0443Eg0.e0)) - f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(B, 0.0f, 0, 0, null, 30), null, 3);
                float B2 = interfaceC2712a10.B(AbstractC0443Eg0.f0);
                long j3 = C0651Gg0.e;
                float f2 = B2 / 2.0f;
                InterfaceC2712a10.b0(interfaceC2712a10, j3, HO2.a(C7891ui1.e(a) - f2, 0.0f), KZ2.a(B2, C5716m02.b(interfaceC2712a10.d())), 0.0f, null, 120);
                InterfaceC2712a10.b0(interfaceC2712a10, j3, HO2.a(0.0f, C7891ui1.f(a) - f2), KZ2.a(C5716m02.d(interfaceC2712a10.d()), B2), 0.0f, null, 120);
                long floatValue = ((Number) j92.getValue()).floatValue();
                float floorMod = ((((float) Math.floorMod(floatValue, 2400)) / 2400) * 360.0f) - 90.0f;
                C4526hF2 F = interfaceC2712a10.F();
                long C = F.C();
                F.t().o();
                try {
                    ((CP) F.O).A(floorMod, a);
                    Float valueOf = Float.valueOf(0.0f);
                    long j4 = ZK.g;
                    C1727Qp1[] c1727Qp1Arr = {new C1727Qp1(valueOf, new ZK(j4)), new C1727Qp1(Float.valueOf(0.8055556f), new ZK(j4)), new C1727Qp1(Float.valueOf(1.0f), new ZK(ZK.b(0.45f, C0651Gg0.q)))};
                    ArrayList arrayList = new ArrayList(3);
                    for (int i = 0; i < 3; i++) {
                        arrayList.add(new ZK(((ZK) c1727Qp1Arr[i].O).a));
                    }
                    ArrayList arrayList2 = new ArrayList(3);
                    for (int i2 = 0; i2 < 3; i2++) {
                        arrayList2.add(Float.valueOf(((Number) c1727Qp1Arr[i2].N).floatValue()));
                    }
                    j = C;
                    try {
                        InterfaceC2712a10.U(interfaceC2712a10, new C0433Ed2(a, arrayList, arrayList2), c, a, 120);
                        AbstractC5894mj.r(F, j);
                        for (C1394Nk0 c1394Nk0 : AbstractC0151Bl0.a) {
                            float floorMod2 = ((float) Math.floorMod(floatValue - c1394Nk0.e, 1600)) / 1600;
                            float d = floorMod2 < 0.5f ? AbstractC7582tT2.d(0.42f, 0.0f, 0.58f, 1.0f, floorMod2 / 0.5f) : 1.0f - AbstractC7582tT2.d(0.42f, 0.0f, 0.58f, 1.0f, (floorMod2 - 0.5f) / 0.5f);
                            float f3 = (0.75f * d) + 0.25f;
                            float f4 = (0.34999996f * d) + 0.8f;
                            float B3 = interfaceC2712a10.B(c1394Nk0.c) / 2.0f;
                            interfaceC2712a10.D(ZK.b(f3, c1394Nk0.d), B3 * f4, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(interfaceC2712a10.B(c1394Nk0.a) + B3, interfaceC2712a10.B(c1394Nk0.b) + B3), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                        }
                        return c0589Fq2;
                    } catch (Throwable th) {
                        th = th;
                        AbstractC5894mj.r(F, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = C;
                }
            case 2:
                return (Float) ((InterfaceC0543Ff0) j92.getValue()).l(Float.valueOf(((Number) obj).floatValue()));
            case 3:
                return new C8454wy0(MX2.a(((PW) obj).T(((LZ) j92.getValue()).N), 0));
            case 4:
                ((TK1) obj).b(((Number) j92.getValue()).floatValue());
                return c0589Fq2;
            case 5:
                ((TK1) obj).b(((Number) j92.getValue()).floatValue());
                return c0589Fq2;
            case 6:
                ((TK1) obj).b(((Number) j92.getValue()).floatValue());
                return c0589Fq2;
            case 7:
                ((TK1) obj).b(((Number) j92.getValue()).floatValue());
                return c0589Fq2;
            case 8:
                ((TK1) obj).b(((Number) j92.getValue()).floatValue());
                return c0589Fq2;
            case 9:
                ((TK1) obj).b(((Number) j92.getValue()).floatValue());
                return c0589Fq2;
            case 10:
                ((InterfaceC0543Ff0) j92.getValue()).l(new C7891ui1(((C7891ui1) obj).a));
                return c0589Fq2;
            default:
                C1589Ph.a.a();
                InterfaceC2712a10.a0((InterfaceC2712a10) obj, ZK.b(((Number) j92.getValue()).floatValue(), C1589Ph.c().l), 0L, 0L, AbstractC7583tU.a(24.0f, 24.0f), new C2500Ya2(3.0f, 0.0f, 0, 0, C7562tO2.n(new float[]{20.0f, 16.0f}), 14), 230);
                return c0589Fq2;
        }
    }
}

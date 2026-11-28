package defpackage;

import java.util.List;

/* renamed from: s32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7228s32 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ long P;
    public final /* synthetic */ C2559Yp1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ C2663Zp1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7228s32(boolean z, long j, C2559Yp1 c2559Yp1, long j2, C2663Zp1 c2663Zp1) {
        super(1);
        this.O = z;
        this.P = j;
        this.Q = c2559Yp1;
        this.R = j2;
        this.S = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        C4526hF2 c4526hF2;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float c = C5716m02.c(interfaceC2712a10.d());
        float f = c * 0.08f;
        if (this.O) {
            float f2 = 0.24f * c;
            InterfaceC2712a10.a0(interfaceC2712a10, ZK.b(0.35f, this.P), 0L, 0L, AbstractC7583tU.a(f2, f2), null, 246);
        }
        float h = this.Q.h();
        long j2 = this.R;
        C2663Zp1 c2663Zp1 = this.S;
        long Y = interfaceC2712a10.Y();
        C4526hF2 F = interfaceC2712a10.F();
        long C = F.C();
        F.t().o();
        try {
            ((CP) F.O).A(h, Y);
            float f3 = c - (2 * f);
            float f4 = 0.18f * c;
            try {
                InterfaceC2712a10.a0(interfaceC2712a10, AbstractC5216k03.b(1140850688), HO2.a(3.0f + f, 5.0f + f), KZ2.a(f3, f3), AbstractC7583tU.a(f4, f4), null, 240);
                InterfaceC2712a10.a0(interfaceC2712a10, ZK.d, HO2.a(f, f), KZ2.a(f3, f3), AbstractC7583tU.a(f4, f4), null, 240);
                InterfaceC2712a10.a0(interfaceC2712a10, AbstractC5216k03.d(4290624957L), HO2.a(f, f), KZ2.a(f3, f3), AbstractC7583tU.a(f4, f4), new C2500Ya2(2.0f, 0.0f, 0, 0, null, 30), 224);
                float f5 = c * 0.075f;
                for (C1727Qp1 c1727Qp1 : (List) AbstractC7478t32.b.get(BU2.l(c2663Zp1.h(), 1, 6) - 1)) {
                    interfaceC2712a10.D(j2, f5, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a((f3 * ((Number) c1727Qp1.N).floatValue()) + f, (((Number) c1727Qp1.O).floatValue() * f3) + f), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                }
                AbstractC5894mj.r(F, C);
                return C0589Fq2.a;
            } catch (Throwable th) {
                th = th;
                j = C;
                c4526hF2 = F;
                AbstractC5894mj.r(c4526hF2, j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = C;
            c4526hF2 = F;
        }
    }
}

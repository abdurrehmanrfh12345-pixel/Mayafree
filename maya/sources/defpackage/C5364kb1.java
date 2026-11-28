package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: kb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5364kb1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ J92 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5364kb1(long j, J92 j92, int i) {
        super(1);
        this.O = i;
        this.P = j;
        this.Q = j92;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC2712a10.b0((InterfaceC2712a10) obj, this.P, 0L, 0L, BU2.k(((Number) this.Q.getValue()).floatValue(), 0.0f, 1.0f), null, 118);
                return C0589Fq2.a;
            case 1:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float d = C5716m02.d(interfaceC2712a10.d());
                float b = C5716m02.b(interfaceC2712a10.d());
                if (d > 0.0f && b > 0.0f) {
                    float min = Math.min(0.92f * d, 0.95f * b);
                    float f = (d - min) / 2.0f;
                    float f2 = (b - min) / 2.0f;
                    long j = this.P;
                    ((CP) interfaceC2712a10.F().O).F(f, f2);
                    try {
                        C0526Fb a = TS2.a();
                        float f3 = 0.5f * min;
                        float f4 = 0.86f * min;
                        a.i(f3, f4);
                        float f5 = 0.46f * min;
                        float f6 = 0.02f * min;
                        a.f((-min) * 0.16f, f5, min * 0.17f, f6, f3, min * 0.27f);
                        a.f(min * 0.83f, f6, min * 1.16f, f5, f3, f4);
                        a.e();
                        InterfaceC2712a10.j(interfaceC2712a10, a, UG.h0(new C1727Qp1[]{new C1727Qp1(Float.valueOf(0.0f), new ZK(ZK.b(0.24f, j))), new C1727Qp1(Float.valueOf(1.0f), new ZK(ZK.b(0.07f, j)))}, min, 8), 0.0f, null, 60);
                        interfaceC2712a10.F().t().o();
                        interfaceC2712a10.F().t().d(a, 1);
                        Iterator it = AbstractC0808Ht1.a.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            J92 j92 = this.Q;
                            if (hasNext) {
                                List list = (List) it.next();
                                C0526Fb a2 = TS2.a();
                                int i = 0;
                                for (Object obj2 : list) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        TK.s();
                                        throw null;
                                    }
                                    long j2 = ((C7891ui1) obj2).a;
                                    if (i == 0) {
                                        a2.i(C7891ui1.e(j2) * min, C7891ui1.f(j2) * min);
                                    } else {
                                        a2.h(C7891ui1.e(j2) * min, C7891ui1.f(j2) * min);
                                    }
                                    i = i2;
                                }
                                InterfaceC2712a10.O(interfaceC2712a10, a2, ZK.b(((Number) ((C2945ax0) j92).Q.getValue()).floatValue() * 0.22f, j), new C2500Ya2(min * 0.045f, 0.0f, 0, 0, null, 30), 52);
                                InterfaceC2712a10.O(interfaceC2712a10, a2, ZK.b(((Number) j92.getValue()).floatValue() * 0.7f, j), new C2500Ya2(min * 0.012f, 0.0f, 0, 0, null, 30), 52);
                            } else {
                                interfaceC2712a10.F().t().k();
                                InterfaceC2712a10.O(interfaceC2712a10, a, ZK.b(((Number) ((C2945ax0) j92).Q.getValue()).floatValue() * 0.35f, j), new C2500Ya2(min * 0.008f, 0.0f, 0, 0, null, 30), 52);
                                ((CP) interfaceC2712a10.F().O).F(-f, -f2);
                            }
                        }
                    } catch (Throwable th) {
                        ((CP) interfaceC2712a10.F().O).F(-f, -f2);
                        throw th;
                    }
                }
                return C0589Fq2.a;
            default:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                float d2 = C5716m02.d(interfaceC2712a102.d()) / 3;
                for (int i3 = 0; i3 < 3; i3++) {
                    float abs = ((Math.abs((float) Math.sin(AbstractC4244g8.q(r4, 0.28f, ((Number) this.Q.getValue()).floatValue(), 3.1415927f))) * 0.75f) + 0.25f) * C5716m02.b(interfaceC2712a102.d());
                    float f7 = (i3 + 0.5f) * d2;
                    float f8 = abs / 2.0f;
                    interfaceC2712a102.w(this.P, HO2.a(f7, (C5716m02.b(interfaceC2712a102.d()) / 2.0f) - f8), HO2.a(f7, (C5716m02.b(interfaceC2712a102.d()) / 2.0f) + f8), d2 * 0.42f, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                }
                return C0589Fq2.a;
        }
    }
}

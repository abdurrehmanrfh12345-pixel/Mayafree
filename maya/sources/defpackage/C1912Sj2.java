package defpackage;

import java.util.List;

/* renamed from: Sj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1912Sj2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2016Tj2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1912Sj2(C2016Tj2 c2016Tj2, int i) {
        super(1);
        this.O = i;
        this.P = c2016Tj2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C2332Wk2 c2332Wk2;
        switch (this.O) {
            case 0:
                List list = (List) obj;
                C2016Tj2 c2016Tj2 = this.P;
                C2332Wk2 c2332Wk22 = c2016Tj2.R0().n;
                if (c2332Wk22 != null) {
                    C2228Vk2 c2228Vk2 = c2332Wk22.a;
                    C9119zd c9119zd = c2228Vk2.a;
                    C6655pl2 c6655pl2 = c2016Tj2.b0;
                    InterfaceC4296gL interfaceC4296gL = c2016Tj2.l0;
                    c2332Wk2 = new C2332Wk2(new C2228Vk2(c9119zd, C6655pl2.e(c6655pl2, interfaceC4296gL != null ? interfaceC4296gL.a() : ZK.h, 0L, null, null, null, 0L, null, 0, 0L, 16777214), c2228Vk2.c, c2228Vk2.d, c2228Vk2.e, c2228Vk2.f, c2228Vk2.g, c2228Vk2.h, c2228Vk2.i, c2228Vk2.j), c2332Wk22.b, c2332Wk22.c);
                    list.add(c2332Wk2);
                } else {
                    c2332Wk2 = null;
                }
                return Boolean.valueOf(c2332Wk2 != null);
            case 1:
                C9119zd c9119zd2 = (C9119zd) obj;
                C2016Tj2 c2016Tj22 = this.P;
                C1808Rj2 c1808Rj2 = c2016Tj22.q0;
                if (c1808Rj2 == null) {
                    C1808Rj2 c1808Rj22 = new C1808Rj2(c2016Tj22.a0, c9119zd2);
                    C2299Wc1 c2299Wc1 = new C2299Wc1(c9119zd2, c2016Tj22.b0, c2016Tj22.c0, c2016Tj22.e0, c2016Tj22.f0, c2016Tj22.g0, c2016Tj22.h0, c2016Tj22.i0);
                    c2299Wc1.c(c2016Tj22.R0().k);
                    c1808Rj22.d = c2299Wc1;
                    c2016Tj22.q0 = c1808Rj22;
                } else if (!TX2.b(c9119zd2, c1808Rj2.b)) {
                    c1808Rj2.b = c9119zd2;
                    C2299Wc1 c2299Wc12 = c1808Rj2.d;
                    if (c2299Wc12 != null) {
                        C6655pl2 c6655pl22 = c2016Tj22.b0;
                        InterfaceC0119Bd0 interfaceC0119Bd0 = c2016Tj22.c0;
                        int i = c2016Tj22.e0;
                        boolean z = c2016Tj22.f0;
                        int i2 = c2016Tj22.g0;
                        int i3 = c2016Tj22.h0;
                        List list2 = c2016Tj22.i0;
                        c2299Wc12.a = c9119zd2;
                        c2299Wc12.b = c6655pl22;
                        c2299Wc12.c = interfaceC0119Bd0;
                        c2299Wc12.d = i;
                        c2299Wc12.e = z;
                        c2299Wc12.f = i2;
                        c2299Wc12.g = i3;
                        c2299Wc12.h = list2;
                        c2299Wc12.l = null;
                        c2299Wc12.n = null;
                        c2299Wc12.p = -1;
                        c2299Wc12.o = -1;
                        C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    }
                }
                AbstractC3102bZ2.c(c2016Tj22);
                KY2.g(c2016Tj22);
                AbstractC4044fK2.d(c2016Tj22);
                return Boolean.TRUE;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C2016Tj2 c2016Tj23 = this.P;
                C1808Rj2 c1808Rj23 = c2016Tj23.q0;
                if (c1808Rj23 == null) {
                    return Boolean.FALSE;
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = c2016Tj23.m0;
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(c1808Rj23);
                }
                C1808Rj2 c1808Rj24 = c2016Tj23.q0;
                if (c1808Rj24 != null) {
                    c1808Rj24.c = booleanValue;
                }
                AbstractC3102bZ2.c(c2016Tj23);
                KY2.g(c2016Tj23);
                AbstractC4044fK2.d(c2016Tj23);
                return Boolean.TRUE;
        }
    }
}

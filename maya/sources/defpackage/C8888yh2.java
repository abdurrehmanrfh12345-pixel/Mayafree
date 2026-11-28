package defpackage;

import androidx.compose.ui.layout.a;

/* renamed from: yh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8888yh2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6655pl2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8888yh2(C6655pl2 c6655pl2, int i) {
        super(3);
        this.O = i;
        this.P = c6655pl2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, Ek2] */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long a;
        long a2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC1073Kh2.k(AbstractC1073Kh2.a, this.P, true, to, 392);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                ((Number) obj3).intValue();
                to2.b0(1582736677);
                PW pw = (PW) to2.l(AbstractC3560dP.f);
                InterfaceC0119Bd0 interfaceC0119Bd0 = (InterfaceC0119Bd0) to2.l(AbstractC3560dP.i);
                HD0 hd0 = (HD0) to2.l(AbstractC3560dP.l);
                C6655pl2 c6655pl2 = this.P;
                boolean g = to2.g(c6655pl2) | to2.g(hd0);
                Object Q = to2.Q();
                Object obj4 = OO.a;
                if (g || Q == obj4) {
                    Q = SO2.i(c6655pl2, hd0);
                    to2.l0(Q);
                }
                C6655pl2 c6655pl22 = (C6655pl2) Q;
                boolean g2 = to2.g(interfaceC0119Bd0) | to2.g(c6655pl22);
                Object Q2 = to2.Q();
                if (g2 || Q2 == obj4) {
                    C7494t72 c7494t72 = c6655pl22.a;
                    AbstractC0223Cd0 abstractC0223Cd0 = c7494t72.f;
                    C3370ce0 c3370ce0 = c7494t72.c;
                    if (c3370ce0 == null) {
                        c3370ce0 = C3370ce0.R;
                    }
                    C2510Yd0 c2510Yd0 = c7494t72.d;
                    int i = c2510Yd0 != null ? c2510Yd0.a : 0;
                    C2614Zd0 c2614Zd0 = c7494t72.e;
                    Q2 = ((C0327Dd0) interfaceC0119Bd0).b(abstractC0223Cd0, c3370ce0, i, c2614Zd0 != null ? c2614Zd0.a : 1);
                    to2.l0(Q2);
                }
                J92 j92 = (J92) Q2;
                Object Q3 = to2.Q();
                Object obj5 = Q3;
                if (Q3 == obj4) {
                    Object value = j92.getValue();
                    ?? obj6 = new Object();
                    obj6.a = hd0;
                    obj6.b = pw;
                    obj6.c = interfaceC0119Bd0;
                    obj6.d = c6655pl2;
                    obj6.e = value;
                    a2 = AbstractC3897ek2.a(c6655pl2, pw, interfaceC0119Bd0, AbstractC3897ek2.a, 1);
                    obj6.f = a2;
                    to2.l0(obj6);
                    obj5 = obj6;
                }
                C0461Ek2 c0461Ek2 = (C0461Ek2) obj5;
                Object value2 = j92.getValue();
                if (hd0 != c0461Ek2.a || !TX2.b(pw, c0461Ek2.b) || !TX2.b(interfaceC0119Bd0, c0461Ek2.c) || !TX2.b(c6655pl22, c0461Ek2.d) || !TX2.b(value2, c0461Ek2.e)) {
                    c0461Ek2.a = hd0;
                    c0461Ek2.b = pw;
                    c0461Ek2.c = interfaceC0119Bd0;
                    c0461Ek2.d = c6655pl22;
                    c0461Ek2.e = value2;
                    a = AbstractC3897ek2.a(c6655pl22, pw, interfaceC0119Bd0, AbstractC3897ek2.a, 1);
                    c0461Ek2.f = a;
                }
                C9113zb1 c9113zb1 = C9113zb1.b;
                boolean i2 = to2.i(c0461Ek2);
                Object Q4 = to2.Q();
                if (i2 || Q4 == obj4) {
                    Q4 = new C0357Dk2(c0461Ek2, 1);
                    to2.l0(Q4);
                }
                InterfaceC0216Cb1 b = a.b(c9113zb1, (InterfaceC1063Kf0) Q4);
                to2.r(false);
                return b;
        }
    }
}

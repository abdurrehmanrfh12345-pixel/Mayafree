package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* renamed from: yo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8914yo0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8914yo0(List list, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(4);
        this.O = list;
        this.P = f;
        this.Q = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        InterfaceC0216Cb1 c;
        long j;
        Object obj5 = (TE0) obj;
        int intValue = ((Number) obj2).intValue();
        TO to = (TO) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (to.g(obj5) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= to.e(intValue) ? 32 : 16;
        }
        if ((i & 147) == 146 && to.F()) {
            to.V();
        } else {
            C4772iE1 c4772iE1 = (C4772iE1) this.O.get(intValue);
            to.b0(-609774420);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = d.f(d.p(c9113zb1, this.P), 44);
            if (JZ2.i()) {
                c = JZ2.g(c9113zb1, EnumC6528pG.Q, 18);
            } else {
                float f2 = 18;
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                InterfaceC0216Cb1 f3 = LZ2.f(c9113zb1, AbstractC6304oM1.b(C1589Ph.b().O * f2));
                c1589Ph.a();
                InterfaceC0216Cb1 b = a.b(f3, ZK.b(0.42f, C1589Ph.c().i), PO2.a);
                c1589Ph.a();
                long b2 = ZK.b(0.55f, C1589Ph.c().j);
                c1589Ph.a();
                c = BX2.c(1, b2, b, AbstractC6304oM1.b(C1589Ph.b().O * f2));
            }
            InterfaceC0216Cb1 k = f.k(c);
            to.b0(1781475966);
            Object obj6 = this.Q;
            boolean g = to.g(obj6) | to.g(c4772iE1);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new B80(8, obj6, c4772iE1);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 e = a.e(k, false, null, null, (InterfaceC0439Ef0) Q, 7);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, e);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, b3);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 c1854Rv0 = c4772iE1.a;
            if (JZ2.i()) {
                j = AbstractC2772aG.a();
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            }
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 17), j, to, 432, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, X51.b));
            String g2 = p13.g(c4772iE1.b, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I, to, 0, 3072, 57338);
            to.r(true);
            to.r(false);
        }
        return C0589Fq2.a;
    }
}

package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: v1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7967v1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7967v1(int i, long j, String str, String str2) {
        super(3);
        this.O = i;
        this.P = str;
        this.Q = j;
        this.R = str2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    AbstractC0699Gs0.a(M03.h(), null, d.l(c9113zb1, 22), this.Q, to, 432, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, X51.c));
                    C6655pl2 z = C1779Rc1.z();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(this.R, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65530);
                    to.r(true);
                    AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(this.P, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, this.Q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.n, to2, 0, 1575936, 57338);
                    AbstractC2020Tk2.b(this.R, null, C0651Gg0.j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 2, 0, null, AbstractC0547Fg0.M, to2, 0, 1575936, 56826);
                }
                return C0589Fq2.a;
        }
    }
}

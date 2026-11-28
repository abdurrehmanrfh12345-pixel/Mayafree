package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: cc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3361cc extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ InterfaceC9141zi1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3361cc(long j, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC9141zi1 interfaceC9141zi1) {
        super(2);
        this.O = j;
        this.P = z;
        this.Q = interfaceC0216Cb1;
        this.R = interfaceC9141zi1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            long j = this.O;
            C0767Hj0 c0767Hj0 = OO.a;
            InterfaceC9141zi1 interfaceC9141zi1 = this.R;
            boolean z = this.P;
            if (j != 9205357640488583168L) {
                to.b0(-837727128);
                InterfaceC2421Xh interfaceC2421Xh = z ? AbstractC4508hB0.b : AbstractC4508hB0.a;
                InterfaceC0216Cb1 k = d.k(this.Q, OZ.b(j), OZ.a(j), 0.0f, 0.0f, 12);
                C8803yM1 b = AbstractC8553xM1.b(interfaceC2421Xh, C7363sb1.X, to, 0);
                int i = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, k);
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
                C9113zb1 c9113zb1 = C9113zb1.b;
                boolean i2 = to.i(interfaceC9141zi1);
                Object Q = to.Q();
                if (i2 || Q == c0767Hj0) {
                    Q = new C3111bc(interfaceC9141zi1, 0);
                    to.l0(Q);
                }
                VS2.i(c9113zb1, (InterfaceC0439Ef0) Q, z, to, 6);
                to.r(true);
                to.r(false);
            } else {
                to.b0(-836867312);
                boolean i3 = to.i(interfaceC9141zi1);
                Object Q2 = to.Q();
                if (i3 || Q2 == c0767Hj0) {
                    Q2 = new C3111bc(interfaceC9141zi1, 1);
                    to.l0(Q2);
                }
                VS2.i(this.Q, (InterfaceC0439Ef0) Q2, z, to, 0);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }
}

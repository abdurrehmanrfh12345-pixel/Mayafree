package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class K40 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ long P;
    public final /* synthetic */ O31 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K40(long j, long j2, O31 o31, long j3, C6819qQ0 c6819qQ0) {
        super(2);
        C7294sK0 c7294sK0 = C7294sK0.e0;
        this.O = j;
        this.P = j2;
        this.Q = o31;
        this.R = j3;
        this.S = c7294sK0;
        this.T = c6819qQ0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.e;
            InterfaceC0216Cb1 d = d.d(a.o(c9113zb1, f, 0.0f, 2), 1.0f);
            float f2 = 24;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C6054nM1 b = AbstractC6304oM1.b(C1589Ph.b().O * f2);
            ZK zk = new ZK(ZK.b(0.45f, this.P));
            float f3 = 8;
            Y51 y51 = JZ2.i() ? Y51.U : Y51.T;
            c1589Ph.a();
            InterfaceC0216Cb1 m = a.m(OS2.b(d, b, this.O, zk, f3, y51, this.Q, C1589Ph.b().O * f2, false), f);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            InterfaceC0216Cb1 f4 = LZ2.f(d.l(c9113zb1, 34), AbstractC6304oM1.a);
            long j = this.P;
            InterfaceC0216Cb1 b3 = androidx.compose.foundation.a.b(f4, ZK.b(0.22f, j), PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, b3);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            AbstractC0699Gs0.a(VS2.o(), null, d.l(c9113zb1, 18), j, to, 432, 0);
            to.r(true);
            float f5 = X51.c;
            String f6 = AbstractC6454oy.f(c9113zb1, f5, to, R.string.shell_comp_engine_title, to);
            C6655pl2 z2 = C1779Rc1.z();
            c1589Ph.a();
            AbstractC2020Tk2.b(f6, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to, 0, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f5));
            long j2 = this.R;
            String f7 = p13.f(R.plurals.shell_comp_engine_body, (int) BU2.m(j2, 0L, 2147483647L), new Object[]{String.valueOf(j2)}, to);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(f7, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(X51.b), C7363sb1.X, to, 6);
            int i4 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, d2);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b4);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h4);
            String g = p13.g(R.string.shell_common_not_now, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            OV0.c(g, this.S, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, false, 0L, to, 0, 56);
            String g2 = p13.g(R.string.shell_comp_engine_switch, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            OV0.a(g2, this.T, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, false, j, to, 0, 24);
            to.r(true);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}

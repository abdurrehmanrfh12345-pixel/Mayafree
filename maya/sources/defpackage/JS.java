package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class JS extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ C6054nM1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ O31 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JS(float f, C6054nM1 c6054nM1, long j, long j2, O31 o31, InterfaceC0439Ef0 interfaceC0439Ef0, C6468p1 c6468p1) {
        super(2);
        this.O = f;
        this.P = c6054nM1;
        this.Q = j;
        this.R = j2;
        this.S = o31;
        this.T = interfaceC0439Ef0;
        this.U = c6468p1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.e;
            InterfaceC0216Cb1 h = d.h(d.d(a.o(c9113zb1, f, 0.0f, 2), 1.0f), 0.0f, this.O, 1);
            ZK zk = new ZK(ZK.b(0.45f, this.R));
            float f2 = 8;
            Y51 y51 = JZ2.i() ? Y51.U : Y51.T;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 e = FY2.e(a.m(OS2.b(h, this.P, this.Q, zk, f2, y51, this.S, C1589Ph.b().O * 24, false), f), FY2.d(0, to, 0, 1));
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, e);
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
            YQ2.c(to, c6060nO4, h2);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            InterfaceC0216Cb1 f3 = LZ2.f(d.l(c9113zb1, 38), AbstractC6304oM1.a);
            long j = this.R;
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f3, ZK.b(0.22f, j), PO2.a);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, b2);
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
            YQ2.c(to, c6060nO, e2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h4);
            AbstractC0699Gs0.a(VS2.o(), null, d.l(c9113zb1, 20), j, to, 432, 0);
            to.r(true);
            float f4 = X51.c;
            String f5 = AbstractC6454oy.f(c9113zb1, f4, to, R.string.settings_voice_normal_soul, to);
            C6655pl2 z2 = C1779Rc1.z();
            c1589Ph.a();
            AbstractC2020Tk2.b(f5, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to, 0, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f4));
            String g = p13.g(R.string.settings_voice_soulgate_body, to);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            String g2 = AT0.g(c9113zb1, f4, to, R.string.settings_voice_soulgate_question, to);
            C6655pl2 x = C1779Rc1.x();
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(X51.b), C7363sb1.X, to, 6);
            int i4 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, d);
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
            YQ2.c(to, c6060nO, b3);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h5);
            String g3 = p13.g(R.string.settings_voice_soulgate_keep_off, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            OV0.a(g3, this.T, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, false, j, to, 0, 24);
            String g4 = p13.g(R.string.settings_voice_soulgate_turn_on, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            OV0.c(g4, this.U, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, false, 0L, to, 0, 56);
            to.r(true);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}

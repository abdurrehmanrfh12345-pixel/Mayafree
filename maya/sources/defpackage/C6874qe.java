package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: qe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6874qe extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ C6054nM1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ O31 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6874qe(float f, C6054nM1 c6054nM1, long j, long j2, O31 o31, boolean z, Context context, YT0 yt0) {
        super(2);
        C7294sK0 c7294sK0 = C7294sK0.c0;
        this.O = f;
        this.P = c6054nM1;
        this.Q = j;
        this.R = j2;
        this.S = o31;
        this.T = z;
        this.U = context;
        this.V = yt0;
        this.W = c7294sK0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9113zb1 c9113zb1;
        TO to;
        TO to2 = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
            to2.V();
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            float f = X51.e;
            InterfaceC0216Cb1 h = d.h(d.d(a.o(c9113zb12, f, 0.0f, 2), 1.0f), 0.0f, this.O, 1);
            ZK zk = new ZK(ZK.b(0.45f, this.R));
            float f2 = 8;
            Y51 y51 = JZ2.i() ? Y51.U : Y51.T;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 e = FY2.e(a.m(OS2.b(h, this.P, this.Q, zk, f2, y51, this.S, C1589Ph.b().O * 24, false), f), FY2.d(0, to2, 0, 1));
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, e);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to2.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to2, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to2, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to2, c6060nO4, h2);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
            int i2 = to2.P;
            InterfaceC3431ct1 n2 = to2.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb12);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, c6060nO, b);
            YQ2.c(to2, c6060nO2, n2);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to2, i2, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h3);
            InterfaceC0216Cb1 f3 = LZ2.f(d.l(c9113zb12, 38), AbstractC6304oM1.a);
            long j = this.R;
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f3, ZK.b(0.22f, j), PO2.a);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to2.P;
            InterfaceC3431ct1 n3 = to2.n();
            InterfaceC0216Cb1 h4 = CP0.h(to2, b2);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, c6060nO, e2);
            YQ2.c(to2, c6060nO2, n3);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h4);
            AbstractC0699Gs0.a(VS2.o(), null, d.l(c9113zb12, 20), j, to2, 432, 0);
            to2.r(true);
            float f4 = X51.c;
            AbstractC8216w03.a(to2, d.p(c9113zb12, f4));
            boolean z2 = this.T;
            String m = z2 ? AT0.m(to2, 698160107, R.string.shell_comp_key_title_expired, to2, false) : AT0.m(to2, 698162635, R.string.shell_comp_key_title_missing, to2, false);
            C6655pl2 z3 = C1779Rc1.z();
            c1589Ph.a();
            AbstractC2020Tk2.b(m, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z3, to2, 0, 0, 65530);
            to2.r(true);
            AbstractC8216w03.a(to2, d.f(c9113zb12, f4));
            String m2 = z2 ? AT0.m(to2, 2071913583, R.string.shell_comp_key_body_expired, to2, false) : AT0.m(to2, 2072010799, R.string.shell_comp_key_body_missing, to2, false);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(m2, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
            AbstractC8216w03.a(to2, d.f(c9113zb12, X51.d));
            if (z2) {
                to2.b0(2072318505);
                AbstractC7582tT2.b(1, p13.g(R.string.shell_comp_key_expired_step1, to2), j, to2, 6);
                AbstractC7582tT2.b(2, p13.g(R.string.shell_comp_key_expired_step2, to2), j, to2, 6);
                AbstractC7582tT2.b(3, p13.g(R.string.shell_comp_key_expired_step3, to2), j, to2, 6);
                String g = AT0.g(c9113zb12, X51.a, to2, R.string.shell_comp_key_expired_own_key, to2);
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                to2.r(false);
                to = to2;
                c9113zb1 = c9113zb12;
            } else {
                to2.b0(2072871483);
                AbstractC7582tT2.b(1, p13.g(R.string.shell_comp_key_missing_step1, to2), j, to2, 6);
                AbstractC7582tT2.b(2, p13.g(R.string.shell_comp_key_missing_step2, to2), j, to2, 6);
                AbstractC7582tT2.b(3, p13.g(R.string.shell_comp_key_missing_step3, to2), j, to2, 6);
                AbstractC7582tT2.b(4, p13.g(R.string.shell_comp_key_missing_step4, to2), j, to2, 6);
                AbstractC7582tT2.b(5, p13.g(R.string.shell_comp_key_missing_step5, to2), j, to2, 6);
                String g2 = AT0.g(c9113zb12, X51.a, to2, R.string.shell_comp_key_missing_privacy, to2);
                C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                c9113zb1 = c9113zb12;
                AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
                to = to2;
                to.r(false);
            }
            C9113zb1 c9113zb13 = c9113zb1;
            OV0.a(AT0.g(c9113zb13, f, to, R.string.shell_common_get_free_key, to), new E0(this.U, 11), d.d(c9113zb13, 1.0f), M03.M(), false, j, to, 384, 16);
            float f5 = X51.b;
            AbstractC8216w03.a(to, d.f(c9113zb13, f5));
            InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(f5), C7363sb1.X, to, 6);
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
            String g3 = p13.g(R.string.shell_common_where_to_paste, to);
            C1854Rv0 o0 = M03.o0();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            OV0.c(g3, this.V, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), o0, false, 0L, to, 0, 48);
            String g4 = p13.g(R.string.shell_common_close, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            OV0.c(g4, this.W, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, false, 0L, to, 0, 56);
            to.r(true);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}

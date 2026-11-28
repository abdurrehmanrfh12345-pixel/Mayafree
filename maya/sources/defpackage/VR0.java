package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public final class VR0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C4168fp2 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC7329sT S;
    public final /* synthetic */ C5671lp2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VR0(C4168fp2 c4168fp2, boolean z, int i, Context context, AS as, C5671lp2 c5671lp2) {
        super(3);
        this.O = c4168fp2;
        this.P = z;
        this.Q = i;
        this.R = context;
        this.S = as;
        this.T = c5671lp2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C6060nO c6060nO;
        String str;
        long j;
        C4168fp2 c4168fp2;
        C4168fp2 c4168fp22;
        TO to;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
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
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to2, c6060nO2, b);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to2, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to2, c6060nO5, h);
            SimpleDateFormat simpleDateFormat = WR0.b;
            C4168fp2 c4168fp23 = this.O;
            String format = simpleDateFormat.format(new Date(c4168fp23.h));
            to2.b0(1491958080);
            boolean z2 = this.P;
            if (z2) {
                int i2 = this.Q;
                c6060nO = c6060nO3;
                str = AbstractC5894mj.s(" · ", p13.f(R.plurals.toolsui_mkt_days_old, i2, new Object[]{String.valueOf(i2)}, to2));
            } else {
                c6060nO = c6060nO3;
                str = "";
            }
            to2.r(false);
            String str2 = c4168fp23.f;
            String j2 = AbstractC3830eU.j(format, str, AbstractC2396Xa2.p(str2) ? "" : " · ".concat(str2));
            C6655pl2 B = C1779Rc1.B();
            if (z2) {
                C1589Ph.a.a();
                j = C1589Ph.c().m;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            }
            long j3 = j;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            C6060nO c6060nO6 = c6060nO;
            AbstractC2020Tk2.b(j2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to2, 0, 0, 65528);
            String g = p13.g(R.string.toolsui_mkt_ai_tag, to2);
            C6655pl2 B2 = C1779Rc1.B();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B2, to2, 0, 0, 65530);
            to2.r(true);
            float f = X51.a;
            AbstractC8216w03.a(to2, d.f(c9113zb1, f));
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(c4168fp23.c, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
            TO to3 = to2;
            to3.b0(-1221389730);
            if (!AbstractC2396Xa2.p(c4168fp23.d)) {
                C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                c1589Ph.a();
                c4168fp2 = c4168fp23;
                AbstractC2020Tk2.b(c4168fp23.d, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to3, 0, 0, 65530);
                to3 = to3;
            } else {
                c4168fp2 = c4168fp23;
            }
            to3.r(false);
            C4168fp2 c4168fp24 = c4168fp2;
            String h2 = p13.h(R.string.toolsui_mkt_hook_line, new Object[]{c4168fp24.e}, to3);
            C6655pl2 I3 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            TO to4 = to3;
            AbstractC2020Tk2.b(h2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to4, 0, 0, 65530);
            to4.b0(-1221381553);
            String str3 = c4168fp24.g;
            if (!AbstractC2396Xa2.p(str3)) {
                String h3 = p13.h(R.string.toolsui_common_source_line, new Object[]{str3}, to4);
                C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                c4168fp22 = c4168fp24;
                AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, I4, to4, 0, 3120, 55290);
                to = to4;
            } else {
                c4168fp22 = c4168fp24;
                to = to4;
            }
            to.r(false);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.X, to, 6);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO2, b2);
            YQ2.c(to, c6060nO6, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h4);
            C4168fp2 c4168fp25 = c4168fp22;
            TO to5 = to;
            RX2.c(new B80(27, c4168fp25, this.R), null, false, null, null, null, null, null, null, AbstractC6806qN.q, to5, 805306368, 510);
            RX2.c(new GR0((AS) this.S, this.T, c4168fp25, 1), null, false, null, null, null, null, null, null, AbstractC6806qN.r, to5, 805306368, 510);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}

package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* loaded from: classes.dex */
public final class ZQ extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ C6986r52 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ C6315oP0 S;
    public final /* synthetic */ C6315oP0 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC0543Ff0 X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZQ(List list, boolean z, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, C6315oP0 c6315oP0, C6315oP0 c6315oP02, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(2);
        this.O = list;
        this.P = z;
        this.Q = c6986r52;
        this.R = interfaceC1367Nd1;
        this.S = c6315oP0;
        this.T = c6315oP02;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC0543Ff0;
        this.Y = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to;
        boolean z;
        C9113zb1 c9113zb1;
        String f;
        boolean z2;
        TO to2 = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
            to2.V();
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to2.a instanceof InterfaceC1693Qh;
            if (!z3) {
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
            YQ2.c(to2, c6060nO4, h);
            boolean booleanValue = ((Boolean) this.R.getValue()).booleanValue();
            C6315oP0 c6315oP0 = this.T;
            if (!booleanValue) {
                to2.b0(849920237);
                String g = p13.g(R.string.settings_safety_contacts_permission_body, to2);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, UO2.e(19), 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 6, 64506);
                to = to2;
                AbstractC8216w03.a(to, d.f(c9113zb12, 12));
                RX2.c(new C4885ih(this.S, 8), null, false, null, null, null, null, null, null, RM.b, to, 805306368, 510);
                RX2.c(new C4885ih(c6315oP0, 9), null, false, null, null, null, null, null, null, RM.c, to, 805306368, 510);
                to.r(false);
            } else if (((Boolean) this.U.getValue()).booleanValue()) {
                to2.b0(850907215);
                InterfaceC0216Cb1 f2 = d.f(d.d(c9113zb12, 1.0f), 120);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i2 = to2.P;
                InterfaceC3431ct1 n2 = to2.n();
                InterfaceC0216Cb1 h2 = CP0.h(to2, f2);
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo0);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, c6060nO, e);
                YQ2.c(to2, c6060nO2, n2);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to2, i2, c6060nO3);
                }
                YQ2.c(to2, c6060nO4, h2);
                C1589Ph.a.a();
                AbstractC7517tD1.a(null, C1589Ph.c().k, 0.0f, 0L, 0, to2, 0, 29);
                to2.r(true);
                to2.r(false);
                z2 = true;
                to = to2;
                to.r(z2);
            } else if (((List) this.V.getValue()).isEmpty()) {
                to2.b0(851166375);
                String g2 = p13.g(R.string.settings_safety_contacts_none_found, to2);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                to2.r(false);
                to = to2;
            } else {
                to2.b0(851541351);
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
                String str = (String) interfaceC1367Nd1.getValue();
                C2895ak2 o = AbstractC5106jZ2.o(to2);
                InterfaceC0216Cb1 d2 = d.d(c9113zb12, 1.0f);
                to2.b0(-803814007);
                Object Q = to2.Q();
                if (Q == OO.a) {
                    Q = new C6975r3(interfaceC1367Nd1, 23);
                    to2.l0(Q);
                }
                to2.r(false);
                AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q, d2, false, false, null, null, RM.d, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to2, 12583344, 12582912, 0, 1965944);
                AbstractC8216w03.a(to2, d.f(c9113zb12, 10));
                List list = this.O;
                if (list.isEmpty()) {
                    to2.b0(852007374);
                    String h3 = p13.h(R.string.settings_safety_contacts_no_match, new Object[]{(String) interfaceC1367Nd1.getValue()}, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    to = to2;
                    z = false;
                    to.r(false);
                    c9113zb1 = c9113zb12;
                } else {
                    to = to2;
                    z = false;
                    to.b0(852344871);
                    InterfaceC0216Cb1 h4 = d.h(c9113zb12, 0.0f, 320, 1);
                    boolean z4 = this.P;
                    C6986r52 c6986r52 = this.Q;
                    TY2.a(h4, null, null, false, null, null, null, false, new YQ(list, z4, c6986r52, this.X, this.Y), to, 6, 254);
                    if (z4) {
                        if (c6986r52.isEmpty()) {
                            f = AT0.m(to, -803747526, R.string.settings_safety_contacts_tap_to_select, to, false);
                        } else {
                            to.b0(-803744003);
                            f = p13.f(R.plurals.settings_safety_contacts_n_selected, c6986r52.size(), new Object[]{String.valueOf(c6986r52.size())}, to);
                            to.r(false);
                        }
                        C1589Ph.a.a();
                        c9113zb1 = c9113zb12;
                        AbstractC2020Tk2.b(f, a.q(c9113zb12, 0.0f, 6, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 48, 0, 65528);
                        to = to;
                        z = false;
                    } else {
                        c9113zb1 = c9113zb12;
                    }
                    to.r(z);
                }
                AbstractC8216w03.a(to, d.f(c9113zb1, 6));
                RX2.c(new C4885ih(c6315oP0, 10), null, false, null, null, null, null, null, null, RM.e, to, 805306368, 510);
                to.r(z);
            }
            z2 = true;
            to.r(z2);
        }
        return C0589Fq2.a;
    }
}

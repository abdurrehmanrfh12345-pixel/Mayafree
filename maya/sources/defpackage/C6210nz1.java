package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: nz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6210nz1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C3299cM1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Map U;
    public final /* synthetic */ List V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6210nz1(C3299cM1 c3299cM1, boolean z, boolean z2, AS as, C0204By1 c0204By1, InterfaceC1367Nd1 interfaceC1367Nd1, Map map, List list, String str, String str2, String str3, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.O = c3299cM1;
        this.P = z;
        this.Q = z2;
        this.R = as;
        this.S = c0204By1;
        this.T = interfaceC1367Nd1;
        this.U = map;
        this.V = list;
        this.W = str;
        this.X = str2;
        this.Y = str3;
        this.Z = interfaceC1367Nd12;
        this.a0 = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Map map;
        boolean z;
        Throwable th;
        int i;
        boolean z2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C3299cM1 c3299cM1;
        TO to;
        int i2;
        C0204By1 c0204By1;
        boolean z3;
        boolean z4;
        String l;
        C3299cM1 c3299cM12;
        boolean z5;
        float f;
        float f2;
        float f3;
        Throwable th2;
        C2449Xo c2449Xo;
        C0204By1 c0204By12;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 q = a.q(FY2.e(XT2.c(XT2.b(c9113zb1)), FY2.d(0, to2, 0, 1)), 0.0f, 0.0f, 0.0f, X51.b, 7);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo2 = C7363sb1.a0;
            C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo2, to2, 0);
            int i3 = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, q);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z6 = to2.a instanceof InterfaceC1693Qh;
            if (!z6) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, JO.f, a);
            YQ2.c(to2, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO);
            }
            YQ2.c(to2, JO.d, h);
            float f4 = 16;
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_proom_chat_title, to2), a.o(c9113zb1, f4, 0.0f, 2), C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to2, 48, 1572864, 65528);
            float f5 = 10;
            AbstractC8216w03.a(to2, d.f(c9113zb1, f5));
            List list = LC.a;
            C3299cM1 c3299cM13 = this.O;
            boolean z7 = this.P;
            boolean z8 = c3299cM13 != null && (c3299cM13.b() || !z7);
            AS as = (AS) this.R;
            C0204By1 c0204By13 = this.S;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.T;
            HS2.d(new MK0(as, c0204By13, c3299cM13, interfaceC1367Nd13, 1), z8, to2, 0, 0);
            List list2 = LC.b;
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                map = this.U;
                if (!hasNext) {
                    break;
                }
                String str = (String) it.next();
                String str2 = (String) map.get(str);
                C1727Qp1 c1727Qp1 = str2 != null ? new C1727Qp1(str, str2) : null;
                if (c1727Qp1 != null) {
                    arrayList.add(c1727Qp1);
                }
            }
            to2.b0(-1857887693);
            if (z8) {
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((C1727Qp1) it2.next()).O);
                }
                AbstractC5333kT2.g(arrayList2, new P2(arrayList, as, c0204By13, c3299cM13, interfaceC1367Nd13, 12), null, to2, 8);
            }
            to2.r(false);
            InterfaceC0216Cb1 e = FY2.e(d.f(d.d(c9113zb1, 1.0f), 200), FY2.d(Reader.READ_DONE, to2, 6, 0));
            float f6 = 12;
            float f7 = 8;
            InterfaceC0216Cb1 n2 = a.n(e, f6, f7);
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C2449Xo c2449Xo3 = c2449Xo2;
            C7547tL a2 = AbstractC7047rL.a(new C2525Yh(f7, false, new C3135bi(C7363sb1.Z, 0)), c2449Xo3, to2, 6);
            int i4 = to2.P;
            InterfaceC3431ct1 n3 = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, n2);
            KO.f.getClass();
            float f8 = f7;
            C0995Jo0 c0995Jo02 = JO.b;
            if (!z6) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            float f9 = f6;
            if (to2.O) {
                to2.m(c0995Jo02);
            } else {
                to2.o0();
            }
            YQ2.c(to2, JO.f, a2);
            YQ2.c(to2, JO.e, n3);
            C6060nO c6060nO2 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to2, i4, c6060nO2);
            }
            YQ2.c(to2, JO.d, h2);
            to2.b0(293163675);
            List<NL1> list3 = this.V;
            if (list3.isEmpty()) {
                String g = p13.g(R.string.toolsui_proom_chat_empty, to2);
                z = false;
                th = null;
                i = 2;
                AbstractC5333kT2.h(g, null, to2, 0, 2);
            } else {
                z = false;
                th = null;
                i = 2;
            }
            to2.r(z);
            to2.b0(293168291);
            for (NL1 nl1 : list3) {
                String q2 = VS2.q(nl1, map);
                if (q2 == null) {
                    th2 = th;
                    c2449Xo = c2449Xo3;
                    f = f8;
                    f2 = f9;
                    c0204By12 = c0204By13;
                    f3 = f5;
                } else {
                    f = f8;
                    f2 = f9;
                    f3 = f5;
                    th2 = null;
                    c2449Xo = c2449Xo3;
                    c0204By12 = c0204By13;
                    AbstractC5333kT2.b(q2, YS2.d(nl1.e, to2), VS2.p(nl1, this.W, this.X), null, to2, 0);
                }
                f5 = f3;
                c0204By13 = c0204By12;
                f8 = f;
                th = th2;
                f9 = f2;
                c2449Xo3 = c2449Xo;
            }
            Throwable th3 = th;
            float f10 = f8;
            float f11 = f9;
            C0204By1 c0204By14 = c0204By13;
            float f12 = f5;
            to2.r(false);
            to2.r(true);
            InterfaceC0216Cb1 o = a.o(c9113zb1, f11, 0.0f, i);
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.g(f10), c2449Xo3, to2, 6);
            int i5 = to2.P;
            InterfaceC3431ct1 n4 = to2.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo03 = JO.b;
            if (!z6) {
                AbstractC7216s03.c();
                throw th3;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo03);
            } else {
                to2.o0();
            }
            C6060nO c6060nO3 = JO.f;
            YQ2.c(to2, c6060nO3, a3);
            C6060nO c6060nO4 = JO.e;
            YQ2.c(to2, c6060nO4, n4);
            C6060nO c6060nO5 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to2, i5, c6060nO5);
            }
            C6060nO c6060nO6 = JO.d;
            YQ2.c(to2, c6060nO6, h3);
            List list4 = LC.a;
            InterfaceC1367Nd1 interfaceC1367Nd14 = this.Z;
            String str3 = (String) interfaceC1367Nd14.getValue();
            if (AbstractC2396Xa2.p(str3)) {
                str3 = "x";
            }
            boolean z9 = this.Q;
            int C = AbstractC8195vw.C(LC.a(str3, c3299cM13, z9, z7));
            if (C != 5) {
                String str4 = this.Y;
                if (C != 6) {
                    if (C == 7) {
                        z2 = z9;
                        to2.b0(293253539);
                        AbstractC8082vT2.d(p13.h(R.string.toolsui_proom_chat_asked, new Object[]{str4}, to2), null, false, to2, 0, 6);
                        to2.r(false);
                    } else if (C == 8) {
                        to2.b0(293258214);
                        z2 = z9;
                        AbstractC8082vT2.d(p13.h(R.string.toolsui_proom_chat_declined, new Object[]{str4}, to2), null, false, to2, 0, 6);
                        to2.r(false);
                    } else if (C != 10) {
                        to2.b0(293274441);
                        to2.r(false);
                        z2 = z9;
                    } else {
                        to2.b0(293271494);
                        AbstractC8082vT2.d(p13.g(R.string.toolsui_plobby_chat_random_group, to2), null, false, to2, 0, 6);
                        to2.r(false);
                        interfaceC1367Nd1 = interfaceC1367Nd14;
                        interfaceC1367Nd12 = interfaceC1367Nd13;
                        z2 = z9;
                        c3299cM1 = c3299cM13;
                        to = to2;
                        i2 = 6;
                        c0204By1 = c0204By14;
                        z3 = z7;
                        z4 = true;
                    }
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                    interfaceC1367Nd12 = interfaceC1367Nd13;
                    c3299cM1 = c3299cM13;
                    to = to2;
                    i2 = 6;
                    c0204By1 = c0204By14;
                    z3 = z7;
                    z4 = true;
                } else {
                    z2 = z9;
                    to2.b0(498818018);
                    if (c3299cM13.n == 3) {
                        to2.b0(498862751);
                        interfaceC1367Nd1 = interfaceC1367Nd14;
                        interfaceC1367Nd12 = interfaceC1367Nd13;
                        c0204By1 = c0204By14;
                        z3 = z7;
                        c3299cM1 = c3299cM13;
                        AbstractC2020Tk2.b(p13.h(R.string.toolsui_proom_chat_them_ask, new Object[]{str4}, to2), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to2, 0, 1572864, 65530);
                        to = to2;
                        i2 = 6;
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f10), C7363sb1.X, to, 6);
                        int i6 = to.P;
                        InterfaceC3431ct1 n5 = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb1);
                        if (!z6) {
                            AbstractC7216s03.c();
                            throw th3;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo03);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, c6060nO3, b);
                        YQ2.c(to, c6060nO4, n5);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                            AbstractC4244g8.n(i6, to, i6, c6060nO5);
                        }
                        YQ2.c(to, c6060nO6, h4);
                        AbstractC8582xT2.f(p13.g(R.string.toolsui_proom_chat_accept, to), new C5209jz1(as, c0204By1, c3299cM1, interfaceC1367Nd12, 0), AbstractC2018Tk0.l, null, false, false, new C9169zp1(f4, f12, f4, f12), to, 1573248, 56);
                        AbstractC8582xT2.f(p13.g(R.string.toolsui_proom_chat_decline, to), new C5209jz1(as, c0204By1, c3299cM1, interfaceC1367Nd12, 1), AbstractC2018Tk0.m, null, false, false, new C9169zp1(f4, f12, f4, f12), to, 1573248, 56);
                        to.r(true);
                        to.r(false);
                        z4 = true;
                        z5 = false;
                    } else {
                        interfaceC1367Nd1 = interfaceC1367Nd14;
                        interfaceC1367Nd12 = interfaceC1367Nd13;
                        c3299cM1 = c3299cM13;
                        to = to2;
                        i2 = 6;
                        c0204By1 = c0204By14;
                        z3 = z7;
                        to.b0(500179073);
                        AbstractC8082vT2.d(p13.h(R.string.toolsui_proom_chat_request_note, new Object[]{str4}, to), null, false, to, 0, 6);
                        z4 = true;
                        AbstractC8582xT2.f(p13.g(R.string.toolsui_proom_chat_request, to), new C5209jz1(as, c0204By1, c3299cM1, interfaceC1367Nd12, 2), AbstractC2018Tk0.m, null, false, false, new C9169zp1(f4, f12, f4, f12), to, 1573248, 56);
                        z5 = false;
                        to.r(false);
                    }
                    to.r(z5);
                }
            } else {
                z2 = z9;
                interfaceC1367Nd1 = interfaceC1367Nd14;
                interfaceC1367Nd12 = interfaceC1367Nd13;
                c3299cM1 = c3299cM13;
                to = to2;
                i2 = 6;
                c0204By1 = c0204By14;
                z3 = z7;
                z4 = true;
                to.b0(293262956);
                AbstractC8082vT2.d(p13.g(R.string.toolsui_play_err_blocked, to), null, true, to, 384, 2);
                to.r(false);
            }
            to.b0(293275825);
            if (((String) interfaceC1367Nd1.getValue()).length() > 500) {
                AbstractC8082vT2.d(p13.g(R.string.toolsui_play_chat_too_long, to), null, true, to, 384, 2);
            }
            to.r(false);
            AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) interfaceC1367Nd12.getValue();
            to.b0(293281207);
            if (abstractC4701hx1 != null) {
                if ((abstractC4701hx1 instanceof C3697dx1) && TX2.b(((C3697dx1) abstractC4701hx1).a, "rate_limited")) {
                    l = AT0.m(to, -841958060, R.string.toolsui_proom_chat_rate, to, false);
                } else {
                    to.b0(-841956368);
                    l = YS2.l(abstractC4701hx1, to);
                    to.r(false);
                }
                AbstractC8082vT2.d(l, null, true, to, 384, 2);
            }
            to.r(false);
            to.r(z4);
            String str5 = (String) interfaceC1367Nd1.getValue();
            if (AbstractC2396Xa2.p(str5)) {
                c3299cM12 = c3299cM1;
                str5 = "x";
            } else {
                c3299cM12 = c3299cM1;
            }
            int a4 = LC.a(str5, c3299cM12, z2, z3);
            boolean z10 = (a4 == 7 || a4 == 8 || a4 == 9 || a4 == i2 || a4 == 11) ? false : z4;
            to.b0(-1857727676);
            if (z10) {
                InterfaceC1367Nd1 interfaceC1367Nd15 = interfaceC1367Nd1;
                String str6 = (String) AbstractC4244g8.r(c9113zb1, f10, to, interfaceC1367Nd15);
                to.b0(-1857722228);
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = new TR0(interfaceC1367Nd15, 17);
                    to.l0(Q);
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q;
                to.r(false);
                String g2 = p13.g(R.string.toolsui_proom_chat_hint, to);
                InterfaceC1367Nd1 interfaceC1367Nd16 = this.a0;
                AbstractC5333kT2.d(str6, interfaceC0543Ff0, g2, new C6468p1(as, interfaceC1367Nd15, interfaceC1367Nd16, c0204By1, c3299cM12, interfaceC1367Nd12), null, (!((Boolean) interfaceC1367Nd16.getValue()).booleanValue() && (AbstractC2396Xa2.p((String) interfaceC1367Nd15.getValue()) ^ z4) && a4 == z4) ? z4 : false, null, false, to, 48, 208);
            }
            to.r(false);
            to.r(z4);
        }
        return C0589Fq2.a;
    }
}

package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* renamed from: iG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4778iG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC0751Hf0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4778iG(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, long j) {
        super(2);
        this.O = 2;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC0543Ff0;
        this.S = interfaceC0439Ef0;
        this.P = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9113zb1 c9113zb1;
        long j;
        VF0 vf0;
        boolean z;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(-208303700);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.Q;
                    if (interfaceC0959Jf0 != null) {
                        interfaceC0959Jf0.j(to, 0);
                        AbstractC8216w03.a(to, d.p(c9113zb12, 6));
                    }
                    to.r(false);
                    AbstractC2020Tk2.a(C6655pl2.a(C7562tO2.M(15.0f, C3370ce0.W, 0.0f), this.P, C7562tO2.M(14.0f, C3370ce0.V, 0.0f).a.b, null, null, null, null, 0L, null, 0, 0L, null, null, 16777212), AbstractC1416Np2.o(-1582823026, to, new A8((C5802mM) ((InterfaceC0959Jf0) this.S), 8)), to, 48);
                    InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) this.R;
                    if (interfaceC0959Jf02 != null) {
                        AbstractC8216w03.a(to, d.p(c9113zb12, 6));
                        interfaceC0959Jf02.j(to, 0);
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    InterfaceC0216Cb1 e = FY2.e(d.h(c9113zb13, 0.0f, 380, 1), FY2.d(0, to2, 0, 1));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, e);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(interfaceC0439Ef0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a);
                    YQ2.c(to2, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    String g = p13.g(R.string.toolsui_mkt_p_phone, to2);
                    VF0 vf02 = (VF0) this.Q;
                    SG0.d(g, vf02.d, to2, 0);
                    SG0.d(p13.g(R.string.toolsui_leads_l_email, to2), vf02.e, to2, 0);
                    SG0.d(p13.g(R.string.toolsui_leads_l_needs, to2), vf02.g, to2, 0);
                    SG0.d(p13.g(R.string.toolsui_leads_l_budget, to2), vf02.h, to2, 0);
                    SG0.d(p13.g(R.string.toolsui_mkt_p_location, to2), vf02.i, to2, 0);
                    SG0.d(p13.g(R.string.toolsui_leads_l_urgency, to2), vf02.j, to2, 0);
                    SG0.d(p13.g(R.string.toolsui_leads_l_source, to2), vf02.f, to2, 0);
                    String g2 = p13.g(R.string.toolsui_leads_l_added, to2);
                    SimpleDateFormat simpleDateFormat = SG0.b;
                    SG0.d(g2, simpleDateFormat.format(new Date(vf02.m)), to2, 0);
                    to2.b0(-1139425021);
                    long j2 = vf02.p;
                    long j3 = this.P;
                    if (j2 > 0) {
                        String g3 = p13.g(R.string.toolsui_leads_l_next, to2);
                        to2.b0(-1139420288);
                        String g4 = j2 <= j3 ? p13.g(R.string.toolsui_leads_due_now, to2) : AbstractC3830eU.i(j2, simpleDateFormat);
                        to2.r(false);
                        SG0.d(g3, g4, to2, 0);
                    }
                    to2.r(false);
                    to2.b0(-1139414228);
                    List list = vf02.l;
                    if (!list.isEmpty()) {
                        String g5 = p13.g(R.string.toolsui_leads_notes, to2);
                        C6655pl2 B = C1779Rc1.B();
                        C1589Ph.a.a();
                        j = j3;
                        vf0 = vf02;
                        AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to2, 0, 0, 65530);
                        to2.b0(-1139407670);
                        for (WF0 wf0 : SK.f0(SK.m0(8, list))) {
                            StringBuilder i2 = AbstractC1815Rl1.i(SG0.b.format(new Date(wf0.a)), " — ");
                            i2.append(wf0.b);
                            String sb = i2.toString();
                            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(sb, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                        }
                        z = false;
                        to2.r(false);
                        c9113zb1 = c9113zb13;
                        AbstractC8216w03.a(to2, d.f(c9113zb1, X51.b));
                    } else {
                        c9113zb1 = c9113zb13;
                        j = j3;
                        vf0 = vf02;
                        z = false;
                    }
                    to2.r(z);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                    String str = (String) interfaceC1367Nd1.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to2);
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    to2.b0(-1139397538);
                    boolean g6 = to2.g(interfaceC1367Nd1);
                    Object Q = to2.Q();
                    if (g6 || Q == OO.a) {
                        Q = new E80(interfaceC1367Nd1, 16);
                        to2.l0(Q);
                    }
                    to2.r(z);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q, d, false, false, null, AbstractC5306kN.j, null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, o, to2, 1573248, 0, 0, 2097080);
                    to2.b0(-1139390555);
                    if (!AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue())) {
                        RX2.c(new FG0((A1) ((InterfaceC0543Ff0) this.S), vf0, j, interfaceC1367Nd1), null, false, null, null, null, null, null, null, AbstractC5306kN.k, to2, 805306368, 510);
                    }
                    to2.r(false);
                    to2.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    to3.b0(-1952676472);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.Q;
                    boolean g7 = to3.g(interfaceC1367Nd12);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.R;
                    boolean g8 = g7 | to3.g(interfaceC0543Ff0);
                    InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) this.S;
                    boolean g9 = g8 | to3.g(interfaceC0439Ef02);
                    Object Q2 = to3.Q();
                    if (g9 || Q2 == OO.a) {
                        Q2 = new HK0(interfaceC0543Ff0, interfaceC0439Ef02, interfaceC1367Nd12);
                        to3.l0(Q2);
                    }
                    to3.r(false);
                    RX2.c((InterfaceC0439Ef0) Q2, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(-1162271547, to3, new F0(3, this.P)), to3, 805306368, 510);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4778iG(Object obj, long j, Object obj2, InterfaceC0751Hf0 interfaceC0751Hf0, int i) {
        super(2);
        this.O = i;
        this.Q = obj;
        this.P = j;
        this.R = obj2;
        this.S = interfaceC0751Hf0;
    }
}

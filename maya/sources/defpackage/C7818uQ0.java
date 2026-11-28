package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* renamed from: uQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7818uQ0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 2;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7818uQ0(AS as, QP0 qp0, IQ0 iq0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(2);
        this.U = iq0;
        this.R = as;
        this.V = qp0;
        this.P = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Q = interfaceC1367Nd14;
        this.S = interfaceC1367Nd15;
        this.T = interfaceC1367Nd16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x0785, code lost:
    
        if (defpackage.TX2.b(r0.Q(), java.lang.Integer.valueOf(r12)) == false) goto L142;
     */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object obj3;
        boolean z;
        Iterator it;
        boolean z2;
        boolean z3;
        Object obj4;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        int i;
        C0589Fq2 c0589Fq2;
        Object obj5;
        Object obj6;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0767Hj0 c0767Hj0 = OO.a;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        Object obj7 = this.X;
        Object obj8 = this.W;
        Object obj9 = this.T;
        InterfaceC7329sT interfaceC7329sT = this.R;
        Object obj10 = this.V;
        Object obj11 = this.S;
        Object obj12 = this.U;
        switch (this.O) {
            case 0:
                ((IQ0) obj12).c((String) obj, (String) obj2, "");
                KX2.d(interfaceC7329sT, null, 0, new C7568tQ0((QP0) obj10, this.P, (InterfaceC1367Nd1) ((J92) obj8), (InterfaceC1367Nd1) ((J92) obj7), this.Q, (InterfaceC1367Nd1) obj11, (InterfaceC1367Nd1) obj9, null), 3);
                return c0589Fq22;
            case 1:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    InterfaceC0216Cb1 e = FY2.e(d.h(c9113zb1, 0.0f, 440, 1), FY2.d(0, to, 0, 1));
                    C3841eW2 c3841eW2 = AbstractC3385ci.c;
                    C2449Xo c2449Xo = C7363sb1.a0;
                    C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
                    int i2 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z4 = to.a instanceof InterfaceC1693Qh;
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, a);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    C8105vZ1 c8105vZ1 = (C8105vZ1) obj12;
                    String X = AbstractC1564Pa2.X("https://", c8105vZ1.b);
                    long j = K03.e().k;
                    C1779Rc1 c1779Rc1 = C1779Rc1.T;
                    AbstractC2020Tk2.b(X, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
                    float f = 8;
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                    InterfaceC7355sZ1 interfaceC7355sZ1 = (InterfaceC7355sZ1) interfaceC1367Nd14.getValue();
                    if (TX2.b(interfaceC7355sZ1, C6606pZ1.a)) {
                        to.b0(-1445145864);
                        AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_loading, to), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                        to.r(false);
                    } else if (interfaceC7355sZ1 instanceof C6356oZ1) {
                        to.b0(-1849672339);
                        AbstractC2020Tk2.b(((C6356oZ1) interfaceC7355sZ1).a, null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                        AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                        to.b0(-1445133837);
                        Object Q = to.Q();
                        Object obj13 = Q;
                        if (Q == c0767Hj0) {
                            C4635hh c4635hh = new C4635hh(26, (C2663Zp1) obj10);
                            to.l0(c4635hh);
                            obj13 = c4635hh;
                        }
                        to.r(false);
                        AbstractC6028nG.g((InterfaceC0439Ef0) obj13, null, false, null, null, null, null, null, null, WN.w, to, 805306374, 510);
                        to.r(false);
                    } else if (interfaceC7355sZ1 instanceof C6856qZ1) {
                        to.b0(-1445128217);
                        AbstractC2020Tk2.b(((C6856qZ1) interfaceC7355sZ1).a, null, K03.e().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                        to.r(false);
                    } else {
                        boolean z5 = interfaceC7355sZ1 instanceof C6106nZ1;
                        InterfaceC1367Nd1 interfaceC1367Nd15 = this.Q;
                        Context context = (Context) obj8;
                        if (z5) {
                            to.b0(-1849110681);
                            C6106nZ1 c6106nZ1 = (C6106nZ1) interfaceC7355sZ1;
                            if (c6106nZ1.a.isEmpty()) {
                                to.b0(-1849128568);
                                AbstractC2020Tk2.b("Nobody has saved anything on this site yet. Entries appear here when a visitor fills in a form or the page saves a score.", null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 6, 0, 65530);
                                to.r(false);
                                z2 = false;
                            } else {
                                to.b0(-1848917241);
                                C6534pH1 c6534pH1 = CZ1.a;
                                String g = CZ1.g(c6106nZ1.b);
                                long j2 = c6106nZ1.c;
                                String s = j2 > 0 ? AbstractC5894mj.s(" of ", CZ1.g(j2)) : "";
                                List list = c6106nZ1.a;
                                Iterator it2 = list.iterator();
                                int i3 = 0;
                                while (it2.hasNext()) {
                                    i3 += ((C5856mZ1) it2.next()).b;
                                }
                                AbstractC2020Tk2.b(AbstractC2628Zg2.l(g, s, " used · ", CZ1.c(i3)), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                                AbstractC8216w03.a(to, d.f(c9113zb1, 6));
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    C5856mZ1 c5856mZ1 = (C5856mZ1) it3.next();
                                    C2553Yo c2553Yo = C7363sb1.Y;
                                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                                    to.b0(1201582066);
                                    boolean g2 = to.g(c5856mZ1);
                                    Object Q2 = to.Q();
                                    if (g2 || Q2 == c0767Hj0) {
                                        z3 = false;
                                        VZ1 vz1 = new VZ1(false ? 1 : 0, c5856mZ1, interfaceC1367Nd15);
                                        to.l0(vz1);
                                        obj4 = vz1;
                                    } else {
                                        z3 = false;
                                        obj4 = Q2;
                                    }
                                    to.r(z3);
                                    InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.e(d, false, null, null, (InterfaceC0439Ef0) obj4, 7), 0.0f, f, 1);
                                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                                    int i4 = to.P;
                                    InterfaceC3431ct1 n2 = to.n();
                                    InterfaceC0216Cb1 h2 = CP0.h(to, o);
                                    KO.f.getClass();
                                    Iterator it4 = it3;
                                    C0995Jo0 c0995Jo02 = JO.b;
                                    if (!z4) {
                                        AbstractC7216s03.c();
                                        throw null;
                                    }
                                    to.f0();
                                    if (to.O) {
                                        to.m(c0995Jo02);
                                    } else {
                                        to.o0();
                                    }
                                    C6060nO c6060nO2 = JO.f;
                                    YQ2.c(to, c6060nO2, b);
                                    C6060nO c6060nO3 = JO.e;
                                    YQ2.c(to, c6060nO3, n2);
                                    C6060nO c6060nO4 = JO.g;
                                    C0767Hj0 c0767Hj02 = c0767Hj0;
                                    if (!to.O) {
                                        interfaceC1367Nd12 = interfaceC1367Nd15;
                                        break;
                                    } else {
                                        interfaceC1367Nd12 = interfaceC1367Nd15;
                                    }
                                    AbstractC4244g8.n(i4, to, i4, c6060nO4);
                                    C6060nO c6060nO5 = JO.d;
                                    YQ2.c(to, c6060nO5, h2);
                                    if (1.0f <= 0.0d) {
                                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                                    }
                                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
                                    int i5 = to.P;
                                    C2449Xo c2449Xo2 = c2449Xo;
                                    InterfaceC3431ct1 n3 = to.n();
                                    InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
                                    if (!z4) {
                                        AbstractC7216s03.c();
                                        throw null;
                                    }
                                    to.f0();
                                    boolean z6 = z4;
                                    if (to.O) {
                                        to.m(c0995Jo02);
                                    } else {
                                        to.o0();
                                    }
                                    YQ2.c(to, c6060nO2, a2);
                                    YQ2.c(to, c6060nO3, n3);
                                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                                        AbstractC4244g8.n(i5, to, i5, c6060nO4);
                                    }
                                    YQ2.c(to, c6060nO5, h3);
                                    String str = c5856mZ1.a;
                                    C1589Ph c1589Ph = C1589Ph.a;
                                    c1589Ph.a();
                                    AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                                    int i6 = c5856mZ1.b;
                                    String g3 = AbstractC8320wQ2.g(context, R.plurals.toolsui_sites_entries, i6, String.valueOf(i6));
                                    C6534pH1 c6534pH12 = CZ1.a;
                                    String g4 = CZ1.g(c5856mZ1.c);
                                    to.b0(-907262505);
                                    long j3 = c5856mZ1.d;
                                    String s2 = j3 > 0 ? AbstractC5894mj.s(" · ", p13.h(R.string.toolsui_sites_last_ago, new Object[]{AbstractC2961b03.e(j3, context)}, to)) : "";
                                    to.r(false);
                                    c1589Ph.a();
                                    AbstractC2020Tk2.b(g3 + " · " + g4 + s2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                                    to.b0(-907252592);
                                    if (c5856mZ1.e) {
                                        c1589Ph.a();
                                        AbstractC2020Tk2.b("Only you can read this one. Contact forms save here.", null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 6, 0, 65530);
                                    }
                                    to.r(false);
                                    to.r(true);
                                    AbstractC8216w03.a(to, d.l(c9113zb1, f));
                                    String g5 = p13.g(R.string.toolsui_sites_view, to);
                                    c1589Ph.a();
                                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                                    to.r(true);
                                    it3 = it4;
                                    c2449Xo = c2449Xo2;
                                    c0767Hj0 = c0767Hj02;
                                    interfaceC1367Nd15 = interfaceC1367Nd12;
                                    z4 = z6;
                                }
                                z2 = false;
                                to.r(false);
                            }
                            to.r(z2);
                        } else if (interfaceC7355sZ1 instanceof C7105rZ1) {
                            to.b0(-1846751116);
                            to.b0(-1445048277);
                            C5856mZ1 c5856mZ12 = (C5856mZ1) interfaceC1367Nd15.getValue();
                            if (c5856mZ12 != null && c5856mZ12.e) {
                                AbstractC2020Tk2.b("Only you can read this one. Contact forms save here.", null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 6, 0, 65530);
                                AbstractC8216w03.a(to, d.f(c9113zb1, 6));
                            }
                            to.r(false);
                            C7105rZ1 c7105rZ1 = (C7105rZ1) interfaceC7355sZ1;
                            if (c7105rZ1.b.isEmpty()) {
                                to.b0(-1846553553);
                                AbstractC2020Tk2.b("This collection is empty.", null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 6, 0, 65530);
                                to.r(false);
                                z = false;
                            } else {
                                to.b0(-1846322231);
                                AbstractC2020Tk2.b(p13.g(R.string.toolsui_sites_newest_first, to), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
                                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                                to.b0(-1445023856);
                                for (Iterator it5 = c7105rZ1.b.iterator(); it5.hasNext(); it5 = it) {
                                    C7855uZ1 c7855uZ1 = (C7855uZ1) it5.next();
                                    to.b0(-1445022629);
                                    long j4 = c7855uZ1.b;
                                    if (j4 > 0) {
                                        it = it5;
                                        String i7 = AbstractC3830eU.i(j4, new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.ENGLISH));
                                        C1589Ph.a.a();
                                        AbstractC2020Tk2.b(i7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
                                    } else {
                                        it = it5;
                                    }
                                    to.r(false);
                                    to.b0(-1445015517);
                                    for (String str2 : c7855uZ1.c) {
                                        C1589Ph.a.a();
                                        AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                                    }
                                    to.r(false);
                                    AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                                }
                                to.r(false);
                                to.b0(-1445005009);
                                if (c7105rZ1.c.length() > 0) {
                                    InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj11;
                                    AbstractC6028nG.g(new C4316gQ((AS) interfaceC7329sT, interfaceC1367Nd16, context, (KZ1) obj7, c8105vZ1, (C7105rZ1) interfaceC7355sZ1, interfaceC1367Nd14, 13), null, !((Boolean) interfaceC1367Nd16.getValue()).booleanValue(), null, null, null, null, null, null, AbstractC1416Np2.o(300699964, to, new C1689Qg(interfaceC1367Nd16, 19)), to, 805306368, 506);
                                    AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                                }
                                Object k = AbstractC2628Zg2.k(-1444948354, to, false);
                                if (k == c0767Hj0) {
                                    interfaceC1367Nd1 = interfaceC1367Nd15;
                                    C3131bh c3131bh = new C3131bh(interfaceC1367Nd1, (InterfaceC1367Nd1) obj9, 12);
                                    to.l0(c3131bh);
                                    obj3 = c3131bh;
                                } else {
                                    interfaceC1367Nd1 = interfaceC1367Nd15;
                                    obj3 = k;
                                }
                                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj3;
                                to.r(false);
                                AbstractC6028nG.g(interfaceC0439Ef0, null, ((C5856mZ1) interfaceC1367Nd1.getValue()) != null, null, null, null, null, null, null, WN.x, to, 805306374, 506);
                                z = false;
                                to.r(false);
                            }
                            to.r(z);
                        } else {
                            to.b0(-1843466821);
                            to.r(false);
                        }
                    }
                    to.r(true);
                }
                return c0589Fq22;
            case 2:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd17 = this.P;
                    C3155bn c3155bn = new C3155bn((AS) interfaceC7329sT, interfaceC1367Nd17, (Context) obj12, (KZ1) obj10, (JK) obj11, (C8105vZ1) obj9, (InterfaceC0439Ef0) obj8, this.Q, (C2663Zp1) obj7);
                    boolean z7 = !((Boolean) interfaceC1367Nd17.getValue()).booleanValue();
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(c3155bn, null, z7, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to2, 14), null, null, null, null, AbstractC1416Np2.o(2052204786, to2, new C1689Qg(interfaceC1367Nd13, 21)), to2, 805306368, 490);
                }
                return c0589Fq22;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                    return c0589Fq22;
                }
                C6986r52 c6986r52 = (C6986r52) obj12;
                boolean isEmpty = c6986r52.isEmpty();
                InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) obj11;
                InterfaceC1367Nd1 interfaceC1367Nd19 = this.Q;
                if (isEmpty) {
                    to3.b0(473130630);
                    String g6 = p13.g(R.string.settings_safety_sos_none, to3);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                    to3.r(false);
                    c0589Fq2 = c0589Fq22;
                    obj5 = obj7;
                    obj6 = obj8;
                } else {
                    to3.b0(473367315);
                    String valueOf = String.valueOf(c6986r52.size());
                    if (c6986r52.isEmpty()) {
                        i = 0;
                    } else {
                        ListIterator listIterator = c6986r52.listIterator();
                        i = 0;
                        while (true) {
                            C7910un0 c7910un0 = (C7910un0) listIterator;
                            if (c7910un0.hasNext()) {
                                if (((V90) c7910un0.next()).e && (i = i + 1) < 0) {
                                    TK.r();
                                    throw null;
                                }
                            }
                        }
                    }
                    String h4 = p13.h(R.string.settings_safety_sos_summary, new Object[]{valueOf, String.valueOf(i)}, to3);
                    C1589Ph.a.a();
                    c0589Fq2 = c0589Fq22;
                    obj5 = obj7;
                    obj6 = obj8;
                    AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                    AbstractC8216w03.a(to3, d.f(c9113zb1, 8));
                    List<V90> l0 = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue() ? c6986r52 : SK.l0(c6986r52, 20);
                    to3.b0(1816409077);
                    for (V90 v90 : l0) {
                        to3.b0(1652004102);
                        boolean g7 = to3.g(v90);
                        Object Q3 = to3.Q();
                        if (g7 || Q3 == c0767Hj0) {
                            Q3 = new C5241k62(v90, interfaceC1367Nd19, interfaceC1367Nd18, 1, false);
                            to3.l0(Q3);
                        }
                        to3.r(false);
                        AbstractC7966v03.f(v90, (InterfaceC0439Ef0) Q3, new C6614pb1((AS) interfaceC7329sT, (C3354ca0) obj10, v90, c6986r52, 13), to3, 0);
                        AbstractC8216w03.a(to3, d.f(c9113zb1, 6));
                    }
                    to3.r(false);
                    if (c6986r52.size() > 20) {
                        to3.b0(1816426489);
                        Object Q4 = to3.Q();
                        Object obj14 = Q4;
                        if (Q4 == c0767Hj0) {
                            C6348oX1 c6348oX1 = new C6348oX1(interfaceC1367Nd13, 19);
                            to3.l0(c6348oX1);
                            obj14 = c6348oX1;
                        }
                        to3.r(false);
                        RX2.c((InterfaceC0439Ef0) obj14, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(1867925801, to3, new C3726e4(25, c6986r52, interfaceC1367Nd13)), to3, 805306374, 510);
                    }
                    to3.r(false);
                }
                InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) obj9;
                String str3 = (String) interfaceC1367Nd110.getValue();
                to3.b0(1816438958);
                if (str3 != null) {
                    AbstractC8216w03.a(to3, d.f(c9113zb1, 8));
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                }
                to3.r(false);
                AbstractC8216w03.a(to3, d.f(c9113zb1, 8));
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to3, 48);
                int i8 = to3.P;
                InterfaceC3431ct1 n4 = to3.n();
                InterfaceC0216Cb1 h5 = CP0.h(to3, c9113zb1);
                KO.f.getClass();
                C0995Jo0 c0995Jo03 = JO.b;
                if (!(to3.a instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to3.f0();
                if (to3.O) {
                    to3.m(c0995Jo03);
                } else {
                    to3.o0();
                }
                YQ2.c(to3, JO.f, b2);
                YQ2.c(to3, JO.e, n4);
                C6060nO c6060nO6 = JO.g;
                if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to3, i8, c6060nO6);
                }
                YQ2.c(to3, JO.d, h5);
                to3.b0(1652044481);
                Object Q5 = to3.Q();
                InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) obj6;
                Object obj15 = Q5;
                if (Q5 == c0767Hj0) {
                    C2579Yu1 c2579Yu1 = new C2579Yu1(interfaceC1367Nd19, interfaceC1367Nd111, interfaceC1367Nd110, (InterfaceC1367Nd1) obj5, 1);
                    to3.l0(c2579Yu1);
                    obj15 = c2579Yu1;
                }
                to3.r(false);
                RX2.c((InterfaceC0439Ef0) obj15, null, false, null, null, null, null, null, null, AbstractC2804aO.a, to3, 805306374, 510);
                to3.b0(1652055333);
                Object Q6 = to3.Q();
                Object obj16 = Q6;
                if (Q6 == c0767Hj0) {
                    C2579Yu1 c2579Yu12 = new C2579Yu1(interfaceC1367Nd19, interfaceC1367Nd111, interfaceC1367Nd110, interfaceC1367Nd18, 2);
                    to3.l0(c2579Yu12);
                    obj16 = c2579Yu12;
                }
                to3.r(false);
                RX2.c((InterfaceC0439Ef0) obj16, null, false, null, null, null, null, null, null, AbstractC2804aO.b, to3, 805306374, 510);
                to3.r(true);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7818uQ0(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, KZ1 kz1, JK jk, C8105vZ1 c8105vZ1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1) {
        super(2);
        this.R = as;
        this.P = interfaceC1367Nd1;
        this.U = context;
        this.V = kz1;
        this.S = jk;
        this.T = c8105vZ1;
        this.W = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd12;
        this.X = c2663Zp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7818uQ0(C8105vZ1 c8105vZ1, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd13, KZ1 kz1, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(2);
        this.U = c8105vZ1;
        this.P = interfaceC1367Nd1;
        this.V = c2663Zp1;
        this.Q = interfaceC1367Nd12;
        this.W = context;
        this.R = as;
        this.S = interfaceC1367Nd13;
        this.X = kz1;
        this.T = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7818uQ0(C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, AS as, C3354ca0 c3354ca0, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(2);
        this.U = c6986r52;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.R = as;
        this.V = c3354ca0;
        this.T = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
    }
}

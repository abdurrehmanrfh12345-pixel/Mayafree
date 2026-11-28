package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import androidx.compose.material3.a;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7217s1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7217s1(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, Object obj, Object obj2, Object obj3) {
        super(3);
        this.O = i;
        this.R = obj;
        this.U = obj2;
        this.V = interfaceC1367Nd1;
        this.P = interfaceC1367Nd12;
        this.Q = obj3;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0251, code lost:
    
        if (defpackage.TX2.b(r15.Q(), java.lang.Integer.valueOf(r12)) == false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c(Object obj, Object obj2, Object obj3) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C6060nO c6060nO;
        String valueOf;
        C0995Jo0 c0995Jo0;
        C6060nO c6060nO2;
        Object obj4 = this.R;
        Object obj5 = this.T;
        Object obj6 = this.S;
        Object obj7 = this.P;
        Object obj8 = this.V;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_new_title, to), null, false, true, AbstractC0547Fg0.l, null, to, 27648, 38);
            AbstractC5833mT2.g(p13.g(R.string.toolsui_chess_colour, to), null, 0L, to, 0);
            to.b0(587156860);
            List m = TK.m(Integer.valueOf(R.string.toolsui_chess_colour_white), Integer.valueOf(R.string.toolsui_chess_colour_black), Integer.valueOf(R.string.toolsui_chess_colour_random));
            ArrayList arrayList = new ArrayList(UK.t(m, 10));
            Iterator it = m.iterator();
            while (it.hasNext()) {
                arrayList.add(new C3649dl0(p13.g(((Number) it.next()).intValue(), to), null));
            }
            to.r(false);
            C2663Zp1 c2663Zp1 = (C2663Zp1) obj8;
            int h = c2663Zp1.h();
            to.b0(587160039);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = new C6136nh(5, c2663Zp1);
                to.l0(Q);
            }
            to.r(false);
            AbstractC5833mT2.c(arrayList, h, (InterfaceC0543Ff0) Q, null, null, to, 392, 24);
            AbstractC5833mT2.g(p13.g(R.string.toolsui_chess_level, to), null, 0L, to, 0);
            to.b0(587171879);
            Object Q2 = to.Q();
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj7;
            if (Q2 == c0767Hj0) {
                Q2 = new HA(interfaceC1367Nd12, 19);
                to.l0(Q2);
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q2;
            to.r(false);
            C1914Sk0 c1914Sk0 = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? AbstractC2018Tk0.o : AbstractC2018Tk0.p;
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 h2 = d.h(c9113zb1, AbstractC0443Eg0.f1, 0.0f, 2);
            Boolean bool = (Boolean) interfaceC1367Nd12.getValue();
            bool.getClass();
            float f = 18;
            float f2 = 6;
            AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk0, h2, false, false, bool, null, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(-295029613, to, new I4((C5770mE) this.Q, 6)), to, 113271174, 72);
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj6;
            float floatValue = ((Number) interfaceC1367Nd13.getValue()).floatValue();
            ZG zg = new ZG(200.0f, 2000.0f);
            W02 w02 = W02.a;
            long j = C0651Gg0.q;
            R02 c = W02.c(j, j, C0651Gg0.r, C0651Gg0.c, C0651Gg0.h, to, 992);
            InterfaceC0216Cb1 a = AbstractC6829qS2.a(c9113zb1, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? 0.5f : 1.0f);
            to.b0(587190322);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                interfaceC1367Nd1 = interfaceC1367Nd12;
                Q3 = new C5726m3(interfaceC1367Nd13, interfaceC1367Nd1, 3);
                to.l0(Q3);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd14 = interfaceC1367Nd1;
            AbstractC3466d12.a(floatValue, (InterfaceC0543Ff0) Q3, a, false, zg, 17, null, c, null, to, 196656, 328);
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C2553Yo c2553Yo = C7363sb1.Y;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            C6060nO c6060nO3 = JO.f;
            YQ2.c(to, c6060nO3, b);
            C6060nO c6060nO4 = JO.e;
            YQ2.c(to, c6060nO4, n);
            C6060nO c6060nO5 = JO.g;
            if (to.O) {
                c6060nO = c6060nO3;
            } else {
                c6060nO = c6060nO3;
            }
            AbstractC4244g8.n(i, to, i, c6060nO5);
            C6060nO c6060nO6 = JO.d;
            YQ2.c(to, c6060nO6, h3);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.M;
            long j2 = C0651Gg0.j;
            C6060nO c6060nO7 = c6060nO;
            AbstractC2020Tk2.b("200", null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65530);
            if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                valueOf = "";
            } else {
                List list = F40.k;
                valueOf = String.valueOf(PO2.a((int) ((Number) interfaceC1367Nd13.getValue()).floatValue()));
            }
            String str = valueOf;
            C6655pl2 c6655pl22 = AbstractC0547Fg0.t;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, c6655pl22, to, 0, 1572864, 65016);
            AbstractC2020Tk2.b("2000", null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65530);
            to.r(true);
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, d2);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                c0995Jo0 = c0995Jo02;
                to.m(c0995Jo0);
            } else {
                c0995Jo0 = c0995Jo02;
                to.o0();
            }
            YQ2.c(to, c6060nO7, b2);
            YQ2.c(to, c6060nO4, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                c6060nO2 = c6060nO5;
                AbstractC4244g8.n(i2, to, i2, c6060nO2);
            } else {
                c6060nO2 = c6060nO5;
            }
            YQ2.c(to, c6060nO6, h4);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO7, a2);
            YQ2.c(to, c6060nO4, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO2);
            }
            YQ2.c(to, c6060nO6, h5);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_chess_coach, to), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.Z, to, 0, 1572864, 65530);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_chess_coach_hint, to), null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, 10));
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj5;
            boolean booleanValue = ((Boolean) interfaceC1367Nd15.getValue()).booleanValue();
            to.b0(-221204411);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = new C6975r3(interfaceC1367Nd15, 18);
                to.l0(Q4);
            }
            to.r(false);
            a.a(booleanValue, (InterfaceC0543Ff0) Q4, null, null, false, AbstractC8082vT2.o(to), null, to, 48, 92);
            to.r(true);
            String g = p13.g(R.string.toolsui_chess_start, to);
            to.b0(587244275);
            boolean g2 = to.g((InterfaceC1167Lf0) obj4);
            Object Q5 = to.Q();
            if (g2 || Q5 == c0767Hj0) {
                Q5 = new C1461Ob((InterfaceC1167Lf0) obj4, (C2663Zp1) obj8, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj5, 3);
                to.l0(Q5);
            }
            to.r(false);
            AbstractC5833mT2.q(g, (InterfaceC0439Ef0) Q5, null, null, false, to, 0, 28);
            AbstractC5833mT2.r(p13.g(R.string.toolsui_chess_cancel, to), (InterfaceC0439Ef0) this.U, null, null, null, false, to, 0, 60);
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x025f  */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object e(Object obj, Object obj2, Object obj3) {
        TO to;
        float f;
        boolean z;
        C4882ig0 c4882ig0;
        C9113zb1 c9113zb1;
        int i;
        boolean z2;
        String m;
        long j;
        C9113zb1 c9113zb12;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            String h = p13.h(R.string.settings_safety_ffeat_gallery_intro, new Object[]{"1500"}, to2);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
            C9113zb1 c9113zb13 = C9113zb1.b;
            float f2 = 10;
            AbstractC8216w03.a(to2, d.f(c9113zb13, f2));
            boolean booleanValue = ((Boolean) ((InterfaceC1367Nd1) this.P).getValue()).booleanValue();
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.S;
            if (booleanValue) {
                to = to2;
                f = f2;
                J92 j92 = (J92) this.U;
                if (((InterfaceC5633lg0) j92.getValue()) instanceof C5383kg0) {
                    to.b0(-474704117);
                    C5383kg0 c5383kg0 = (C5383kg0) ((InterfaceC5633lg0) j92.getValue());
                    String h2 = p13.h(R.string.settings_safety_ffeat_gallery_checking, new Object[]{String.valueOf(c5383kg0.a), String.valueOf(c5383kg0.b)}, to);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                    c9113zb13 = c9113zb13;
                    AbstractC8216w03.a(to, d.f(c9113zb13, 4));
                    to.b0(-985132547);
                    boolean g = to.g(c5383kg0);
                    Object Q = to.Q();
                    if (g || Q == OO.a) {
                        z2 = false;
                        Q = new R70(c5383kg0, 0);
                        to.l0(Q);
                    } else {
                        z2 = false;
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                    to.r(z2);
                    InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
                    c1589Ph.a();
                    AbstractC7517tD1.b(interfaceC0439Ef0, d, C1589Ph.c().k, 0L, 0, 0.0f, null, to, 48, 120);
                    RX2.c(C3309cP.j0, null, false, null, null, null, null, null, null, ZM.d, to, 805306374, 510);
                    to.r(false);
                } else {
                    to.b0(-473962845);
                    C2663Zp1 c2663Zp1 = (C2663Zp1) this.V;
                    if (c2663Zp1.h() > 0 && (!((List) interfaceC1367Nd1.getValue()).isEmpty())) {
                        z = true;
                        C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                        c1589Ph.a();
                        C1325Mt a = AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14);
                        AbstractC6028nG.c(new E0((Context) this.R, 21), d.d(c9113zb13, 1.0f), z, AbstractC6304oM1.b(14), a, null, null, null, null, AbstractC1416Np2.o(1910120310, to, new C4384gh(2, c2663Zp1)), to, 805306416, 480);
                        InterfaceC5633lg0 interfaceC5633lg0 = (InterfaceC5633lg0) j92.getValue();
                        c4882ig0 = !(interfaceC5633lg0 instanceof C4882ig0) ? (C4882ig0) interfaceC5633lg0 : null;
                        if (c4882ig0 != null) {
                            c9113zb1 = c9113zb13;
                        } else {
                            String g2 = p13.g(OR2.h(c4882ig0.a), to);
                            C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            c1589Ph.a();
                            c9113zb1 = c9113zb13;
                            AbstractC2020Tk2.b(g2, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65530);
                        }
                        i = 0;
                        to.r(false);
                        ?? r4 = 1;
                        if (!((List) interfaceC1367Nd1.getValue()).isEmpty()) {
                            Throwable th = null;
                            AbstractC5106jZ2.g(null, to, i);
                            for (C1727Qp1 c1727Qp1 : (List) interfaceC1367Nd1.getValue()) {
                                C8610xa2 c8610xa2 = (C8610xa2) c1727Qp1.N;
                                int intValue = ((Number) c1727Qp1.O).intValue();
                                C9113zb1 c9113zb14 = c9113zb1;
                                InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.e(LZ2.f(d.d(c9113zb14, 1.0f), AbstractC6304oM1.b(f)), intValue > 0 ? r4 : false, null, null, new D1(28, (InterfaceC0543Ff0) this.Q, c8610xa2), 6), 0.0f, 8, r4);
                                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                                int i2 = to.P;
                                InterfaceC3431ct1 n = to.n();
                                InterfaceC0216Cb1 h3 = CP0.h(to, o);
                                KO.f.getClass();
                                C0995Jo0 c0995Jo0 = JO.b;
                                if (!(to.a instanceof InterfaceC1693Qh)) {
                                    Throwable th2 = th;
                                    AbstractC7216s03.c();
                                    throw th2;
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
                                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                                    AbstractC4244g8.n(i2, to, i2, c6060nO);
                                }
                                YQ2.c(to, JO.d, h3);
                                String str = c8610xa2.b;
                                C6655pl2 I4 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                                C1589Ph c1589Ph2 = C1589Ph.a;
                                c1589Ph2.a();
                                long j2 = C1589Ph.c().p;
                                if (1.0f <= 0.0d) {
                                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                                }
                                Throwable th3 = th;
                                AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), r4), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to, 0, 0, 65528);
                                if (intValue > 0) {
                                    to.b0(-1866955656);
                                    m = p13.f(R.plurals.settings_safety_ffeat_gallery_count, intValue, new Object[]{String.valueOf(intValue)}, to);
                                    to.r(false);
                                } else {
                                    m = AT0.m(to, -1866952029, R.string.settings_safety_ffeat_gallery_none_yet, to, false);
                                }
                                C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                                if (intValue > 0) {
                                    c1589Ph2.a();
                                    j = C1589Ph.c().k;
                                } else {
                                    c1589Ph2.a();
                                    j = C1589Ph.c().q;
                                }
                                AbstractC2020Tk2.b(m, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to, 0, 0, 65530);
                                to.b0(-1866940856);
                                if (intValue > 0) {
                                    C1854Rv0 w = M03.w();
                                    c1589Ph2.a();
                                    c9113zb12 = c9113zb14;
                                    AbstractC0699Gs0.a(w, null, d.l(c9113zb12, 16), C1589Ph.c().k, to, 432, 0);
                                } else {
                                    c9113zb12 = c9113zb14;
                                }
                                to.r(false);
                                to.r(true);
                                r4 = 1;
                                c9113zb1 = c9113zb12;
                                th = th3;
                            }
                        }
                    }
                    z = false;
                    C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                    c1589Ph.a();
                    C1325Mt a2 = AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14);
                    AbstractC6028nG.c(new E0((Context) this.R, 21), d.d(c9113zb13, 1.0f), z, AbstractC6304oM1.b(14), a2, null, null, null, null, AbstractC1416Np2.o(1910120310, to, new C4384gh(2, c2663Zp1)), to, 805306416, 480);
                    InterfaceC5633lg0 interfaceC5633lg02 = (InterfaceC5633lg0) j92.getValue();
                    if (!(interfaceC5633lg02 instanceof C4882ig0)) {
                    }
                    if (c4882ig0 != null) {
                    }
                    i = 0;
                    to.r(false);
                    ?? r42 = 1;
                    if (!((List) interfaceC1367Nd1.getValue()).isEmpty()) {
                    }
                }
            } else {
                to2.b0(-475073978);
                C9169zp1 c9169zp13 = AbstractC1429Nt.a;
                c1589Ph.a();
                to = to2;
                f = f2;
                AbstractC6028nG.c(new C4885ih((C6315oP0) this.T, 12), d.d(c9113zb13, 1.0f), false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to2, 14), null, null, null, null, ZM.c, to2, 805306416, 492);
                to.r(false);
            }
            c9113zb1 = c9113zb13;
            i = 0;
            ?? r422 = 1;
            if (!((List) interfaceC1367Nd1.getValue()).isEmpty()) {
            }
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        C0995Jo0 c0995Jo0;
        TO to;
        boolean z;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        c cVar = (c) obj;
        TO to2 = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to2.g(cVar) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to2.F()) {
            to2.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            FillElement fillElement = d.c;
            FY2.a(fillElement, C7652tl0.b0, to2, 54);
            float b = cVar.b();
            float f = 24;
            AbstractC9082zT2.c((C2022Tl0) this.R, C0651Gg0.i0, true, androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.a.q(c9113zb1, f, 0.0f, 0.0f, 0.0f, 14), 0.0f, 0.13033175f * b, 1), to2, 384);
            AbstractC9082zT2.b(androidx.compose.foundation.layout.a.k(d.d(c9113zb1, 1.0f), 0.0f, 0.41469195f * b, 1), to2, 0);
            long j = C0651Gg0.j0;
            C2657Zo c2657Zo = C7363sb1.Q;
            b bVar = b.a;
            AbstractC9082zT2.c((C2022Tl0) this.P, j, false, androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.a.q(bVar.b(c9113zb1, c2657Zo), 0.0f, 0.0f, f, 0.0f, 11), 0.0f, 0.6635071f * b, 1), to2, 384);
            WeakHashMap weakHashMap = C6273oE2.v;
            InterfaceC0216Cb1 a = AbstractC6523pE2.a(fillElement, C0555Fi0.h(to2).k);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, a);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            boolean z2 = to2.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo02);
            } else {
                to2.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to2, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to2, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to2, c6060nO4, h);
            float f2 = 16;
            InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(d.d(c9113zb1, 1.0f), f2, 18, f2, 0.0f, 8);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
            int i2 = to2.P;
            InterfaceC3431ct1 n2 = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, q);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo02);
            } else {
                to2.o0();
            }
            YQ2.c(to2, c6060nO, b2);
            YQ2.c(to2, c6060nO2, n2);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to2, i2, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h2);
            String g = p13.g(R.string.toolsui_gz_vs_found, to2);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.v;
            long j2 = C0651Gg0.n;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(g, AbstractC6832qT1.b(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, C7652tl0.c0), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to2, 0, 1572864, 65528);
            AbstractC2020Tk2.b((String) this.S, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(c9113zb1, C0651Gg0.h0, AbstractC6304oM1.b(AbstractC0443Eg0.C0)), 10, 5), C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.w, to2, 0, 1572864, 65528);
            to2.r(true);
            float f3 = 28;
            InterfaceC0216Cb1 b3 = AbstractC6832qT1.b(androidx.compose.foundation.layout.a.q(bVar.b(c9113zb1, C7363sb1.V), f2, 0.0f, f2, f3, 2), true, C7652tl0.d0);
            float f4 = 6;
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(f4), C7363sb1.b0, to2, 54);
            int i3 = to2.P;
            InterfaceC3431ct1 n3 = to2.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, b3);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                c0995Jo0 = c0995Jo02;
                to2.m(c0995Jo0);
            } else {
                c0995Jo0 = c0995Jo02;
                to2.o0();
            }
            YQ2.c(to2, c6060nO, a2);
            YQ2.c(to2, c6060nO2, n3);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h3);
            C0995Jo0 c0995Jo03 = c0995Jo0;
            AbstractC2020Tk2.b((String) this.T, null, C0651Gg0.k0, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, AbstractC0547Fg0.E, to2, 0, 1572864, 65018);
            String str = (String) this.U;
            if (str != null) {
                to2.b0(916254525);
                InterfaceC0216Cb1 l = d.l(c9113zb1, AbstractC0443Eg0.A0);
                C6054nM1 c6054nM1 = AbstractC6304oM1.a;
                InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(AbstractC8582xT2.h(AbstractC0443Eg0.B0, C0651Gg0.o, l, c6054nM1), j2, c6054nM1);
                I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                int i4 = to2.P;
                InterfaceC3431ct1 n4 = to2.n();
                InterfaceC0216Cb1 h4 = CP0.h(to2, b4);
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo03);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, c6060nO, e2);
                YQ2.c(to2, c6060nO2, n4);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to2, i4, c6060nO3);
                }
                YQ2.c(to2, c6060nO4, h4);
                AbstractC2020Tk2.b(str, null, C0651Gg0.p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC8082vT2.n(AbstractC0547Fg0.e, to2), to2, 0, 0, 65530);
                to = to2;
                z = true;
                to.r(true);
                to.r(false);
            } else {
                to = to2;
                z = true;
                String str2 = (String) this.Q;
                if (str2 == null || (interfaceC0439Ef0 = (InterfaceC0439Ef0) this.V) == null) {
                    to.b0(917036097);
                    to.r(false);
                } else {
                    to.b0(916773744);
                    AbstractC8582xT2.f(str2, interfaceC0439Ef0, AbstractC2018Tk0.a, d.h(c9113zb1, AbstractC0443Eg0.m0, 0.0f, 2), false, false, new C9169zp1(f3, f4, f3, f4), to, 1576320, 48);
                    to.r(false);
                }
            }
            to.r(z);
            to.r(z);
        }
        return C0589Fq2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        TO to;
        boolean z;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to2.a instanceof InterfaceC1693Qh;
            if (!z2) {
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
            YQ2.c(to2, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to2, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to2, c6060nO4, h);
            b bVar = b.a;
            to2.b0(-1587546267);
            InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.R;
            if (interfaceC1063Kf0 != null) {
                interfaceC1063Kf0.i(bVar, to2, 6);
            }
            to2.r(false);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
            int i2 = to2.P;
            InterfaceC3431ct1 n2 = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb1);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, c6060nO, a);
            YQ2.c(to2, c6060nO2, n2);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to2, i2, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h2);
            C2553Yo c2553Yo = C7363sb1.Y;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
            int i3 = to2.P;
            InterfaceC3431ct1 n3 = to2.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb1);
            if (!z2) {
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
            YQ2.c(to2, c6060nO2, n3);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h3);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a((C1854Rv0) this.U, null, d.l(c9113zb1, 12), C1589Ph.c().q, to2, 432, 0);
            float f = X51.a;
            AbstractC8216w03.a(to2, d.p(c9113zb1, f));
            C6655pl2 D = C1779Rc1.D();
            c1589Ph.a();
            AbstractC2020Tk2.b((String) this.Q, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D, to2, 0, 3120, 55290);
            to2.r(true);
            float f2 = X51.b;
            AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
            C6655pl2 z3 = C1779Rc1.z();
            c1589Ph.a();
            AbstractC2020Tk2.b((String) this.P, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, z3, to2, 0, 3120, 55290);
            C6655pl2 D2 = C1779Rc1.D();
            c1589Ph.a();
            AbstractC2020Tk2.b((String) this.S, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D2, to2, 0, 3120, 55290);
            to2.b0(-274559711);
            String str = (String) this.T;
            if (str != null) {
                AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
                int i4 = to2.P;
                InterfaceC3431ct1 n4 = to2.n();
                InterfaceC0216Cb1 h4 = CP0.h(to2, c9113zb1);
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo0);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, c6060nO, b2);
                YQ2.c(to2, c6060nO2, n4);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to2, i4, c6060nO3);
                }
                YQ2.c(to2, c6060nO4, h4);
                to2.b0(2053565774);
                C1854Rv0 c1854Rv0 = (C1854Rv0) this.V;
                if (c1854Rv0 != null) {
                    c1589Ph.a();
                    AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 11), C1589Ph.c().r, to2, 432, 0);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, f));
                }
                to2.r(false);
                C6655pl2 D3 = C1779Rc1.D();
                c1589Ph.a();
                AbstractC2020Tk2.b(str, null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D3, to2, 0, 3072, 57338);
                to = to2;
                z = true;
                to.r(true);
            } else {
                to = to2;
                z = true;
            }
            AbstractC8232w42.k(to, false, z, z);
        }
        return C0589Fq2.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            for (C4437gu0 c4437gu0 : AbstractC4688hu0.a) {
                C5802mM o = AbstractC1416Np2.o(128197473, to, new K(c4437gu0, 17));
                to.b0(500769406);
                boolean g = to.g(c4437gu0);
                Object Q = to.Q();
                if (g || Q == OO.a) {
                    C1585Pg c1585Pg = new C1585Pg(c4437gu0, (InterfaceC1367Nd1) this.P, (InterfaceC1367Nd1) this.S, (InterfaceC1367Nd1) this.T, (InterfaceC1367Nd1) this.R, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.Q, (InterfaceC1367Nd1) this.V, 6);
                    to.l0(c1585Pg);
                    Q = c1585Pg;
                }
                to.r(false);
                AbstractC8611xb.b(o, (InterfaceC0439Ef0) Q, null, null, null, false, null, null, null, to, 6, 508);
            }
        }
        return C0589Fq2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        int i = intValue;
        if ((i & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2663Zp1 c2663Zp1 = (C2663Zp1) this.V;
            int h = c2663Zp1.h();
            long j = ZK.g;
            C1589Ph.a.a();
            AbstractC6381of2.a(h, null, j, C1589Ph.c().p, 0, null, null, AbstractC1416Np2.o(1394340024, to, new PR0(0, c2663Zp1)), to, 12607872);
            AbstractC8216w03.a(to, d.f(C9113zb1.b, X51.d));
            int h2 = c2663Zp1.h();
            if (h2 != 0) {
                C0767Hj0 c0767Hj0 = OO.a;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
                if (h2 == 1) {
                    Object h3 = AbstractC4244g8.h(271756648, 271757732, to);
                    if (h3 == c0767Hj0) {
                        h3 = new E80(interfaceC1367Nd1, 27);
                        to.l0(h3);
                    }
                    to.r(false);
                    WR0.k(c7797uL, (C8683xt) this.R, (List) this.U, (InterfaceC0543Ff0) h3, to, (i & 14) | 3648);
                    to.r(false);
                } else if (h2 != 2) {
                    C8683xt c8683xt = (C8683xt) this.R;
                    if (h2 == 3) {
                        to.b0(271760935);
                        SG0.c(c7797uL, c8683xt, to, (i & 14) | 64);
                        to.r(false);
                    } else if (h2 != 4) {
                        to.b0(271763274);
                        WR0.m(c7797uL, c8683xt, to, (i & 14) | 64);
                        to.r(false);
                    } else {
                        to.b0(271762025);
                        AbstractC2111Uh1.b(c7797uL, c8683xt, to, (i & 14) | 64);
                        to.r(false);
                    }
                } else {
                    Object h4 = AbstractC4244g8.h(271758793, 271759908, to);
                    if (h4 == c0767Hj0) {
                        h4 = new E80(interfaceC1367Nd1, 28);
                        to.l0(h4);
                    }
                    to.r(false);
                    WR0.i(c7797uL, (C8683xt) this.R, (List) this.U, (InterfaceC0543Ff0) h4, to, (i & 14) | 3648);
                    to.r(false);
                }
            } else {
                to.b0(271754225);
                WR0.h(c7797uL, (C8683xt) this.R, (List) ((J92) this.Q).getValue(), (C1221Lt) this.S, (C3572dS) this.T, to, (i & 14) | 37440);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            RL1 rl1 = (RL1) this.R;
            String str = rl1.b;
            boolean p = AbstractC2396Xa2.p(str);
            String str2 = rl1.a;
            if (p) {
                str = str2;
            }
            AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) this.P;
            if (abstractC4701hx1 instanceof C4199fx1) {
                to.b0(-793933049);
                AbstractC5833mT2.h(p13.h(R.string.toolsui_pmatch_add_sent, new Object[]{str}, to), null, false, true, AbstractC0547Fg0.a0, null, to, 27648, 38);
                to.r(false);
            } else if ((abstractC4701hx1 instanceof C3697dx1) && TX2.b(((C3697dx1) abstractC4701hx1).a, "already")) {
                to.b0(-793925340);
                AbstractC5833mT2.h(p13.g(R.string.toolsui_pmatch_add_already, to), null, false, true, AbstractC0547Fg0.a0, null, to, 27648, 38);
                to.r(false);
            } else {
                to.b0(1158265240);
                AbstractC5833mT2.h(p13.h(R.string.toolsui_pmatch_add_q, new Object[]{str}, to), null, false, true, AbstractC0547Fg0.a0, null, to, 27648, 38);
                AbstractC5833mT2.r(p13.g(R.string.toolsui_pmatch_add_friend, to), new C1461Ob((RL1) this.T, (C7486t52) this.S, (AS) ((InterfaceC7329sT) this.Q), (C7486t52) this.U, (C0204By1) this.V, 15), null, M03.O(), AbstractC2018Tk0.r, (TX2.b(((C7486t52) this.S).get(str2), Boolean.TRUE) || ((RL1) this.T) == null) ? false : true, to, 24576, 4);
                if (abstractC4701hx1 != null) {
                    YS2.c(YS2.l(abstractC4701hx1, to), true, to, 48, 0);
                }
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0320, code lost:
    
        if (r1.h != defpackage.EnumC3550dM1.S) goto L146;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x032d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object o(Object obj, Object obj2, Object obj3) {
        boolean z;
        C3299cM1 c3299cM1;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2379Ww1 c2379Ww1 = (C2379Ww1) ((J92) this.P).getValue();
            C0204By1 c0204By1 = (C0204By1) this.R;
            YS2.a(c2379Ww1, new C7878uf0(c0204By1, 9), null, to, 0);
            J92 j92 = (J92) this.S;
            C3299cM1 c3299cM12 = (C3299cM1) j92.getValue();
            PE pe = (PE) ((J92) this.T).getValue();
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.Q;
            J92 j922 = (J92) this.U;
            if (c3299cM12 != null) {
                if (c3299cM12.h == EnumC3550dM1.S) {
                    to.b0(923780026);
                    C5756mA1 c5756mA1 = ((C0308Cy1) j922.getValue()).a;
                    String str = c5756mA1 != null ? c5756mA1.a : null;
                    PZ2.c(c3299cM12, (C0204By1) this.R, str != null ? str : "", new C0208Bz1(c0204By1, (GU0) interfaceC0439Ef0, 0), to, 72);
                    to.r(false);
                    z = false;
                    c3299cM1 = (C3299cM1) j92.getValue();
                    if (c3299cM1 != null) {
                    }
                    c3299cM1 = null;
                    to.b0(923882717);
                    if (c3299cM1 != null) {
                        TS0.e(c3299cM1, c0204By1, to, 72);
                    }
                    to.r(z);
                    AbstractC5833mT2.r(p13.g(R.string.toolsui_play_close, to), new C0208Bz1(c0204By1, (GU0) interfaceC0439Ef0, 1), null, M03.y(), null, false, to, 0, 52);
                }
            }
            if (c3299cM12 != null && TX2.b(c3299cM12.b, "snakes")) {
                to.b0(923789167);
                C5756mA1 c5756mA12 = ((C0308Cy1) j922.getValue()).a;
                String str2 = c5756mA12 != null ? c5756mA12.a : null;
                AbstractC2710a03.b(c3299cM12, (C0204By1) this.R, str2 != null ? str2 : "", (C0308Cy1) j922.getValue(), to, 4168);
                to.r(false);
            } else if (c3299cM12 != null && TX2.b(c3299cM12.b, "carrom")) {
                to.b0(923797550);
                C5756mA1 c5756mA13 = ((C0308Cy1) j922.getValue()).a;
                String str3 = c5756mA13 != null ? c5756mA13.a : null;
                String str4 = str3 == null ? "" : str3;
                C0308Cy1 c0308Cy1 = (C0308Cy1) j922.getValue();
                C5756mA1 c5756mA14 = ((C0308Cy1) j922.getValue()).a;
                String str5 = c5756mA14 != null ? c5756mA14.a : null;
                if (str5 == null) {
                    str5 = "";
                }
                RL1 g = c3299cM12.g(str5);
                String str6 = g != null ? g.a : null;
                if (str6 == null) {
                    str6 = "";
                }
                boolean d = c0308Cy1.d(str6);
                C0308Cy1 c0308Cy12 = (C0308Cy1) j922.getValue();
                C5756mA1 c5756mA15 = ((C0308Cy1) j922.getValue()).a;
                String str7 = c5756mA15 != null ? c5756mA15.a : null;
                if (str7 == null) {
                    str7 = "";
                }
                RL1 g2 = c3299cM12.g(str7);
                String str8 = g2 != null ? g2.a : null;
                VY2.a(c3299cM12, (C0204By1) this.R, str4, d, c0308Cy12.c(str8 != null ? str8 : ""), to, 72);
                to.r(false);
            } else if (pe != null && c3299cM12 != null && TX2.b(c3299cM12.a, pe.a)) {
                to.b0(923805246);
                C5756mA1 c5756mA16 = ((C0308Cy1) j922.getValue()).a;
                String str9 = c5756mA16 != null ? c5756mA16.a : null;
                if (str9 == null) {
                    str9 = "";
                }
                C0308Cy1 c0308Cy13 = (C0308Cy1) j922.getValue();
                RL1 rl1 = pe.f;
                String str10 = rl1 != null ? rl1.a : null;
                if (str10 == null) {
                    str10 = "";
                }
                boolean d2 = c0308Cy13.d(str10);
                C0308Cy1 c0308Cy14 = (C0308Cy1) j922.getValue();
                String str11 = rl1 != null ? rl1.a : null;
                VS2.k(pe, c3299cM12, (C0204By1) this.R, str9, d2, c0308Cy14.c(str11 != null ? str11 : ""), to, 584);
                to.r(false);
            } else if (c3299cM12 == null || !TX2.b(c3299cM12.b, "ludo")) {
                C2449Xo c2449Xo = C7363sb1.b0;
                C9113zb1 c9113zb1 = C9113zb1.b;
                if (c3299cM12 != null) {
                    to.b0(-1426238664);
                    z = false;
                    AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, c2449Xo, AbstractC1416Np2.o(99834963, to, new I4(c3299cM12, 22)), to, 14155782, 62);
                    to.r(false);
                } else {
                    z = false;
                    J92 j923 = (J92) this.V;
                    if (((C2275Vw1) j923.getValue()) != null) {
                        C2275Vw1 c2275Vw1 = (C2275Vw1) j923.getValue();
                        if ((c2275Vw1 != null ? c2275Vw1.b : null) == null) {
                            to.b0(923851798);
                            VS2.l(0, to, p13.g(R.string.toolsui_play_room_accepting, to));
                            to.r(false);
                        }
                    }
                    C2275Vw1 c2275Vw12 = (C2275Vw1) j923.getValue();
                    if ((c2275Vw12 != null ? c2275Vw12.b : null) instanceof C4199fx1) {
                        to.b0(923855443);
                        VS2.l(0, to, p13.g(R.string.toolsui_play_room_making, to));
                        to.r(false);
                    } else {
                        C2275Vw1 c2275Vw13 = (C2275Vw1) j923.getValue();
                        if ((c2275Vw13 != null ? c2275Vw13.b : null) != null) {
                            to.b0(-1425148239);
                            AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, c2449Xo, AbstractC1416Np2.o(-1353631504, to, new C8882yg0((InterfaceC1367Nd1) j923, 1)), to, 14155782, 62);
                            to.r(false);
                        } else {
                            to.b0(923870351);
                            AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, c2449Xo, IN.b, to, 14155782, 62);
                            to.r(false);
                        }
                    }
                }
                c3299cM1 = (C3299cM1) j92.getValue();
                if (c3299cM1 != null) {
                }
                c3299cM1 = null;
                to.b0(923882717);
                if (c3299cM1 != null) {
                }
                to.r(z);
                AbstractC5833mT2.r(p13.g(R.string.toolsui_play_close, to), new C0208Bz1(c0204By1, (GU0) interfaceC0439Ef0, 1), null, M03.y(), null, false, to, 0, 52);
            } else {
                to.b0(-1426505078);
                C5756mA1 c5756mA17 = ((C0308Cy1) j922.getValue()).a;
                String str12 = c5756mA17 != null ? c5756mA17.a : null;
                if (str12 == null) {
                    str12 = "";
                }
                RL1 g3 = c3299cM12.g(str12);
                String str13 = g3 != null ? g3.a : null;
                if (str13 == null) {
                    str13 = "";
                }
                C5756mA1 c5756mA18 = ((C0308Cy1) j922.getValue()).a;
                String str14 = c5756mA18 != null ? c5756mA18.a : null;
                AbstractC4965j03.a(c3299cM12, (C0204By1) this.R, str14 != null ? str14 : "", ((C0308Cy1) j922.getValue()).d(str13), ((C0308Cy1) j922.getValue()).c(str13), to, 72);
                to.r(false);
            }
            z = false;
            c3299cM1 = (C3299cM1) j92.getValue();
            if (c3299cM1 != null) {
            }
            c3299cM1 = null;
            to.b0(923882717);
            if (c3299cM1 != null) {
            }
            to.r(z);
            AbstractC5833mT2.r(p13.g(R.string.toolsui_play_close, to), new C0208Bz1(c0204By1, (GU0) interfaceC0439Ef0, 1), null, M03.y(), null, false, to, 0, 52);
        }
        return C0589Fq2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        AtomicBoolean atomicBoolean;
        boolean z;
        TO to;
        Object obj4 = this.R;
        Object obj5 = this.P;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            C4006fB0 c4006fB0 = (C4006fB0) obj5;
            C2753aB0 a = c4006fB0.a();
            String f = (a == null || a.a == 1 || !c4006fB0.b()) ? AT0.f(to2, -160428255, R.string.shell_setup_save_continue, to2, false) : AT0.f(to2, -160524448, R.string.shell_setup_save_unchecked, to2, false);
            boolean b = c4006fB0.b();
            C1854Rv0 M = M03.M();
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.Q;
            OV0.a(f, new C1461Ob((C4006fB0) obj5, (AS) interfaceC7329sT, (Context) obj4, (IW1) this.S, (C6614pb1) ((InterfaceC0439Ef0) this.T)), d, M, b, 0L, to2, 384, 32);
            AbstractC8216w03.a(to2, d.f(c9113zb1, X51.a));
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to2, 0);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, d2);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to2.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, JO.f, b2);
            YQ2.c(to2, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO);
            }
            YQ2.c(to2, JO.d, h);
            to2.b0(-74665787);
            AS as = AbstractC3759eC0.a;
            C5744m71 c5744m71 = C2586Yw0.a;
            boolean a2 = C2586Yw0.a();
            AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.U;
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.V;
            Context context = (Context) obj4;
            if (a2) {
                C6614pb1 c6614pb1 = new C6614pb1((Object) atomicBoolean2, interfaceC7329sT, interfaceC0439Ef0, (Object) context, 8);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                atomicBoolean = atomicBoolean2;
                z = false;
                to = to2;
                RX2.c(c6614pb1, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, null, null, null, null, null, null, UN.a, to2, 805306368, 508);
            } else {
                atomicBoolean = atomicBoolean2;
                z = false;
                to = to2;
            }
            to.r(z);
            GR0 gr0 = new GR0((Object) atomicBoolean, context, interfaceC0439Ef0, 24);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            RX2.c(gr0, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, null, null, null, null, null, null, UN.b, to, 805306368, 508);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0989  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0387 A[LOOP:0: B:44:0x0381->B:46:0x0387, LOOP_END] */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        C0767Hj0 c0767Hj0;
        boolean z2;
        boolean z3;
        C0767Hj0 c0767Hj02;
        InterfaceC7329sT interfaceC7329sT;
        boolean z4;
        Object Q;
        boolean z5;
        String str;
        String h;
        Long l;
        String h2;
        boolean z6;
        String str2;
        C0767Hj0 c0767Hj03 = OO.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.Q;
        Object obj5 = this.U;
        Object obj6 = this.V;
        Object obj7 = this.T;
        Object obj8 = this.P;
        Object obj9 = this.S;
        Object obj10 = this.R;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f = X51.d;
                    float f2 = X51.c;
                    InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(c9113zb1, f, f2);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, n);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z7 = to.a instanceof InterfaceC1693Qh;
                    if (!z7) {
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
                    YQ2.c(to, c6060nO2, n2);
                    C6060nO c6060nO3 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h3);
                    if (((Boolean) ((InterfaceC1367Nd1) obj8).getValue()).booleanValue()) {
                        to.b0(-1091626225);
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                        int i2 = to.P;
                        InterfaceC3431ct1 n3 = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb1);
                        if (!z7) {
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
                        YQ2.c(to, c6060nO2, n3);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                            AbstractC4244g8.n(i2, to, i2, c6060nO3);
                        }
                        YQ2.c(to, c6060nO4, h4);
                        C1854Rv0 q = M03.q();
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        AbstractC0699Gs0.a(q, null, d.l(c9113zb1, 18), C1589Ph.c().n, to, 432, 0);
                        String f3 = AbstractC6454oy.f(c9113zb1, X51.b, to, R.string.a11y_one_tap_on_title, to);
                        C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(f3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                        to.r(true);
                        String g = AT0.g(c9113zb1, X51.a, to, R.string.a11y_one_tap_on_body, to);
                        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                        to.r(false);
                        z = true;
                    } else {
                        to.b0(-1090854573);
                        String g2 = p13.g(R.string.a11y_one_tap_off_body, to);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65530);
                        AbstractC8216w03.a(to, d.f(c9113zb1, f2));
                        Context context = (Context) obj10;
                        String g3 = AbstractC1815Rl1.g("adb shell pm grant ", context.getPackageName(), " android.permission.WRITE_SECURE_SETTINGS");
                        C6655pl2 a2 = C6655pl2.a(C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), 0L, 0L, null, null, AbstractC0223Cd0.Q, null, 0L, null, 0, 0L, null, null, 16777183);
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(g3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a2, to, 0, 0, 65530);
                        AbstractC8216w03.a(to, d.f(c9113zb1, f2));
                        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
                        int i3 = to.P;
                        InterfaceC3431ct1 n4 = to.n();
                        InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb1);
                        if (!z7) {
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
                        YQ2.c(to, c6060nO2, n4);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                            AbstractC4244g8.n(i3, to, i3, c6060nO3);
                        }
                        YQ2.c(to, c6060nO4, h5);
                        String g4 = p13.g(R.string.a11y_btn_copy_command, to);
                        C1854Rv0 C = M03.C();
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj9;
                        OV0.c(g4, new C6967r1((TG) obj5, g3, interfaceC1367Nd1, 0), new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), C, false, 0L, to, 0, 48);
                        String f4 = AbstractC6454oy.f(c9113zb1, X51.b, to, R.string.a11y_btn_use_root, to);
                        C1854Rv0 U = M03.U();
                        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj7;
                        boolean z8 = !KQ2.c(interfaceC1367Nd12);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        OV0.c(f4, new C5968n1(context, interfaceC1367Nd1, (AS) ((InterfaceC7329sT) obj4), interfaceC1367Nd12, (C2663Zp1) obj6, 2), new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), U, z8, 0L, to, 0, 32);
                        z = true;
                        to.r(true);
                        to.r(false);
                    }
                    to.r(z);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj8;
                    AS as = (AS) ((InterfaceC7329sT) obj4);
                    Context context2 = (Context) obj10;
                    AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_typing_human_label, to2), ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new H3(5, as, interfaceC1367Nd13, context2), p13.g(R.string.settings_core_adv_typing_human_sub, to2), null, false, "typing.human", to2, 1572864, 48);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f5 = 14;
                    AbstractC5106jZ2.b(AT0.g(c9113zb12, f5, to2, R.string.settings_core_adv_typing_speed, to2), null, to2, 0, 2);
                    IW1 iw1 = (IW1) obj5;
                    AbstractC6617pc0.a(AbstractC4606hZ2.c(c9113zb12, "typing.speed", to2), AbstractC3385ci.g(8), null, 0, 0, null, AbstractC1416Np2.o(356079327, to2, new N4(0, as, (InterfaceC1367Nd1) obj9, iw1)), to2, 1572912, 60);
                    AbstractC5106jZ2.g(null, to2, 0);
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj7;
                    AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_typing_coding_label, to2), ((Boolean) interfaceC1367Nd14.getValue()).booleanValue(), new H3(6, as, interfaceC1367Nd14, context2), p13.g(R.string.settings_core_adv_typing_coding_sub, to2), null, false, "typing.coding", to2, 1572864, 48);
                    AbstractC5106jZ2.b(AT0.g(c9113zb12, f5, to2, R.string.settings_core_adv_typing_apps, to2), null, to2, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj6;
                    AbstractC6028nG.i((String) interfaceC1367Nd15.getValue(), new F3(11, as, interfaceC1367Nd15, iw1), d.d(c9113zb12, 1.0f), false, false, null, null, AbstractC6802qM.a, null, null, null, null, null, false, null, null, null, false, 0, 0, null, AbstractC5106jZ2.o(to2), to2, 12583296, 0, 0, 2097016);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 6));
                    String g5 = p13.g(R.string.settings_core_adv_typing_apps_note, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                }
                return c0589Fq2;
            case 2:
                InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
                TO to3 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to3.g(interfaceC9053zM1) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to3.F()) {
                    to3.V();
                } else {
                    J92 j92 = (J92) obj6;
                    boolean z9 = ((C6254oA) j92.getValue()).a || ((C6254oA) j92.getValue()).b || ((Boolean) ((InterfaceC1367Nd1) obj8).getValue()).booleanValue();
                    to3.b0(579563025);
                    ZA za = (ZA) obj10;
                    if (za.a()) {
                        C3299cM1 c3299cM1 = (C3299cM1) obj5;
                        if (c3299cM1 != null && c3299cM1.c()) {
                            z2 = true;
                            z3 = !z2;
                            to3.b0(579569504);
                            boolean z10 = za.h;
                            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) obj4;
                            if (z3) {
                                c0767Hj02 = c0767Hj03;
                                interfaceC7329sT = interfaceC7329sT2;
                                z4 = z10;
                            } else {
                                C1854Rv0 e = AbstractC9086zU2.e();
                                String h6 = p13.h(R.string.toolsui_carrom_act_maya, new Object[]{"Maya"}, to3);
                                EA ea = new EA(interfaceC7329sT2, 1);
                                boolean z11 = (!z10 || za.p || z9) ? false : true;
                                c0767Hj02 = c0767Hj03;
                                interfaceC7329sT = interfaceC7329sT2;
                                z4 = z10;
                                AbstractC5833mT2.b(interfaceC9053zM1, e, h6, ea, z11, AbstractC2018Tk0.v, to3, (intValue & 14) | 196608, 0);
                            }
                            to3.r(false);
                            to3.b0(579578300);
                            if (z3) {
                                AbstractC5833mT2.b(interfaceC9053zM1, AbstractC7606tZ2.b(), p13.g(R.string.toolsui_carrom_act_suggest, to3), new EA(interfaceC7329sT, 2), z4 && !z9, null, to3, intValue & 14, 16);
                            }
                            to3.r(false);
                            C1854Rv0 u = M03.u();
                            String g6 = p13.g(R.string.toolsui_proom_act_resign, to3);
                            to3.b0(579587600);
                            Q = to3.Q();
                            c0767Hj0 = c0767Hj02;
                            if (Q == c0767Hj0) {
                                Q = new r((InterfaceC1367Nd1) obj9, 29);
                                to3.l0(Q);
                            }
                            to3.r(false);
                            AbstractC5833mT2.b(interfaceC9053zM1, u, g6, (InterfaceC0439Ef0) Q, false, AbstractC2018Tk0.w, to3, (intValue & 14) | 199680, 8);
                        }
                        z2 = false;
                        z3 = !z2;
                        to3.b0(579569504);
                        boolean z102 = za.h;
                        InterfaceC7329sT interfaceC7329sT22 = (InterfaceC7329sT) obj4;
                        if (z3) {
                        }
                        to3.r(false);
                        to3.b0(579578300);
                        if (z3) {
                        }
                        to3.r(false);
                        C1854Rv0 u2 = M03.u();
                        String g62 = p13.g(R.string.toolsui_proom_act_resign, to3);
                        to3.b0(579587600);
                        Q = to3.Q();
                        c0767Hj0 = c0767Hj02;
                        if (Q == c0767Hj0) {
                        }
                        to3.r(false);
                        AbstractC5833mT2.b(interfaceC9053zM1, u2, g62, (InterfaceC0439Ef0) Q, false, AbstractC2018Tk0.w, to3, (intValue & 14) | 199680, 8);
                    } else {
                        c0767Hj0 = c0767Hj03;
                    }
                    int i4 = 0;
                    to3.r(false);
                    C1854Rv0 p = M03.p();
                    String g7 = p13.g(R.string.toolsui_proom_act_chat, to3);
                    to3.b0(579592395);
                    Object Q2 = to3.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = new HA((InterfaceC1367Nd1) obj7, i4);
                        to3.l0(Q2);
                    }
                    to3.r(false);
                    AbstractC5833mT2.b(interfaceC9053zM1, p, g7, (InterfaceC0439Ef0) Q2, false, null, to3, (intValue & 14) | 3072, 24);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    to4.b0(-645704265);
                    J92 j922 = (J92) obj6;
                    if (((C0830Hz) j922.getValue()).a) {
                        to4.r(false);
                        C6758qB c6758qB = ((C0830Hz) j922.getValue()).b;
                        to4.b0(-645699817);
                        C2449Xo c2449Xo = C7363sb1.b0;
                        C9113zb1 c9113zb13 = C9113zb1.b;
                        InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) obj4;
                        String str3 = (String) obj10;
                        if (c6758qB == null) {
                            to4.b0(-645697401);
                            Object Q3 = to4.Q();
                            if (Q3 == c0767Hj03) {
                                List list = C3504dB.a;
                                Q3 = C3504dB.b();
                                to4.l0(Q3);
                            }
                            to4.r(false);
                            AbstractC3352cZ2.a((C6758qB) Q3, 0, null, false, C2908ao.g0, null, null, 0, null, p13.g(R.string.toolsui_carrom_board_desc, to4), null, to4, 28088, 0, 1504);
                            AbstractC8582xT2.d(d.d(c9113zb13, 1.0f), 0.0f, 0L, null, null, null, c2449Xo, AbstractC1416Np2.o(1398842415, to4, new C8131vg(str3, (InterfaceC1367Nd1) j922, (AS) interfaceC7329sT3, 3)), to4, 14155782, 62);
                            TS0.d("carrom", null, to4, 6);
                            if (((C0830Hz) j922.getValue()).j + ((C0830Hz) j922.getValue()).k > 0) {
                                AbstractC5833mT2.h(p13.h(R.string.toolsui_carrom_record, new Object[]{String.valueOf(((C0830Hz) j922.getValue()).j), String.valueOf(((C0830Hz) j922.getValue()).k)}, to4), null, false, false, null, null, to4, 0, 62);
                            }
                            to4.r(false);
                        } else {
                            to4.r(false);
                            int i5 = ((C0830Hz) j922.getValue()).c;
                            int i6 = 1 - ((C0830Hz) j922.getValue()).c;
                            int d = c6758qB.d(i6);
                            boolean b3 = c6758qB.b();
                            int i7 = c6758qB.f;
                            boolean z12 = !b3 && i7 == i6;
                            to4.b0(-645664440);
                            if (((C0830Hz) j922.getValue()).e && i7 == i6) {
                                str = p13.h(R.string.toolsui_carrom_thinking, new Object[]{str3}, to4);
                                z5 = false;
                            } else {
                                z5 = false;
                                str = null;
                            }
                            to4.r(z5);
                            SY2.a((String) obj10, i6, d, z12, str, false, to4, 0, 32);
                            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
                            int i8 = to4.P;
                            InterfaceC3431ct1 n5 = to4.n();
                            InterfaceC0216Cb1 h7 = CP0.h(to4, c9113zb13);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo02 = JO.b;
                            if (!(to4.a instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to4.f0();
                            if (to4.O) {
                                to4.m(c0995Jo02);
                            } else {
                                to4.o0();
                            }
                            YQ2.c(to4, JO.f, e2);
                            YQ2.c(to4, JO.e, n5);
                            C6060nO c6060nO5 = JO.g;
                            if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i8))) {
                                AbstractC4244g8.n(i8, to4, i8, c6060nO5);
                            }
                            YQ2.c(to4, JO.d, h7);
                            b bVar = b.a;
                            LY1 ly1 = ((C0830Hz) j922.getValue()).i;
                            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj8;
                            boolean z13 = ((C0830Hz) j922.getValue()).a() && !((Boolean) interfaceC1367Nd16.getValue()).booleanValue();
                            C4507hB c4507hB = new C4507hB((AS) interfaceC7329sT3, 0);
                            KY1 ky1 = ((C0830Hz) j922.getValue()).f;
                            KY1 ky12 = ((C0830Hz) j922.getValue()).g;
                            String g8 = p13.g(R.string.toolsui_carrom_board_desc, to4);
                            to4.b0(1081693270);
                            Object Q4 = to4.Q();
                            if (Q4 == c0767Hj03) {
                                Q4 = new C6975r3(interfaceC1367Nd16, 15);
                                to4.l0(Q4);
                            }
                            to4.r(false);
                            AbstractC3352cZ2.a(c6758qB, i5, ly1, z13, c4507hB, null, ky1, i6, ky12, g8, (InterfaceC0543Ff0) Q4, to4, 520, 6, 32);
                            SY2.b(((C0830Hz) j922.getValue()).i, bVar.a(), to4, 8);
                            to4.r(true);
                            SY2.a((String) obj5, i5, c6758qB.d(i5), !c6758qB.b() && i7 == i5, null, false, to4, 0, 48);
                            if (c6758qB.b()) {
                                to4.b0(1460086102);
                                to4.r(false);
                                h = null;
                            } else if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                                h = AT0.f(to4, -645636170, R.string.toolsui_carrom_rolling, to4, false);
                            } else if (((C0830Hz) j922.getValue()).e && i7 == i5) {
                                to4.b0(-645633220);
                                h = p13.h(R.string.toolsui_carrom_thinking, new Object[]{str3}, to4);
                                to4.r(false);
                            } else if (i7 == i5) {
                                to4.b0(-645630482);
                                h = p13.g(R.string.toolsui_carrom_turn_mine, to4) + " · " + p13.g(R.string.toolsui_carrom_how, to4);
                                to4.r(false);
                            } else {
                                to4.b0(-645626564);
                                h = p13.h(R.string.toolsui_carrom_turn_her, new Object[]{str3}, to4);
                                to4.r(false);
                            }
                            if (c6758qB.b()) {
                                LY1 ly12 = ((C0830Hz) j922.getValue()).i;
                                l = Long.valueOf(ly12 != null ? ly12.a : -1L);
                            } else {
                                l = null;
                            }
                            int i9 = c6758qB.g;
                            EnumC3097bY1 enumC3097bY1 = i9 == i5 ? EnumC3097bY1.g0 : EnumC3097bY1.h0;
                            LY1 ly13 = ((C0830Hz) j922.getValue()).i;
                            LR2.a(l, enumC3097bY1, ly13 != null ? ly13.a() : 0L, to4, 0);
                            AbstractC8582xT2.d(d.d(c9113zb13, 1.0f), 0.0f, 0L, null, null, AbstractC3385ci.g(4), c2449Xo, AbstractC1416Np2.o(882404289, to4, new PA(h, c6758qB, i5, (String) obj10, (InterfaceC1367Nd1) j922, 1)), to4, 14352390, 30);
                            if (c6758qB.b()) {
                                to4.b0(1461312649);
                                if (i9 == i5) {
                                    h2 = AT0.f(to4, -645595726, R.string.toolsui_carrom_won, to4, false);
                                } else {
                                    to4.b0(-645594152);
                                    h2 = p13.h(R.string.toolsui_carrom_lost, new Object[]{str3}, to4);
                                    to4.r(false);
                                }
                                AbstractC5833mT2.d(h2, M03.v(), i9 == i5, null, p13.h(R.string.toolsui_carrom_record, new Object[]{String.valueOf(((C0830Hz) j922.getValue()).j), String.valueOf(((C0830Hz) j922.getValue()).k)}, to4), AbstractC1416Np2.o(419171839, to4, new C1689Qg((InterfaceC1367Nd1) obj9, 5)), to4, 196608, 8);
                                to4.r(false);
                            } else {
                                to4.b0(1461853847);
                                AbstractC5833mT2.a(null, AbstractC1416Np2.o(848058078, to4, new C5258kB((String) obj10, ((C0830Hz) j922.getValue()).e || ((Boolean) interfaceC1367Nd16.getValue()).booleanValue(), (AS) interfaceC7329sT3, (InterfaceC1367Nd1) j922, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7)), to4, 48);
                                to4.r(false);
                            }
                        }
                    } else {
                        AbstractC5833mT2.p(null, to4, 0);
                        to4.r(false);
                    }
                }
                return c0589Fq2;
            case 4:
                return c(obj, obj2, obj3);
            case 5:
                return e(obj, obj2, obj3);
            case 6:
                return f(obj, obj2, obj3);
            case 7:
                return h(obj, obj2, obj3);
            case 8:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    List<C5654ll1> list2 = (List) obj5;
                    String str4 = (String) obj4;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (TX2.b(((C5654ll1) it.next()).a.a, str4)) {
                                z6 = false;
                                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj6;
                                AbstractC1444Nw2.e("Hunter TTS", z6, new C1461Ob((Context) obj10, (C8758yB0) interfaceC0439Ef0, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7, 10), to5, 6);
                                for (C5654ll1 c5654ll1 : list2) {
                                    C0920Iv1 c0920Iv1 = c5654ll1.a;
                                    AbstractC1444Nw2.e(c0920Iv1.b, TX2.b(c0920Iv1.a, str4), new C6468p1((Context) obj10, c5654ll1, (C8758yB0) interfaceC0439Ef0, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7), to5, 0);
                                }
                            }
                        }
                    }
                    z6 = true;
                    InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) obj6;
                    AbstractC1444Nw2.e("Hunter TTS", z6, new C1461Ob((Context) obj10, (C8758yB0) interfaceC0439Ef02, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7, 10), to5, 6);
                    while (r1.hasNext()) {
                    }
                }
                return c0589Fq2;
            case 9:
                return k(obj, obj2, obj3);
            case 10:
                return m(obj, obj2, obj3);
            case 11:
                return n(obj, obj2, obj3);
            case 12:
                return o(obj, obj2, obj3);
            case TYPE_UINT32_VALUE:
                return p(obj, obj2, obj3);
            default:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                    return c0589Fq2;
                }
                AbstractC5106jZ2.b(p13.g(R.string.settings_safety_touchguard_photos_label, to6), null, to6, 0, 2);
                C2663Zp1 c2663Zp1 = (C2663Zp1) obj6;
                String f6 = p13.f(R.plurals.settings_safety_touchguard_photos_count, c2663Zp1.h(), new Object[]{String.valueOf(c2663Zp1.h())}, to6);
                C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph c1589Ph3 = C1589Ph.a;
                c1589Ph3.a();
                AbstractC2020Tk2.b(f6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to6, 0, 0, 65530);
                float h8 = c2663Zp1.h();
                ZG zg = new ZG(0.0f, 6.0f);
                W02 w02 = W02.a;
                c1589Ph3.a();
                long j = C1589Ph.c().k;
                c1589Ph3.a();
                R02 c = W02.c(j, C1589Ph.c().k, 0L, 0L, 0L, to6, 1020);
                to6.b0(237963168);
                Object Q5 = to6.Q();
                if (Q5 == c0767Hj03) {
                    Q5 = new C6136nh(11, c2663Zp1);
                    to6.l0(Q5);
                }
                to6.r(false);
                C0993Jn2 c0993Jn2 = (C0993Jn2) obj10;
                AbstractC3466d12.a(h8, (InterfaceC0543Ff0) Q5, null, false, zg, 5, new C0785Hn2(c0993Jn2, c2663Zp1, 0), c, null, to6, 196656, 268);
                AbstractC5106jZ2.g(null, to6, 0);
                AbstractC5106jZ2.b(p13.g(R.string.settings_safety_touchguard_siren_label, to6), null, to6, 0, 2);
                C2663Zp1 c2663Zp12 = (C2663Zp1) obj5;
                if (c2663Zp12.h() <= 0) {
                    str2 = AT0.f(to6, 237981446, R.string.settings_safety_touchguard_siren_off, to6, false);
                } else {
                    to6.b0(237984258);
                    String h9 = p13.h(R.string.settings_safety_touchguard_siren_on, new Object[]{String.valueOf(c2663Zp12.h()), "7"}, to6);
                    to6.r(false);
                    str2 = h9;
                }
                C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph3.a();
                AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to6, 0, 0, 65530);
                float h10 = c2663Zp12.h();
                ZG zg2 = new ZG(0.0f, 120.0f);
                c1589Ph3.a();
                long j2 = C1589Ph.c().k;
                c1589Ph3.a();
                R02 c2 = W02.c(j2, C1589Ph.c().k, 0L, 0L, 0L, to6, 1020);
                to6.b0(237996994);
                Object Q6 = to6.Q();
                if (Q6 == c0767Hj03) {
                    Q6 = new C6136nh(12, c2663Zp12);
                    to6.l0(Q6);
                }
                to6.r(false);
                AbstractC3466d12.a(h10, (InterfaceC0543Ff0) Q6, null, false, zg2, 0, new C0785Hn2(c0993Jn2, c2663Zp12, 1), c2, null, to6, 48, 300);
                AbstractC5106jZ2.g(null, to6, 0);
                InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) obj8;
                AbstractC5106jZ2.l(p13.g(R.string.settings_safety_touchguard_warn_first_label, to6), ((Boolean) interfaceC1367Nd17.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd17, 2), p13.g(R.string.settings_safety_touchguard_warn_first_sub, to6), null, false, "touch_guard.warn_first", to6, 1572864, 48);
                AbstractC5106jZ2.g(null, to6, 0);
                InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) obj9;
                AbstractC5106jZ2.l(p13.g(R.string.settings_safety_touchguard_relock_label, to6), ((Boolean) interfaceC1367Nd18.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd18, 3), p13.g(R.string.settings_safety_touchguard_relock_sub, to6), null, false, "touch_guard.relock", to6, 1572864, 48);
                AbstractC5106jZ2.g(null, to6, 0);
                InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) obj7;
                AbstractC5106jZ2.l(p13.g(R.string.settings_safety_touchguard_torch_label, to6), ((Boolean) interfaceC1367Nd19.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd19, 4), p13.g(R.string.settings_safety_touchguard_torch_sub, to6), null, false, "touch_guard.torch", to6, 1572864, 48);
                AbstractC5106jZ2.g(null, to6, 0);
                InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) obj4;
                AbstractC5106jZ2.l(p13.h(R.string.settings_safety_touchguard_alert_label, new Object[]{"3"}, to6), ((Boolean) interfaceC1367Nd110.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd110, 5), p13.g(R.string.settings_safety_touchguard_alert_sub, to6), null, false, "touch_guard.alert", to6, 1572864, 48);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(C8683xt c8683xt, C1221Lt c1221Lt, C3572dS c3572dS, List list, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.O = 10;
        this.R = c8683xt;
        this.S = c1221Lt;
        this.T = c3572dS;
        this.U = list;
        this.V = c2663Zp1;
        this.Q = interfaceC1367Nd1;
        this.P = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(C4006fB0 c4006fB0, AS as, Context context, IW1 iw1, C6614pb1 c6614pb1, AtomicBoolean atomicBoolean, C6614pb1 c6614pb12) {
        super(3);
        this.O = 13;
        this.P = c4006fB0;
        this.Q = as;
        this.R = context;
        this.S = iw1;
        this.T = c6614pb1;
        this.U = atomicBoolean;
        this.V = c6614pb12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(InterfaceC1367Nd1 interfaceC1367Nd1, AS as, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(3);
        this.O = 1;
        this.P = interfaceC1367Nd1;
        this.Q = as;
        this.R = context;
        this.S = interfaceC1367Nd12;
        this.U = iw1;
        this.T = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(InterfaceC1367Nd1 interfaceC1367Nd1, C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(3);
        this.O = 5;
        this.P = interfaceC1367Nd1;
        this.T = c6315oP0;
        this.U = interfaceC1367Nd12;
        this.V = c2663Zp1;
        this.S = interfaceC1367Nd13;
        this.R = context;
        this.Q = interfaceC0543Ff0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17) {
        super(3);
        this.O = 9;
        this.P = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.R = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.Q = interfaceC1367Nd16;
        this.V = interfaceC1367Nd17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(C2663Zp1 c2663Zp1, C0993Jn2 c0993Jn2, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(3);
        this.O = 14;
        this.V = c2663Zp1;
        this.R = c0993Jn2;
        this.U = c2663Zp12;
        this.P = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.Q = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(RL1 rl1, AbstractC4701hx1 abstractC4701hx1, C7486t52 c7486t52, RL1 rl12, AS as, C7486t52 c7486t522, C0204By1 c0204By1) {
        super(3);
        this.O = 11;
        this.R = rl1;
        this.P = abstractC4701hx1;
        this.S = c7486t52;
        this.T = rl12;
        this.Q = as;
        this.U = c7486t522;
        this.V = c0204By1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, TG tg, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, AS as, C2663Zp1 c2663Zp1) {
        super(3);
        this.O = 0;
        this.R = context;
        this.P = interfaceC1367Nd1;
        this.U = tg;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.Q = as;
        this.V = c2663Zp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7217s1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable, Object obj6, int i) {
        super(3);
        this.O = i;
        this.R = obj;
        this.P = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
        this.Q = serializable;
        this.V = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(String str, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(3);
        this.O = 3;
        this.R = str;
        this.U = str2;
        this.V = interfaceC1367Nd1;
        this.Q = as;
        this.P = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7217s1(List list, String str, Context context, C8758yB0 c8758yB0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.O = 8;
        this.U = list;
        this.Q = str;
        this.R = context;
        this.V = c8758yB0;
        this.P = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }
}

package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class F80 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F80(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(2);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ?? r5;
        Object obj3;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
        C0767Hj0 c0767Hj0 = OO.a;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
                    YQ2.c(to, JO.f, a);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    String str = (String) interfaceC1367Nd13.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to);
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    to.b0(-1310028305);
                    Object Q = to.Q();
                    Object obj4 = Q;
                    if (Q == c0767Hj0) {
                        C6975r3 c6975r3 = new C6975r3(interfaceC1367Nd13, 29);
                        to.l0(c6975r3);
                        obj4 = c6975r3;
                    }
                    to.r(false);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) obj4, d, false, false, null, AbstractC3051bN.d, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to, 1573296, 12582912, 0, 1966008);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 8));
                    List list = (List) interfaceC1367Nd12.getValue();
                    if (list == null) {
                        to.b0(-1955847684);
                        String g = p13.g(R.string.settings_safety_flset_loading_apps, to);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                        to.r(false);
                    } else {
                        to.b0(-1955633350);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : list) {
                            C1381Nh c1381Nh = (C1381Nh) obj5;
                            if (AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue()) || AbstractC1564Pa2.x(c1381Nh.b, (String) interfaceC1367Nd13.getValue(), true)) {
                                arrayList.add(obj5);
                            }
                        }
                        to.b0(-1310007434);
                        Object Q2 = to.Q();
                        if (Q2 == c0767Hj0) {
                            r5 = 0;
                            E80 e80 = new E80(interfaceC1367Nd1, false ? 1 : 0);
                            to.l0(e80);
                            obj3 = e80;
                        } else {
                            r5 = 0;
                            obj3 = Q2;
                        }
                        to.r(r5);
                        InterfaceC0543Ff0[] interfaceC0543Ff0Arr = new InterfaceC0543Ff0[2];
                        interfaceC0543Ff0Arr[r5] = (InterfaceC0543Ff0) obj3;
                        interfaceC0543Ff0Arr[1] = C4718i10.o0;
                        TY2.a(d.h(c9113zb1, 0.0f, 380, 1), null, null, false, null, null, null, false, new C6258oB(SK.k0(arrayList, AbstractC6467p03.a(interfaceC0543Ff0Arr)), interfaceC1367Nd1, 1), to, 6, 254);
                        to.r(false);
                    }
                    to.r(true);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                    return c0589Fq2;
                }
                C9113zb1 c9113zb12 = C9113zb1.b;
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                int i2 = to2.P;
                InterfaceC3431ct1 n2 = to2.n();
                InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb12);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                boolean z = to2.a instanceof InterfaceC1693Qh;
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo02);
                } else {
                    to2.o0();
                }
                C6060nO c6060nO2 = JO.f;
                YQ2.c(to2, c6060nO2, a2);
                C6060nO c6060nO3 = JO.e;
                YQ2.c(to2, c6060nO3, n2);
                C6060nO c6060nO4 = JO.g;
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to2, i2, c6060nO4);
                }
                C6060nO c6060nO5 = JO.d;
                YQ2.c(to2, c6060nO5, h2);
                String str2 = (String) interfaceC1367Nd13.getValue();
                to2.b0(-1085657031);
                Object Q3 = to2.Q();
                if (Q3 == c0767Hj0) {
                    Q3 = new E80(interfaceC1367Nd13, 2);
                    to2.l0(Q3);
                }
                to2.r(false);
                AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q3, null, false, false, null, AbstractC3552dN.v, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to2), to2, 1572912, 12582912, 0, 1966012);
                String g2 = AT0.g(c9113zb12, 10, to2, R.string.settings_safety_faces_who_to_you, to2);
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                AbstractC8216w03.a(to2, d.f(c9113zb12, 4));
                AbstractC6617pc0.a(null, AbstractC3385ci.g(6), null, 0, 0, null, AbstractC1416Np2.o(622827869, to2, new C1689Qg(interfaceC1367Nd12, 8)), to2, 1572912, 61);
                AbstractC8216w03.a(to2, d.f(c9113zb12, 8));
                C2553Yo c2553Yo = C7363sb1.Y;
                to2.b0(-1085616423);
                Object Q4 = to2.Q();
                if (Q4 == c0767Hj0) {
                    Q4 = new XH(interfaceC1367Nd1, 25);
                    to2.l0(Q4);
                }
                to2.r(false);
                InterfaceC0216Cb1 e = a.e(c9113zb12, false, null, null, (InterfaceC0439Ef0) Q4, 7);
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                int i3 = to2.P;
                InterfaceC3431ct1 n3 = to2.n();
                InterfaceC0216Cb1 h3 = CP0.h(to2, e);
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo02);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, c6060nO2, b);
                YQ2.c(to2, c6060nO3, n3);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to2, i3, c6060nO4);
                }
                YQ2.c(to2, c6060nO5, h3);
                boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                to2.b0(348493842);
                Object Q5 = to2.Q();
                if (Q5 == c0767Hj0) {
                    Q5 = new E80(interfaceC1367Nd1, 3);
                    to2.l0(Q5);
                }
                to2.r(false);
                c1589Ph.a();
                AbstractC4013fD.a(booleanValue, (InterfaceC0543Ff0) Q5, null, false, AbstractC7606tZ2.a(C1589Ph.c().k, to2), null, to2, 48);
                String g3 = p13.g(R.string.settings_safety_faces_present_consent, to2);
                C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
                to2.r(true);
                to2.r(true);
                return c0589Fq2;
        }
    }
}

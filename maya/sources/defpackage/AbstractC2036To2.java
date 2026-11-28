package defpackage;

/* renamed from: To2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2036To2 {
    public static final /* synthetic */ int a = 0;

    static {
        AbstractC3102bZ2.d(C5253k92.l0);
    }

    public static final C1101Ko2 a(C1620Po2 c1620Po2, C0897Ip2 c0897Ip2, String str, TO to, int i, int i2) {
        C0997Jo2 c0997Jo2;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        int i3 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && to.g(c1620Po2)) || (i & 6) == 4;
        Object Q = to.Q();
        Object obj = OO.a;
        if (z2 || Q == obj) {
            Q = new C1101Ko2(c1620Po2, c0897Ip2, str);
            to.l0(Q);
        }
        C1101Ko2 c1101Ko2 = (C1101Ko2) Q;
        if ((i3 <= 4 || !to.g(c1620Po2)) && (i & 6) != 4) {
            z = false;
        }
        boolean i4 = to.i(c1101Ko2) | z;
        Object Q2 = to.Q();
        if (i4 || Q2 == obj) {
            Q2 = new C6401ok2(6, c1620Po2, c1101Ko2);
            to.l0(Q2);
        }
        AbstractC6793qJ2.b(c1101Ko2, (InterfaceC0543Ff0) Q2, to);
        if (c1620Po2.g() && (c0997Jo2 = (C0997Jo2) c1101Ko2.b.getValue()) != null) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = c0997Jo2.P;
            C1620Po2 c1620Po22 = c1101Ko2.c;
            c0997Jo2.N.f(interfaceC0543Ff0.l(c1620Po22.f().a()), c0997Jo2.P.l(c1620Po22.f().c()), (InterfaceC6113nb0) c0997Jo2.O.l(c1620Po22.f()));
        }
        return c1101Ko2;
    }

    public static final C1412No2 b(C1620Po2 c1620Po2, Object obj, Object obj2, InterfaceC6113nb0 interfaceC6113nb0, C0897Ip2 c0897Ip2, TO to, int i) {
        boolean g = to.g(c1620Po2);
        Object Q = to.Q();
        Object obj3 = OO.a;
        if (g || Q == obj3) {
            AbstractC7869ud abstractC7869ud = (AbstractC7869ud) c0897Ip2.a.l(obj2);
            abstractC7869ud.d();
            Q = new C1412No2(c1620Po2, obj, abstractC7869ud, c0897Ip2);
            to.l0(Q);
        }
        C1412No2 c1412No2 = (C1412No2) Q;
        if (c1620Po2.g()) {
            c1412No2.f(obj, obj2, interfaceC6113nb0);
        } else {
            c1412No2.g(obj2, interfaceC6113nb0);
        }
        boolean g2 = to.g(c1620Po2) | to.g(c1412No2);
        Object Q2 = to.Q();
        if (g2 || Q2 == obj3) {
            Q2 = new C6401ok2(7, c1620Po2, c1412No2);
            to.l0(Q2);
        }
        AbstractC6793qJ2.b(c1412No2, (InterfaceC0543Ff0) Q2, to);
        return c1412No2;
    }

    public static final C1620Po2 c(Object obj, String str, TO to, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = new C1620Po2(new C1783Rd1(obj), null, str);
            to.l0(Q);
        }
        C1620Po2 c1620Po2 = (C1620Po2) Q;
        c1620Po2.a(obj, to, (i & 8) | 48 | (i & 14));
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = new C1932So2(c1620Po2, 1);
            to.l0(Q2);
        }
        AbstractC6793qJ2.b(c1620Po2, (InterfaceC0543Ff0) Q2, to);
        return c1620Po2;
    }
}

package defpackage;

import java.util.Arrays;

/* renamed from: o03 */
/* loaded from: classes.dex */
public abstract class AbstractC6217o03 {
    public static final InterfaceC1367Nd1 a(InterfaceC1047Kb0 interfaceC1047Kb0, Object obj, InterfaceC5580lT interfaceC5580lT, TO to, int i, int i2) {
        if ((i2 & 2) != 0) {
            interfaceC5580lT = F30.N;
        }
        InterfaceC5580lT interfaceC5580lT2 = interfaceC5580lT;
        boolean i3 = to.i(interfaceC5580lT2) | to.i(interfaceC1047Kb0);
        Object Q = to.Q();
        if (i3 || Q == OO.a) {
            Q = new C6237o52(interfaceC5580lT2, interfaceC1047Kb0, null);
            to.l0(Q);
        }
        return k(obj, interfaceC1047Kb0, interfaceC5580lT2, (InterfaceC0959Jf0) Q, to, ((i >> 3) & 14) | ((i << 3) & 112) | (i & 896));
    }

    public static final InterfaceC1367Nd1 b(K92 k92, TO to) {
        return a(k92, k92.getValue(), F30.N, to, 8, 0);
    }

    public static int c(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 90) {
            return 1;
        }
        if (i == 180) {
            return 2;
        }
        if (i == 270) {
            return 3;
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("Invalid rotation: ", i));
    }

    public static final C2199Vd1 d() {
        C0556Fi1 c0556Fi1 = AbstractC4737i52.b;
        C2199Vd1 c2199Vd1 = (C2199Vd1) c0556Fi1.g();
        if (c2199Vd1 != null) {
            return c2199Vd1;
        }
        C2199Vd1 c2199Vd12 = new C2199Vd1(new SO[0]);
        c0556Fi1.x(c2199Vd12);
        return c2199Vd12;
    }

    public static final C2840aX e(InterfaceC0439Ef0 interfaceC0439Ef0) {
        C0556Fi1 c0556Fi1 = AbstractC4737i52.a;
        return new C2840aX(interfaceC0439Ef0, null);
    }

    public static final C2840aX f(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC4486h52 interfaceC4486h52) {
        C0556Fi1 c0556Fi1 = AbstractC4737i52.a;
        return new C2840aX(interfaceC0439Ef0, interfaceC4486h52);
    }

    public static final C3419cq1 g(Object obj, InterfaceC4486h52 interfaceC4486h52) {
        int i = S2.b;
        return new C3419cq1(obj, interfaceC4486h52);
    }

    public static /* synthetic */ C3419cq1 h(Object obj) {
        return g(obj, C7562tO2.d0);
    }

    public static final InterfaceC1367Nd1 i(TO to, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = g(obj, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean i = to.i(interfaceC0959Jf0);
        Object Q2 = to.Q();
        if (i || Q2 == c0767Hj0) {
            Q2 = new C4986j52(interfaceC0959Jf0, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, c0589Fq2);
        return interfaceC1367Nd1;
    }

    public static final InterfaceC1367Nd1 j(Object obj, Object obj2, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = g(obj, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        boolean i2 = to.i(interfaceC0959Jf0);
        Object Q2 = to.Q();
        if (i2 || Q2 == c0767Hj0) {
            Q2 = new C5237k52(interfaceC0959Jf0, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, obj2);
        return interfaceC1367Nd1;
    }

    public static final InterfaceC1367Nd1 k(Object obj, Object obj2, Object obj3, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = g(obj, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        boolean i2 = to.i(interfaceC0959Jf0);
        Object Q2 = to.Q();
        if (i2 || Q2 == c0767Hj0) {
            Q2 = new C5487l52(interfaceC0959Jf0, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        AbstractC6793qJ2.f(obj2, obj3, (InterfaceC0959Jf0) Q2, to);
        return interfaceC1367Nd1;
    }

    public static final InterfaceC1367Nd1 l(Object obj, Object[] objArr, InterfaceC0959Jf0 interfaceC0959Jf0, TO to) {
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = g(obj, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        boolean i = to.i(interfaceC0959Jf0);
        Object Q2 = to.Q();
        if (i || Q2 == c0767Hj0) {
            Q2 = new C5737m52(interfaceC0959Jf0, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        AbstractC6793qJ2.h(copyOf, (InterfaceC0959Jf0) Q2, to);
        return interfaceC1367Nd1;
    }

    public static final InterfaceC1367Nd1 m(Object obj, TO to) {
        Object Q = to.Q();
        if (Q == OO.a) {
            Q = g(obj, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        interfaceC1367Nd1.setValue(obj);
        return interfaceC1367Nd1;
    }

    public static final C1774Rb0 n(InterfaceC0439Ef0 interfaceC0439Ef0) {
        return new C1774Rb0(new C6487p52(interfaceC0439Ef0, null), 1);
    }
}

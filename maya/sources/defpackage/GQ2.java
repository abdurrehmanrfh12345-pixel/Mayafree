package defpackage;

/* loaded from: classes.dex */
public abstract class GQ2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    public static final InterfaceC1367Nd1 a(C7121rd1 c7121rd1, TO to, int i) {
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        boolean z = (((i & 14) ^ 6) > 4 && to.g(c7121rd1)) || (i & 6) == 4;
        Object Q2 = to.Q();
        if (z || Q2 == c0767Hj0) {
            Q2 = new C0427Ec0(c7121rd1, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, c7121rd1);
        return interfaceC1367Nd1;
    }
}

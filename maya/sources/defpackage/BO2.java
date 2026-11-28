package defpackage;

/* loaded from: classes.dex */
public abstract class BO2 {
    public static final long[] a = {2000, 5000, 15000, 60000};
    public static C1854Rv0 b;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(AbstractC0112Bb1 abstractC0112Bb1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        C4641hi1 c4641hi1 = abstractC0112Bb1.T;
        if (c4641hi1 == null) {
            c4641hi1 = new C4641hi1((InterfaceC4390gi1) abstractC0112Bb1);
            abstractC0112Bb1.T = c4641hi1;
        }
        ((C4105fa) AbstractC4793iJ2.h(abstractC0112Bb1)).getSnapshotObserver().a(c4641hi1, C0644Ge1.h0, interfaceC0439Ef0);
    }

    public static final C3651dl2 b(TO to) {
        InterfaceC0119Bd0 interfaceC0119Bd0 = (InterfaceC0119Bd0) to.l(AbstractC3560dP.i);
        PW pw = (PW) to.l(AbstractC3560dP.f);
        HD0 hd0 = (HD0) to.l(AbstractC3560dP.l);
        boolean g = to.g(interfaceC0119Bd0) | to.g(pw) | to.g(hd0) | to.e(8);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new C3651dl2(interfaceC0119Bd0, pw, hd0, 8);
            to.l0(Q);
        }
        return (C3651dl2) Q;
    }
}

package defpackage;

/* renamed from: kZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5357kZ2 {
    public static C1854Rv0 a;

    public static final void a(C5802mM c5802mM, TO to, int i) {
        int i2;
        int i3 = 4;
        to.d0(674185128);
        if ((i & 6) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            PD1 pd1 = AbstractC4557hN1.a;
            InterfaceC4055fN1 interfaceC4055fN1 = (InterfaceC4055fN1) to.l(pd1);
            Object[] objArr = {interfaceC4055fN1};
            MF0 mf0 = MF0.P;
            LF0 lf0 = new LF0(interfaceC4055fN1, 1);
            C4275gF2 c4275gF2 = AbstractC8057vN1.a;
            C4275gF2 c4275gF22 = new C4275gF2(15, mf0, lf0);
            boolean i4 = to.i(interfaceC4055fN1);
            Object Q = to.Q();
            if (i4 || Q == OO.a) {
                Q = new C7450sx0(interfaceC4055fN1, i3);
                to.l0(Q);
            }
            Object obj = (NF0) AbstractC9098zX2.b(objArr, c4275gF22, (InterfaceC0439Ef0) Q, to, 0, 4);
            AbstractC8466x03.a(pd1.a(obj), AbstractC1416Np2.o(1863926504, to, new K8(16, obj, c5802mM)), to, 56);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new OF0(c5802mM, i, 0);
        }
    }

    public static final Object b(InterfaceC5580lT interfaceC5580lT, Object obj, Object obj2, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        Object j;
        Object i = PP2.i(interfaceC5580lT, obj2);
        try {
            C8748y82 c8748y82 = new C8748y82(cs, interfaceC5580lT);
            if (interfaceC0959Jf0 instanceof AbstractC8163vo) {
                AbstractC1416Np2.h(2, interfaceC0959Jf0);
                j = interfaceC0959Jf0.j(obj, c8748y82);
            } else {
                j = UX2.d(c8748y82, interfaceC0959Jf0, obj);
            }
            PP2.g(interfaceC5580lT, i);
            return j;
        } catch (Throwable th) {
            PP2.g(interfaceC5580lT, i);
            throw th;
        }
    }
}

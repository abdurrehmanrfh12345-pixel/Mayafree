package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* renamed from: mP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC5814mP {
    static void q(C0120Bd1 c0120Bd1, InterfaceC5814mP interfaceC5814mP, InterfaceC5814mP interfaceC5814mP2, C2641Zk c2641Zk) {
        if (!Objects.equals(c2641Zk, InterfaceC4186fu0.t)) {
            c0120Bd1.o(c2641Zk, interfaceC5814mP2.b(c2641Zk), interfaceC5814mP2.h(c2641Zk));
            return;
        }
        C5546lK1 c5546lK1 = (C5546lK1) interfaceC5814mP2.d(c2641Zk, null);
        C5546lK1 c5546lK12 = (C5546lK1) interfaceC5814mP.d(c2641Zk, null);
        EnumC5564lP b = interfaceC5814mP2.b(c2641Zk);
        if (c5546lK1 != null) {
            if (c5546lK12 != null) {
                q13 q13Var = c5546lK1.a;
                if (q13Var == null) {
                    q13Var = c5546lK12.a;
                }
                C5796mK1 c5796mK1 = c5546lK1.b;
                if (c5796mK1 == null) {
                    c5796mK1 = c5546lK12.b;
                }
                int i = c5546lK1.c;
                if (i == 0) {
                    i = c5546lK12.c;
                }
                c5546lK12 = new C5546lK1(q13Var, c5796mK1, i);
            }
            c0120Bd1.o(c2641Zk, b, c5546lK1);
        }
        c5546lK1 = c5546lK12;
        c0120Bd1.o(c2641Zk, b, c5546lK1);
    }

    static C7411sn1 t(InterfaceC5814mP interfaceC5814mP, InterfaceC5814mP interfaceC5814mP2) {
        if (interfaceC5814mP == null && interfaceC5814mP2 == null) {
            return C7411sn1.P;
        }
        C0120Bd1 m = interfaceC5814mP2 != null ? C0120Bd1.m(interfaceC5814mP2) : C0120Bd1.g();
        if (interfaceC5814mP != null) {
            Iterator it = interfaceC5814mP.f().iterator();
            while (it.hasNext()) {
                q(m, interfaceC5814mP2, interfaceC5814mP, (C2641Zk) it.next());
            }
        }
        return C7411sn1.e(m);
    }

    boolean a(C2641Zk c2641Zk);

    EnumC5564lP b(C2641Zk c2641Zk);

    Object d(C2641Zk c2641Zk, Object obj);

    Set f();

    Object h(C2641Zk c2641Zk);

    Set i(C2641Zk c2641Zk);

    Object j(C2641Zk c2641Zk, EnumC5564lP enumC5564lP);

    void k(C0922Iw c0922Iw);
}

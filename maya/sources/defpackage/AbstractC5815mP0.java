package defpackage;

import java.util.Set;
import java.util.concurrent.CancellationException;

/* renamed from: mP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5815mP0 {
    public static volatile ScheduledExecutorServiceC3653dm0 a;
    public static final C1779Rc1 b = new C1779Rc1(20);

    public static final AS a(InterfaceC5580lT interfaceC5580lT) {
        if (interfaceC5580lT.P(C1779Rc1.S) == null) {
            interfaceC5580lT = interfaceC5580lT.I(AbstractC3599dY2.a());
        }
        return new AS(interfaceC5580lT);
    }

    public static final void b(InterfaceC7329sT interfaceC7329sT, CancellationException cancellationException) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC7329sT.i().P(C1779Rc1.S);
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC7329sT).toString());
        }
    }

    public static final Object c(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        PO1 po1 = new PO1(cs, cs.h());
        return DQ2.j(po1, po1, interfaceC0959Jf0);
    }

    public static final boolean d(InterfaceC7329sT interfaceC7329sT) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC7329sT.i().P(C1779Rc1.S);
        if (interfaceC1974Sz0 != null) {
            return interfaceC1974Sz0.c();
        }
        return true;
    }

    public static Object e(C7680ts0 c7680ts0, String str, int i, Set set, Long l, DS ds) {
        c7680ts0.getClass();
        return KX2.h(c7680ts0.f, new C6431os0(c7680ts0, str, true, l, set, i, null), ds);
    }
}

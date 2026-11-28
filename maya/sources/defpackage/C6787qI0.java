package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: qI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6787qI0 implements InterfaceC8786yI0 {
    public final C6484p5 N;
    public final InterfaceC9036zI0 O;

    public C6787qI0(InterfaceC9036zI0 interfaceC9036zI0, C6484p5 c6484p5) {
        this.O = interfaceC9036zI0;
        this.N = c6484p5;
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_DESTROY)
    public void onDestroy(InterfaceC9036zI0 interfaceC9036zI0) {
        C6484p5 c6484p5 = this.N;
        synchronized (c6484p5.b) {
            try {
                C6787qI0 o = c6484p5.o(interfaceC9036zI0);
                if (o == null) {
                    return;
                }
                c6484p5.B(interfaceC9036zI0);
                Iterator it = ((Set) ((HashMap) c6484p5.d).get(o)).iterator();
                while (it.hasNext()) {
                    ((HashMap) c6484p5.c).remove((C6152nl) it.next());
                }
                ((HashMap) c6484p5.d).remove(o);
                o.O.f().f(o);
            } finally {
            }
        }
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_START)
    public void onStart(InterfaceC9036zI0 interfaceC9036zI0) {
        this.N.A(interfaceC9036zI0);
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_STOP)
    public void onStop(InterfaceC9036zI0 interfaceC9036zI0) {
        this.N.B(interfaceC9036zI0);
    }
}

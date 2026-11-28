package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* loaded from: classes.dex */
public final class NF0 implements InterfaceC4055fN1, InterfaceC3053bN1 {
    public final InterfaceC4055fN1 a;
    public final C3419cq1 b;
    public final LinkedHashSet c;

    public NF0(InterfaceC4055fN1 interfaceC4055fN1, Map map) {
        LF0 lf0 = new LF0(interfaceC4055fN1, 0);
        C3356ca2 c3356ca2 = AbstractC4557hN1.a;
        this.a = new C4306gN1(map, lf0);
        this.b = AbstractC6217o03.g(null, C7562tO2.d0);
        this.c = new LinkedHashSet();
    }

    @Override // defpackage.InterfaceC4055fN1
    public final InterfaceC3804eN1 a(String str, InterfaceC0439Ef0 interfaceC0439Ef0) {
        return this.a.a(str, interfaceC0439Ef0);
    }

    @Override // defpackage.InterfaceC4055fN1
    public final boolean b(Object obj) {
        return this.a.b(obj);
    }

    @Override // defpackage.InterfaceC4055fN1
    public final Map c() {
        InterfaceC3053bN1 interfaceC3053bN1 = (InterfaceC3053bN1) this.b.getValue();
        if (interfaceC3053bN1 != null) {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                interfaceC3053bN1.f(it.next());
            }
        }
        return this.a.c();
    }

    @Override // defpackage.InterfaceC4055fN1
    public final Object d(String str) {
        return this.a.d(str);
    }

    @Override // defpackage.InterfaceC3053bN1
    public final void e(Object obj, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-697180401);
        if ((i & 6) == 0) {
            i2 = (to.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(this) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            InterfaceC3053bN1 interfaceC3053bN1 = (InterfaceC3053bN1) this.b.getValue();
            if (interfaceC3053bN1 == null) {
                throw new IllegalArgumentException("null wrappedHolder".toString());
            }
            interfaceC3053bN1.e(obj, c5802mM, to, i2 & 126);
            boolean i3 = to.i(this) | to.i(obj);
            Object Q = to.Q();
            if (i3 || Q == OO.a) {
                Q = new C80(10, this, obj);
                to.l0(Q);
            }
            AbstractC6793qJ2.b(obj, (InterfaceC0543Ff0) Q, to);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) this, obj, (Object) c5802mM, i, 24);
        }
    }

    @Override // defpackage.InterfaceC3053bN1
    public final void f(Object obj) {
        InterfaceC3053bN1 interfaceC3053bN1 = (InterfaceC3053bN1) this.b.getValue();
        if (interfaceC3053bN1 == null) {
            throw new IllegalArgumentException("null wrappedHolder".toString());
        }
        interfaceC3053bN1.f(obj);
    }
}

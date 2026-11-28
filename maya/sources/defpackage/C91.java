package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class C91 extends AbstractC3195bx {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C91(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.AbstractC3195bx
    public final void b(InterfaceC4197fx interfaceC4197fx) {
        switch (this.a) {
            case 0:
                D91 d91 = (D91) this.b;
                synchronized (d91.N) {
                    try {
                        if (d91.R) {
                            return;
                        }
                        d91.V.put(interfaceC4197fx.e(), new C4448gx(interfaceC4197fx));
                        d91.h();
                        return;
                    } finally {
                    }
                }
            default:
                Iterator it = ((C1960Sv2) this.b).N.iterator();
                while (it.hasNext()) {
                    C4836iU1 c4836iU1 = ((AbstractC5933ms2) it.next()).l;
                    Iterator it2 = c4836iU1.f.e.iterator();
                    while (it2.hasNext()) {
                        ((AbstractC3195bx) it2.next()).b(new E7(interfaceC4197fx, -1L, c4836iU1.f.g));
                    }
                }
                return;
        }
    }
}

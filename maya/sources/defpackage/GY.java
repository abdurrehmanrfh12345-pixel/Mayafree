package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class GY extends AbstractC2706a0 {
    public final Iterator P;
    public final InterfaceC0543Ff0 Q;
    public final HashSet R;

    public GY(Iterator it) {
        C3315cQ1 c3315cQ1 = C3315cQ1.q0;
        this.P = it;
        this.Q = c3315cQ1;
        this.R = new HashSet();
    }

    @Override // defpackage.AbstractC2706a0
    public final void a() {
        Object next;
        do {
            Iterator it = this.P;
            if (!it.hasNext()) {
                this.N = 3;
                return;
            } else {
                next = it.next();
            }
        } while (!this.R.add(this.Q.l(next)));
        this.O = next;
        this.N = 1;
    }
}

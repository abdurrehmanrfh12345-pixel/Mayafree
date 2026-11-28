package defpackage;

import java.util.List;
import java.util.ListIterator;

/* renamed from: Af1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0024Af1 {
    public C2307We1 a;
    public boolean b;

    public abstract AbstractC3876ef1 a();

    public final C2307We1 b() {
        C2307We1 c2307We1 = this.a;
        if (c2307We1 != null) {
            return c2307We1;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public AbstractC3876ef1 c(AbstractC3876ef1 abstractC3876ef1) {
        return abstractC3876ef1;
    }

    public void d(List list, C6380of1 c6380of1) {
        C2394Xa0 c2394Xa0 = new C2394Xa0(new C2498Ya0(new C0893Io2(new C6390oi(list, 1), new C2893ak0(this, c6380of1)), false, C3315cQ1.r0));
        while (c2394Xa0.hasNext()) {
            b().f((C1995Te1) c2394Xa0.next());
        }
    }

    public void e(C1995Te1 c1995Te1, boolean z) {
        List list = (List) b().e.N.getValue();
        if (!list.contains(c1995Te1)) {
            throw new IllegalStateException(("popBackStack was called with " + c1995Te1 + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C1995Te1 c1995Te12 = null;
        while (f()) {
            c1995Te12 = (C1995Te1) listIterator.previous();
            if (TX2.b(c1995Te12, c1995Te1)) {
                break;
            }
        }
        if (c1995Te12 != null) {
            b().c(c1995Te12, z);
        }
    }

    public boolean f() {
        return true;
    }
}

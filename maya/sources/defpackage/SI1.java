package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class SI1 {
    public final HashMap a = new HashMap();

    public SI1(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            RI1 ri1 = (RI1) it.next();
            HashMap hashMap = this.a;
            ri1.getClass();
            hashMap.put(AbstractC7583tU.class, ri1.a);
        }
    }

    public void a(long j) {
        this.a.remove(Long.valueOf(j));
    }

    public SI1() {
    }
}

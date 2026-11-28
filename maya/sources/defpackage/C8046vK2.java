package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* renamed from: vK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8046vK2 extends AbstractC7546tK2 implements Serializable {
    public final transient Map P;
    public transient int Q;

    public C8046vK2() {
        UK2 uk2 = new UK2();
        if (!uk2.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.P = uk2;
    }

    public final C5046jK2 c(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new C5046jK2(this, obj, list, null) : new C5046jK2(this, obj, list, null);
    }

    public final void d() {
        Map map = this.P;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.Q = 0;
    }

    public final boolean e(Object obj, Long l) {
        Map map = this.P;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(l)) {
                return false;
            }
            this.Q++;
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        if (!arrayList.add(l)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.Q++;
        map.put(obj, arrayList);
        return true;
    }
}

package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: classes.dex */
public final class TJ2 extends AbstractMap {
    public transient PJ2 N;
    public transient RK2 O;
    public final transient Map P;
    public final /* synthetic */ C8046vK2 Q;

    public TJ2(C8046vK2 c8046vK2, Map map) {
        this.Q = c8046vK2;
        this.P = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5046jK2 get(Object obj) {
        Object obj2;
        Map map = this.P;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        C8046vK2 c8046vK2 = this.Q;
        c8046vK2.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new C5046jK2(c8046vK2, obj, list, null) : new C5046jK2(c8046vK2, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C8046vK2 c8046vK2 = this.Q;
        Map map = c8046vK2.P;
        Map map2 = this.P;
        if (map2 == map) {
            c8046vK2.d();
            return;
        }
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Collection collection = (Collection) entry.getValue();
            Object key = entry.getKey();
            new C3797eL2(key, c8046vK2.c(key, (Collection) entry.getValue()));
            RU2.i("no calls to next() since the last call to remove()", collection != null);
            it.remove();
            c8046vK2.Q -= collection.size();
            collection.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.P;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        PJ2 pj2 = this.N;
        if (pj2 != null) {
            return pj2;
        }
        PJ2 pj22 = new PJ2(this);
        this.N = pj22;
        return pj22;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.P.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.P.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.Q.b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.P.remove(obj);
        if (collection == null) {
            return null;
        }
        C8046vK2 c8046vK2 = this.Q;
        c8046vK2.getClass();
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(collection);
        c8046vK2.Q -= collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.P.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.P.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        RK2 rk2 = this.O;
        if (rk2 != null) {
            return rk2;
        }
        RK2 rk22 = new RK2(this);
        this.O = rk22;
        return rk22;
    }
}

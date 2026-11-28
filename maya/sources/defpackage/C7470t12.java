package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: t12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7470t12 extends AbstractMap {
    public static final /* synthetic */ int T = 0;
    public final int N;
    public boolean Q;
    public volatile C4137fi R;
    public List O = Collections.emptyList();
    public Map P = Collections.emptyMap();
    public Map S = Collections.emptyMap();

    public C7470t12(int i) {
        this.N = i;
    }

    public final int a(Comparable comparable) {
        int i;
        int size = this.O.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((C8220w12) this.O.get(i2)).N);
            if (compareTo > 0) {
                i = size + 1;
                return -i;
            }
            if (compareTo == 0) {
                return i2;
            }
        }
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int compareTo2 = comparable.compareTo(((C8220w12) this.O.get(i4)).N);
            if (compareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        i = i3 + 1;
        return -i;
    }

    public final void b() {
        if (this.Q) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.O.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.O.isEmpty()) {
            this.O.clear();
        }
        if (this.P.isEmpty()) {
            return;
        }
        this.P.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.P.containsKey(comparable);
    }

    public final Iterable d() {
        return this.P.isEmpty() ? AbstractC4817iP2.b : this.P.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.P.isEmpty() && !(this.P instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.P = treeMap;
            this.S = treeMap.descendingMap();
        }
        return (SortedMap) this.P;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.R == null) {
            this.R = new C4137fi(this, 1);
        }
        return this.R;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7470t12)) {
            return super.equals(obj);
        }
        C7470t12 c7470t12 = (C7470t12) obj;
        int size = size();
        if (size != c7470t12.size()) {
            return false;
        }
        int size2 = this.O.size();
        if (size2 != c7470t12.O.size()) {
            return entrySet().equals(c7470t12.entrySet());
        }
        for (int i = 0; i < size2; i++) {
            if (!c(i).equals(c7470t12.c(i))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.P.equals(c7470t12.P);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a = a(comparable);
        if (a >= 0) {
            return ((C8220w12) this.O.get(a)).setValue(obj);
        }
        b();
        boolean isEmpty = this.O.isEmpty();
        int i = this.N;
        if (isEmpty && !(this.O instanceof ArrayList)) {
            this.O = new ArrayList(i);
        }
        int i2 = -(a + 1);
        if (i2 >= i) {
            return e().put(comparable, obj);
        }
        if (this.O.size() == i) {
            C8220w12 c8220w12 = (C8220w12) this.O.remove(i - 1);
            e().put(c8220w12.N, c8220w12.O);
        }
        this.O.add(i2, new C8220w12(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a = a(comparable);
        return a >= 0 ? ((C8220w12) this.O.get(a)).O : this.P.get(comparable);
    }

    public final Object h(int i) {
        b();
        Object obj = ((C8220w12) this.O.remove(i)).O;
        if (!this.P.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.O;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C8220w12(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.O.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((C8220w12) this.O.get(i2)).hashCode();
        }
        return this.P.size() > 0 ? i + this.P.hashCode() : i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a = a(comparable);
        if (a >= 0) {
            return h(a);
        }
        if (this.P.isEmpty()) {
            return null;
        }
        return this.P.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.P.size() + this.O.size();
    }
}

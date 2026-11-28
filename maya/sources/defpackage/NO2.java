package defpackage;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class NO2 extends AbstractMap {
    public static final /* synthetic */ int T = 0;
    public Object[] N;
    public int O;
    public boolean Q;
    public volatile C4137fi R;
    public Map P = Collections.emptyMap();
    public Map S = Collections.emptyMap();

    public final int a() {
        return this.O;
    }

    public final Set b() {
        return this.P.isEmpty() ? Collections.emptySet() : this.P.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        i();
        int e = e(comparable);
        if (e >= 0) {
            return ((QO2) this.N[e]).setValue(obj);
        }
        i();
        if (this.N == null) {
            this.N = new Object[16];
        }
        int i = -(e + 1);
        if (i >= 16) {
            return h().put(comparable, obj);
        }
        if (this.O == 16) {
            QO2 qo2 = (QO2) this.N[15];
            this.O = 15;
            h().put(qo2.N, qo2.O);
        }
        Object[] objArr = this.N;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.N[i] = new QO2(this, comparable, obj);
        this.O++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        i();
        if (this.O != 0) {
            this.N = null;
            this.O = 0;
        }
        if (this.P.isEmpty()) {
            return;
        }
        this.P.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.P.containsKey(comparable);
    }

    public final QO2 d(int i) {
        if (i < this.O) {
            return (QO2) this.N[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public final int e(Comparable comparable) {
        int i = this.O;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((QO2) this.N[i2]).N);
            if (compareTo > 0) {
                return -(i + 1);
            }
            if (compareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int compareTo2 = comparable.compareTo(((QO2) this.N[i4]).N);
            if (compareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.R == null) {
            this.R = new C4137fi(this, 2);
        }
        return this.R;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NO2)) {
            return super.equals(obj);
        }
        NO2 no2 = (NO2) obj;
        int size = size();
        if (size != no2.size()) {
            return false;
        }
        int i = this.O;
        if (i != no2.O) {
            return entrySet().equals(no2.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!d(i2).equals(no2.d(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.P.equals(no2.P);
        }
        return true;
    }

    public final Object f(int i) {
        i();
        Object[] objArr = this.N;
        Object obj = ((QO2) objArr[i]).O;
        System.arraycopy(objArr, i + 1, objArr, i, (this.O - i) - 1);
        this.O--;
        if (!this.P.isEmpty()) {
            Iterator it = h().entrySet().iterator();
            Object[] objArr2 = this.N;
            int i2 = this.O;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new QO2(this, (Comparable) entry.getKey(), entry.getValue());
            this.O++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int e = e(comparable);
        return e >= 0 ? ((QO2) this.N[e]).O : this.P.get(comparable);
    }

    public final SortedMap h() {
        i();
        if (this.P.isEmpty() && !(this.P instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.P = treeMap;
            this.S = treeMap.descendingMap();
        }
        return (SortedMap) this.P;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.O;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += this.N[i3].hashCode();
        }
        return this.P.size() > 0 ? this.P.hashCode() + i2 : i2;
    }

    public final void i() {
        if (this.Q) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        i();
        Comparable comparable = (Comparable) obj;
        int e = e(comparable);
        if (e >= 0) {
            return f(e);
        }
        if (this.P.isEmpty()) {
            return null;
        }
        return this.P.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.P.size() + this.O;
    }
}

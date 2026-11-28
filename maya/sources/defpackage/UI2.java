package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class UI2 extends GI2 {
    public final transient C3789eJ2 P;
    public final transient Object[] Q;
    public final transient int R;

    public UI2(C3789eJ2 c3789eJ2, Object[] objArr, int i) {
        this.P = c3789eJ2;
        this.Q = objArr;
        this.R = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.P.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC5289kI2
    public final int d(Object[] objArr) {
        AbstractC8288wI2 abstractC8288wI2 = this.O;
        if (abstractC8288wI2 == null) {
            abstractC8288wI2 = new QI2(this);
            this.O = abstractC8288wI2;
        }
        return abstractC8288wI2.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC8288wI2 abstractC8288wI2 = this.O;
        if (abstractC8288wI2 == null) {
            abstractC8288wI2 = new QI2(this);
            this.O = abstractC8288wI2;
        }
        return abstractC8288wI2.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.R;
    }
}

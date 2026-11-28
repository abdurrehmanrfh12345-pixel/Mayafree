package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: a13, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2715a13 extends XY2 {
    public final transient C3050bM2 P;
    public final transient Object[] Q;
    public final transient int R = 1;

    public C2715a13(C3050bM2 c3050bM2, Object[] objArr) {
        this.P = c3050bM2;
        this.Q = objArr;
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

    @Override // defpackage.AbstractC7586tU2
    public final int d(Object[] objArr) {
        AbstractC8098vX2 abstractC8098vX2 = this.O;
        if (abstractC8098vX2 == null) {
            abstractC8098vX2 = new B03(this);
            this.O = abstractC8098vX2;
        }
        return abstractC8098vX2.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC8098vX2 abstractC8098vX2 = this.O;
        if (abstractC8098vX2 == null) {
            abstractC8098vX2 = new B03(this);
            this.O = abstractC8098vX2;
        }
        return abstractC8098vX2.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.R;
    }
}

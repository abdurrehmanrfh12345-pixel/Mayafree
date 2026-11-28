package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class VL2 extends AbstractC7550tL2 {
    public final transient C3050bM2 P;
    public final transient Object[] Q;
    public final transient int R = 1;

    public VL2(C3050bM2 c3050bM2, Object[] objArr) {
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

    @Override // defpackage.AbstractC3046bL2
    public final int d(Object[] objArr, int i) {
        AbstractC6051nL2 abstractC6051nL2 = this.O;
        if (abstractC6051nL2 == null) {
            abstractC6051nL2 = new TL2(this);
            this.O = abstractC6051nL2;
        }
        return abstractC6051nL2.d(objArr, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC6051nL2 abstractC6051nL2 = this.O;
        if (abstractC6051nL2 == null) {
            abstractC6051nL2 = new TL2(this);
            this.O = abstractC6051nL2;
        }
        return abstractC6051nL2.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.R;
    }
}

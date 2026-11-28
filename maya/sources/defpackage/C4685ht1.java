package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: ht1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4685ht1 extends AbstractC4961j0 {
    public final /* synthetic */ int N;
    public final C4183ft1 O;

    public /* synthetic */ C4685ht1(int i, C4183ft1 c4183ft1) {
        this.N = i;
        this.O = c4183ft1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.N) {
            case 0:
                this.O.clear();
                return;
            default:
                this.O.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.N) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                C4183ft1 c4183ft1 = this.O;
                Object obj2 = c4183ft1.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c4183ft1.containsKey(entry.getKey());
            default:
                return this.O.containsKey(obj);
        }
    }

    @Override // defpackage.AbstractC4961j0
    public final int d() {
        switch (this.N) {
            case 0:
                C4183ft1 c4183ft1 = this.O;
                c4183ft1.getClass();
                return c4183ft1.S;
            default:
                C4183ft1 c4183ft12 = this.O;
                c4183ft12.getClass();
                return c4183ft12.S;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                return new C4934it1(this.O);
            default:
                AbstractC6671pp2[] abstractC6671pp2Arr = new AbstractC6671pp2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC6671pp2Arr[i] = new C6921qp2(1);
                }
                return new C4434gt1(this.O, abstractC6671pp2Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.N) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                    return this.O.remove(entry.getKey(), entry.getValue());
                }
                return false;
            default:
                C4183ft1 c4183ft1 = this.O;
                if (!c4183ft1.containsKey(obj)) {
                    return false;
                }
                c4183ft1.remove(obj);
                return true;
        }
    }
}

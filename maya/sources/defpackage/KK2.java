package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class KK2 extends AbstractSet {
    public final /* synthetic */ int N;
    public final /* synthetic */ UK2 O;

    public /* synthetic */ KK2(UK2 uk2, int i) {
        this.N = i;
        this.O = uk2;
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
                UK2 uk2 = this.O;
                Map d = uk2.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int i = uk2.i(entry.getKey());
                    if (i != -1 && PU2.d(uk2.c()[i], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.O.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                UK2 uk2 = this.O;
                Map d = uk2.d();
                return d != null ? d.entrySet().iterator() : new C9046zK2(uk2, 1);
            default:
                UK2 uk22 = this.O;
                Map d2 = uk22.d();
                return d2 != null ? d2.keySet().iterator() : new C9046zK2(uk22, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.N) {
            case 0:
                UK2 uk2 = this.O;
                Map d = uk2.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!uk2.f()) {
                        int h = uk2.h();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = uk2.N;
                        Objects.requireNonNull(obj2);
                        int j = VU2.j(key, value, h, obj2, uk2.a(), uk2.b(), uk2.c());
                        if (j != -1) {
                            uk2.e(j, h);
                            uk2.S--;
                            uk2.R += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                UK2 uk22 = this.O;
                Map d2 = uk22.d();
                return d2 != null ? d2.keySet().remove(obj) : uk22.k(obj) != UK2.W;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.N) {
            case 0:
                return this.O.size();
            default:
                return this.O.size();
        }
    }
}

package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: fi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4137fi extends AbstractSet {
    public final /* synthetic */ int N;
    public final /* synthetic */ Map O;

    public /* synthetic */ C4137fi(Map map, int i) {
        this.N = i;
        this.O = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.N) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((C7470t12) this.O).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((NO2) this.O).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.N) {
            case 1:
                ((C7470t12) this.O).clear();
                return;
            case 2:
                ((NO2) this.O).clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.N) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((C7470t12) this.O).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((NO2) this.O).get(entry2.getKey());
                Object value2 = entry2.getValue();
                boolean z = true;
                if (obj3 != value2) {
                    if (obj3 == null) {
                        z = false;
                    } else if (!obj3.equals(value2)) {
                        return false;
                    }
                }
                return z;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.N) {
            case 0:
                return new C4889ii((C5390ki) this.O);
            case 1:
                return new C8470x12((C7470t12) this.O, 0);
            default:
                return new C8470x12((NO2) this.O, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.N) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((C7470t12) this.O).remove(entry.getKey());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((NO2) this.O).remove(entry2.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.N) {
            case 0:
                return ((C5390ki) this.O).P;
            case 1:
                return ((C7470t12) this.O).size();
            default:
                return ((NO2) this.O).size();
        }
    }
}

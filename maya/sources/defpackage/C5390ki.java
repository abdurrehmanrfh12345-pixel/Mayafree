package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: ki, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5390ki extends ZY1 implements Map {
    public C4137fi Q;
    public C4639hi R;
    public C5139ji S;

    @Override // java.util.Map
    public final Set entrySet() {
        C4137fi c4137fi = this.Q;
        if (c4137fi != null) {
            return c4137fi;
        }
        C4137fi c4137fi2 = new C4137fi(this, 0);
        this.Q = c4137fi2;
        return c4137fi2;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.P;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.P;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C4639hi c4639hi = this.R;
        if (c4639hi != null) {
            return c4639hi;
        }
        C4639hi c4639hi2 = new C4639hi(this);
        this.R = c4639hi2;
        return c4639hi2;
    }

    public final boolean l(Collection collection) {
        int i = this.P;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(e(i2))) {
                f(i2);
            }
        }
        return i != this.P;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.P;
        int i = this.P;
        int[] iArr = this.N;
        if (iArr.length < size) {
            this.N = Arrays.copyOf(iArr, size);
            this.O = Arrays.copyOf(this.O, size * 2);
        }
        if (this.P != i) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C5139ji c5139ji = this.S;
        if (c5139ji != null) {
            return c5139ji;
        }
        C5139ji c5139ji2 = new C5139ji(this);
        this.S = c5139ji2;
        return c5139ji2;
    }
}

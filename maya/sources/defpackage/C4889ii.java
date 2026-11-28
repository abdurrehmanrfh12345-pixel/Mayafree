package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: ii, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4889ii implements Iterator, Map.Entry {
    public int N;
    public int O = -1;
    public boolean P;
    public final /* synthetic */ C5390ki Q;

    public C4889ii(C5390ki c5390ki) {
        this.Q = c5390ki;
        this.N = c5390ki.P - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.P) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i = this.O;
        C5390ki c5390ki = this.Q;
        return TX2.b(key, c5390ki.e(i)) && TX2.b(entry.getValue(), c5390ki.i(this.O));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.P) {
            return this.Q.e(this.O);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.P) {
            return this.Q.i(this.O);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O < this.N;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.P) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i = this.O;
        C5390ki c5390ki = this.Q;
        Object e = c5390ki.e(i);
        Object i2 = c5390ki.i(this.O);
        return (e == null ? 0 : e.hashCode()) ^ (i2 != null ? i2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.O++;
        this.P = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.P) {
            throw new IllegalStateException();
        }
        this.Q.f(this.O);
        this.O--;
        this.N--;
        this.P = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.P) {
            return this.Q.h(this.O, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}

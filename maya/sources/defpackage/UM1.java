package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class UM1 implements Map.Entry {
    public final Object N;
    public final Object O;
    public UM1 P;
    public UM1 Q;

    public UM1(Object obj, Object obj2) {
        this.N = obj;
        this.O = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UM1)) {
            return false;
        }
        UM1 um1 = (UM1) obj;
        return this.N.equals(um1.N) && this.O.equals(um1.O);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.N;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.N.hashCode() ^ this.O.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.N + "=" + this.O;
    }
}

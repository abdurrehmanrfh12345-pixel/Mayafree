package defpackage;

import java.util.Map;

/* renamed from: w12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8220w12 implements Map.Entry, Comparable {
    public final Comparable N;
    public Object O;
    public final /* synthetic */ C7470t12 P;

    public C8220w12(C7470t12 c7470t12, Comparable comparable, Object obj) {
        this.P = c7470t12;
        this.N = comparable;
        this.O = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.N.compareTo(((C8220w12) obj).N);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.N;
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.O;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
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
        Comparable comparable = this.N;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.O;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.P.b();
        Object obj2 = this.O;
        this.O = obj;
        return obj2;
    }

    public final String toString() {
        return this.N + "=" + this.O;
    }
}

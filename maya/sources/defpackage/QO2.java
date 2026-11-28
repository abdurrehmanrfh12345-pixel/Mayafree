package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class QO2 implements Map.Entry, Comparable {
    public final Comparable N;
    public Object O;
    public final /* synthetic */ NO2 P;

    public QO2(NO2 no2, Comparable comparable, Object obj) {
        this.P = no2;
        this.N = comparable;
        this.O = obj;
    }

    public final Comparable a() {
        return this.N;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.N.compareTo(((QO2) obj).N);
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
    public final /* synthetic */ Object getKey() {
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
        this.P.i();
        Object obj2 = this.O;
        this.O = obj;
        return obj2;
    }

    public final String toString() {
        return AbstractC3830eU.j(String.valueOf(this.N), "=", String.valueOf(this.O));
    }
}

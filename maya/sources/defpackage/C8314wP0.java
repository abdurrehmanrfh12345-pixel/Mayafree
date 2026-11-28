package defpackage;

import java.util.Map;

/* renamed from: wP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C8314wP0 implements Map.Entry, PA0 {
    public final Object N;
    public final Object O;

    public C8314wP0(Object obj, Object obj2) {
        this.N = obj;
        this.O = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && TX2.b(entry.getKey(), this.N) && TX2.b(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.N;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.N;
        int hashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.N);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}

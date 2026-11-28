package defpackage;

import java.util.Map;

/* renamed from: rP0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7064rP0 implements Map.Entry, SA0 {
    public final C7314sP0 N;
    public final int O;

    public C7064rP0(C7314sP0 c7314sP0, int i) {
        this.N = c7314sP0;
        this.O = i;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (TX2.b(entry.getKey(), getKey()) && TX2.b(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.N.N[this.O];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.N.O[this.O];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C7314sP0 c7314sP0 = this.N;
        c7314sP0.c();
        Object[] objArr = c7314sP0.O;
        if (objArr == null) {
            int length = c7314sP0.N.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            c7314sP0.O = objArr;
        }
        int i = this.O;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}

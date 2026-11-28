package defpackage;

import java.util.Map;

/* renamed from: nK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6047nK2 implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (PU2.d(getKey(), entry.getKey()) && PU2.d(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public final String toString() {
        return AbstractC3830eU.j(String.valueOf(getKey()), "=", String.valueOf(getValue()));
    }
}

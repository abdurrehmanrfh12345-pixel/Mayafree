package defpackage;

import java.util.Map;

/* renamed from: eJ0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3787eJ0 implements Map.Entry {
    public C3787eJ0 N;
    public C3787eJ0 O;
    public C3787eJ0 P;
    public C3787eJ0 Q;
    public C3787eJ0 R;
    public final Object S;
    public Object T;
    public int U;

    public C3787eJ0() {
        this.S = null;
        this.R = this;
        this.Q = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.S;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.T;
        if (obj3 == null) {
            if (entry.getValue() != null) {
                return false;
            }
        } else if (!obj3.equals(entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.T;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.S;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.T;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.T;
        this.T = obj;
        return obj2;
    }

    public final String toString() {
        return this.S + "=" + this.T;
    }

    public C3787eJ0(C3787eJ0 c3787eJ0, Object obj, C3787eJ0 c3787eJ02, C3787eJ0 c3787eJ03) {
        this.N = c3787eJ0;
        this.S = obj;
        this.U = 1;
        this.Q = c3787eJ02;
        this.R = c3787eJ03;
        c3787eJ03.Q = this;
        c3787eJ02.R = this;
    }
}

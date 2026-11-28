package defpackage;

import java.io.Serializable;

/* renamed from: Qp1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1727Qp1 implements Serializable {
    public final Object N;
    public final Object O;

    public C1727Qp1(Object obj, Object obj2) {
        this.N = obj;
        this.O = obj2;
    }

    public final Object a() {
        return this.N;
    }

    public final Object b() {
        return this.O;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1727Qp1)) {
            return false;
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
        return TX2.b(this.N, c1727Qp1.N) && TX2.b(this.O, c1727Qp1.O);
    }

    public final int hashCode() {
        Object obj = this.N;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.O;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.N + ", " + this.O + ')';
    }
}

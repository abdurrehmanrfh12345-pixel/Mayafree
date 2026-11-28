package defpackage;

import java.io.Serializable;

/* renamed from: sp2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7420sp2 implements Serializable {
    public final Object N;
    public final Object O;
    public final Object P;

    public C7420sp2(Object obj, Object obj2, Object obj3) {
        this.N = obj;
        this.O = obj2;
        this.P = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7420sp2)) {
            return false;
        }
        C7420sp2 c7420sp2 = (C7420sp2) obj;
        return TX2.b(this.N, c7420sp2.N) && TX2.b(this.O, c7420sp2.O) && TX2.b(this.P, c7420sp2.P);
    }

    public final int hashCode() {
        Object obj = this.N;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.O;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.P;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.N + ", " + this.O + ", " + this.P + ')';
    }
}

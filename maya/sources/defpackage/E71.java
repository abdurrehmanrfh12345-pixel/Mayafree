package defpackage;

/* loaded from: classes.dex */
public final class E71 {
    public static final E71 c = new E71(3, null);
    public final int a;
    public final Long b;

    public E71(int i, Long l) {
        this.a = i;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E71)) {
            return false;
        }
        E71 e71 = (E71) obj;
        return this.a == e71.a && TX2.b(this.b, e71.b);
    }

    public final int hashCode() {
        int C = AbstractC8195vw.C(this.a) * 31;
        Long l = this.b;
        return C + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Decision(action=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NEW" : "DUPLICATE" : "REPLACE");
        sb.append(", targetId=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}

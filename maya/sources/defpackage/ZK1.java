package defpackage;

/* loaded from: classes.dex */
public final class ZK1 extends MX2 {
    public final int a;

    public ZK1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZK1) && this.a == ((ZK1) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Draft(tone=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NEGATIVE" : "NEUTRAL" : "POSITIVE");
        sb.append(")");
        return sb.toString();
    }
}

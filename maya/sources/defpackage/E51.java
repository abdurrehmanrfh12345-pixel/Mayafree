package defpackage;

/* loaded from: classes.dex */
public final class E51 {
    public final int a;
    public final int b;

    public E51(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E51)) {
            return false;
        }
        E51 e51 = (E51) obj;
        return this.a == e51.a && this.b == e51.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offer(months=");
        sb.append(this.a);
        sb.append(", price=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}

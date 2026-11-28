package defpackage;

/* loaded from: classes.dex */
public final class JW extends AbstractC6293oJ2 {
    public final int b;

    public JW(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JW) && this.b == ((JW) obj).b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("No(why=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "TOO_MANY" : "UNKNOWN_SIDE" : "NOT_MINE" : "NO_MATCH" : "NO_MESSAGES");
        sb.append(")");
        return sb.toString();
    }
}

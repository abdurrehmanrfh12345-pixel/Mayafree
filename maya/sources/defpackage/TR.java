package defpackage;

/* loaded from: classes.dex */
public final class TR extends S03 {
    public final int a;

    public TR(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TR) && this.a == ((TR) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "TIME_IN_PAST" : "NEEDS_TIME" : "NEEDS_APPROVAL" : "NEEDS_COPY" : "SAME");
        sb.append(")");
        return sb.toString();
    }
}

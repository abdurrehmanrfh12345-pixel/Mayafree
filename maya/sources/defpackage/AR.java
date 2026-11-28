package defpackage;

/* loaded from: classes.dex */
public final class AR extends Q03 {
    public final P03 a;

    public AR(P03 p03) {
        this.a = p03;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AR) && TX2.b(this.a, ((AR) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Problem(pick=" + this.a + ")";
    }
}

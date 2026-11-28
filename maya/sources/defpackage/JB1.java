package defpackage;

/* loaded from: classes.dex */
public final class JB1 extends FT2 {
    public final HB1 a;

    public JB1(HB1 hb1) {
        this.a = hb1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JB1) && TX2.b(this.a, ((JB1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Go(offer=" + this.a + ")";
    }
}

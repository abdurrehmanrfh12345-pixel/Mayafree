package defpackage;

/* loaded from: classes.dex */
public final class C70 {
    public final A70 a;
    public final O80 b;

    public C70(A70 a70, O80 o80) {
        this.a = a70;
        this.b = o80;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C70)) {
            return false;
        }
        C70 c70 = (C70) obj;
        return TX2.b(this.a, c70.a) && TX2.b(this.b, c70.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Seen(face=" + this.a + ", verdict=" + this.b + ")";
    }
}

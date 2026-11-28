package defpackage;

/* loaded from: classes.dex */
public final class K82 extends L82 {
    public final String a;

    public K82(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K82) && TX2.b(this.a, ((K82) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unavailable(reason="), this.a, ")");
    }
}

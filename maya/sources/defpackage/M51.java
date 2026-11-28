package defpackage;

/* loaded from: classes.dex */
public final class M51 implements T51 {
    public final String a;

    public M51(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof M51) && TX2.b(this.a, ((M51) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("OwnerBlocked(reason="), this.a, ")");
    }
}

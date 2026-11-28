package defpackage;

/* loaded from: classes.dex */
public final class PI extends AbstractC3211c03 {
    public final String b;

    public PI(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PI) && TX2.b(this.b, ((PI) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("At(sha="), this.b, ")");
    }
}

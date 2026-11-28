package defpackage;

/* loaded from: classes.dex */
public final class WY extends OJ2 {
    public final TY b;

    public WY(TY ty) {
        this.b = ty;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WY) && TX2.b(this.b, ((WY) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "One(doc=" + this.b + ")";
    }
}

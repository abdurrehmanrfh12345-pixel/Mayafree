package defpackage;

/* loaded from: classes.dex */
public final class IH implements JH {
    public final String a;

    public IH(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IH) && TX2.b(this.a, ((IH) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.a, ")");
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class GH implements JH {
    public final String a;

    public GH(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GH) && TX2.b(this.a, ((GH) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Answer(text="), this.a, ")");
    }
}

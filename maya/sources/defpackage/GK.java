package defpackage;

/* loaded from: classes.dex */
public final class GK implements HK {
    public final String a;

    public GK(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GK) && TX2.b(this.a, ((GK) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreadable(why="), this.a, ")");
    }
}

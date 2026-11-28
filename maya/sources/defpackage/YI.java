package defpackage;

/* loaded from: classes.dex */
public final class YI extends AbstractC2784aJ {
    public final String a;

    public YI(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YI) && TX2.b(this.a, ((YI) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.a, ")");
    }
}

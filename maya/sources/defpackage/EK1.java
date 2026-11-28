package defpackage;

/* loaded from: classes.dex */
public final class EK1 {
    public final String a;

    public EK1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EK1) && TX2.b(this.a, ((EK1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Rejected(why="), this.a, ")");
    }
}

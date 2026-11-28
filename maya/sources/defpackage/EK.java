package defpackage;

/* loaded from: classes.dex */
public final class EK implements HK {
    public final String a;

    public EK(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EK) && TX2.b(this.a, ((EK) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(text="), this.a, ")");
    }
}

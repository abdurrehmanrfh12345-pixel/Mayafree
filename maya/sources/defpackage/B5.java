package defpackage;

/* loaded from: classes.dex */
public final class B5 implements C5 {
    public final String a;

    public B5(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B5) && TX2.b(this.a, ((B5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Retry(note="), this.a, ")");
    }
}

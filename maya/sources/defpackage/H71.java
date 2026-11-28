package defpackage;

/* loaded from: classes.dex */
public final class H71 extends I71 {
    public final String a;

    public H71(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof H71) && TX2.b(this.a, ((H71) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(text="), this.a, ")");
    }
}

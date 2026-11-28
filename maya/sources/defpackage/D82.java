package defpackage;

/* loaded from: classes.dex */
public final class D82 extends J03 {
    public final String a;

    public D82(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D82) && TX2.b(this.a, ((D82) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Nudge(promise="), this.a, ")");
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class LQ1 extends NQ1 {
    public final String a;

    public LQ1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LQ1) && TX2.b(this.a, ((LQ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(reason="), this.a, ")");
    }
}

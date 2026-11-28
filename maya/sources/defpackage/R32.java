package defpackage;

/* loaded from: classes.dex */
public final class R32 extends ZZ2 {
    public final String a;

    public R32(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R32) && TX2.b(this.a, ((R32) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Server(code="), this.a, ")");
    }
}

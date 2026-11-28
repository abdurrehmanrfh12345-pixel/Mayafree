package defpackage;

/* loaded from: classes.dex */
public final class SZ extends TZ {
    public final String a;

    public SZ(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SZ) && TX2.b(this.a, ((SZ) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Written(body="), this.a, ")");
    }
}

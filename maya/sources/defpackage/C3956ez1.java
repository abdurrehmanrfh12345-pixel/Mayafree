package defpackage;

/* renamed from: ez1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3956ez1 extends RS2 {
    public final String N;

    public C3956ez1(String str) {
        this.N = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3956ez1) && TX2.b(this.N, ((C3956ez1) obj).N);
    }

    public final int hashCode() {
        return this.N.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(name="), this.N, ")");
    }
}

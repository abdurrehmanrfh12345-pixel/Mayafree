package defpackage;

/* renamed from: zZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9103zZ extends VJ2 {
    public final String b;

    public C9103zZ(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9103zZ) && TX2.b(this.b, ((C9103zZ) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Sent(at="), this.b, ")");
    }
}

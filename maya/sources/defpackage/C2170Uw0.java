package defpackage;

/* renamed from: Uw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2170Uw0 extends AX2 {
    public final String b;

    public C2170Uw0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2170Uw0) && TX2.b(this.b, ((C2170Uw0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreachable(cause="), this.b, ")");
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class ZO1 implements InterfaceC3061bP1 {
    public final String a;

    public ZO1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZO1) && TX2.b(this.a, ((ZO1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Missing(reason="), this.a, ")");
    }
}

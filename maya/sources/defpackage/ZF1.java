package defpackage;

/* loaded from: classes.dex */
public final class ZF1 extends AbstractC3086bV2 {
    public final String b;

    public ZF1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZF1) && TX2.b(this.b, ((ZF1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Name(query="), this.b, ")");
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class XC1 extends PT2 {
    public final String b;

    public XC1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XC1) && TX2.b(this.b, ((XC1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(reason="), this.b, ")");
    }
}

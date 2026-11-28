package defpackage;

/* loaded from: classes.dex */
public final class W71 extends AbstractC1675Qc1 {
    public final String b;

    public W71(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W71) && TX2.b(this.b, ((W71) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Skipped(reason="), this.b, ")");
    }
}

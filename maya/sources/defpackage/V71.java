package defpackage;

/* loaded from: classes.dex */
public final class V71 extends AbstractC1675Qc1 {
    public final O71 b;

    public V71(O71 o71) {
        this.b = o71;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof V71) && TX2.b(this.b, ((V71) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Saved(entry=" + this.b + ")";
    }
}

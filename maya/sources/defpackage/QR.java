package defpackage;

/* loaded from: classes.dex */
public final class QR extends R03 {
    public final String b;

    public QR(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QR) && TX2.b(this.b, ((QR) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unparseable(reason="), this.b, ")");
    }
}

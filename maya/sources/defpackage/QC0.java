package defpackage;

/* loaded from: classes.dex */
public final class QC0 extends AbstractC7602tY2 {
    public final String a;

    public QC0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QC0) && TX2.b(this.a, ((QC0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(why="), this.a, ")");
    }
}

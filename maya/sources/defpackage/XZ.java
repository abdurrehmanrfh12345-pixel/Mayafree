package defpackage;

/* loaded from: classes.dex */
public final class XZ extends AbstractC2707a00 {
    public final String a;
    public final boolean b;

    public XZ(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XZ)) {
            return false;
        }
        XZ xz = (XZ) obj;
        return TX2.b(this.a, xz.a) && this.b == xz.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Reuse(body=" + this.a + ", userSpoke=" + this.b + ")";
    }
}

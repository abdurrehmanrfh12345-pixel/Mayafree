package defpackage;

/* loaded from: classes.dex */
public final class CK0 extends AbstractC0223Cd0 {
    public final CP S;

    public CK0(CP cp) {
        this.S = cp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CK0) {
            return TX2.b(this.S, ((CK0) obj).S);
        }
        return false;
    }

    public final int hashCode() {
        return this.S.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.S + ')';
    }
}

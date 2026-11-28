package defpackage;

/* loaded from: classes.dex */
public final class R71 extends AbstractC5565lP0 {
    public final String c;
    public final boolean d;

    public R71(String str, boolean z) {
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R71)) {
            return false;
        }
        R71 r71 = (R71) obj;
        return TX2.b(this.c, r71.c) && this.d == r71.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "Block(reason=" + this.c + ", credential=" + this.d + ")";
    }
}

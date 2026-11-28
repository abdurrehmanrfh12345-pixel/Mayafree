package defpackage;

/* renamed from: Sw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1962Sw0 extends AX2 {
    public final String b;
    public final String c;

    public C1962Sw0(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1962Sw0)) {
            return false;
        }
        C1962Sw0 c1962Sw0 = (C1962Sw0) obj;
        return TX2.b(this.b, c1962Sw0.b) && TX2.b(this.c, c1962Sw0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(error=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class XS0 extends AbstractC2825aT0 {
    public final String a;
    public final String b;

    public XS0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XS0)) {
            return false;
        }
        XS0 xs0 = (XS0) obj;
        return TX2.b(this.a, xs0.a) && TX2.b(this.b, xs0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Matched(game=");
        sb.append(this.a);
        sb.append(", room=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}

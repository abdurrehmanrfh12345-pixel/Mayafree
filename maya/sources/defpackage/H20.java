package defpackage;

/* loaded from: classes.dex */
public final class H20 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;

    public H20(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H20)) {
            return false;
        }
        H20 h20 = (H20) obj;
        return TX2.b(this.a, h20.a) && this.b == h20.b && TX2.b(this.c, h20.c) && TX2.b(this.d, h20.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Note(text=");
        sb.append(this.a);
        sb.append(", devanagari=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", reel=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

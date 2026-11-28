package defpackage;

/* renamed from: kB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5261kB2 extends AbstractC5761mB2 {
    public final String a;
    public final boolean b;
    public final String c;

    public C5261kB2(String str, String str2, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5261kB2)) {
            return false;
        }
        C5261kB2 c5261kB2 = (C5261kB2) obj;
        return TX2.b(this.a, c5261kB2.a) && this.b == c5261kB2.b && TX2.b(this.c, c5261kB2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(text=");
        sb.append(this.a);
        sb.append(", truncated=");
        sb.append(this.b);
        sb.append(", contentType=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

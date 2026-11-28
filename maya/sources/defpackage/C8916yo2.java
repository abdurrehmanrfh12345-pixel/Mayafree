package defpackage;

/* renamed from: yo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8916yo2 extends AbstractC0061Ao2 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public C8916yo2(String str, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8916yo2)) {
            return false;
        }
        C8916yo2 c8916yo2 = (C8916yo2) obj;
        return TX2.b(this.a, c8916yo2.a) && TX2.b(this.b, c8916yo2.b) && this.c == c8916yo2.c && TX2.b(this.d, c8916yo2.d) && TX2.b(this.e, c8916yo2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Uploaded(fileId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", sha256=");
        sb.append(this.d);
        sb.append(", mime=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}

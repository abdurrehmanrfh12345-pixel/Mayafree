package defpackage;

/* renamed from: Ae, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0018Ae {
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public C0018Ae(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0018Ae)) {
            return false;
        }
        C0018Ae c0018Ae = (C0018Ae) obj;
        return TX2.b(this.a, c0018Ae.a) && TX2.b(this.b, c0018Ae.b) && this.c == c0018Ae.c && TX2.b(this.d, c0018Ae.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Archive(path=");
        sb.append(this.a);
        sb.append(", packageName=");
        sb.append(this.b);
        sb.append(", versionCode=");
        sb.append(this.c);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

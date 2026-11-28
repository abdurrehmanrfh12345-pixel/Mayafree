package defpackage;

/* renamed from: jh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5137jh1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final long i;
    public final boolean j;

    public C5137jh1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = j;
        this.j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5137jh1)) {
            return false;
        }
        C5137jh1 c5137jh1 = (C5137jh1) obj;
        return TX2.b(this.a, c5137jh1.a) && TX2.b(this.b, c5137jh1.b) && TX2.b(this.c, c5137jh1.c) && TX2.b(this.d, c5137jh1.d) && TX2.b(this.e, c5137jh1.e) && TX2.b(this.f, c5137jh1.f) && TX2.b(this.g, c5137jh1.g) && TX2.b(this.h, c5137jh1.h) && this.i == c5137jh1.i && this.j == c5137jh1.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + YK1.b(this.i, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Notice(id=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", kind=");
        sb.append(this.f);
        sb.append(", linkUrl=");
        sb.append(this.g);
        sb.append(", linkLabel=");
        sb.append(this.h);
        sb.append(", createdAt=");
        sb.append(this.i);
        sb.append(", read=");
        return YK1.c(sb, this.j, ")");
    }
}

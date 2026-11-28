package defpackage;

/* renamed from: r02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6965r02 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;

    public C6965r02(String str, String str2, String str3, String str4, String str5, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6965r02)) {
            return false;
        }
        C6965r02 c6965r02 = (C6965r02) obj;
        return TX2.b(this.a, c6965r02.a) && TX2.b(this.b, c6965r02.b) && TX2.b(this.c, c6965r02.c) && TX2.b(this.d, c6965r02.d) && TX2.b(this.e, c6965r02.e) && this.f == c6965r02.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Skill(name=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", body=");
        sb.append(this.c);
        sb.append(", source=");
        sb.append(this.d);
        sb.append(", updated=");
        sb.append(this.e);
        sb.append(", enabled=");
        return YK1.c(sb, this.f, ")");
    }
}

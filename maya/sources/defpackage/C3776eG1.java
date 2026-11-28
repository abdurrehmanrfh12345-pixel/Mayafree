package defpackage;

/* renamed from: eG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3776eG1 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final Boolean j;
    public final String k;
    public final String l;
    public final boolean m;

    public C3776eG1(String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, String str5, int i, Boolean bool, String str6, String str7, boolean z4) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = i;
        this.j = bool;
        this.k = str6;
        this.l = str7;
        this.m = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3776eG1)) {
            return false;
        }
        C3776eG1 c3776eG1 = (C3776eG1) obj;
        return TX2.b(this.a, c3776eG1.a) && this.b == c3776eG1.b && this.c == c3776eG1.c && this.d == c3776eG1.d && TX2.b(this.e, c3776eG1.e) && TX2.b(this.f, c3776eG1.f) && TX2.b(this.g, c3776eG1.g) && TX2.b(this.h, c3776eG1.h) && this.i == c3776eG1.i && TX2.b(this.j, c3776eG1.j) && TX2.b(this.k, c3776eG1.k) && TX2.b(this.l, c3776eG1.l) && this.m == c3776eG1.m;
    }

    public final int hashCode() {
        String str = this.a;
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str2 = this.e;
        int hashCode = (h + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int hashCode2 = (hashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int hashCode3 = (hashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int d = IB0.d(this.i, (hashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        Boolean bool = this.j;
        int hashCode4 = (d + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.k;
        int hashCode5 = (hashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.l;
        return Boolean.hashCode(this.m) + ((hashCode5 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReelFrame(foregroundPkg=");
        sb.append(this.a);
        sb.append(", viewerVisible=");
        sb.append(this.b);
        sb.append(", reelsTabSelected=");
        sb.append(this.c);
        sb.append(", sheetOpen=");
        sb.append(this.d);
        sb.append(", reelLabel=");
        sb.append(this.e);
        sb.append(", author=");
        sb.append(this.f);
        sb.append(", likeCountText=");
        sb.append(this.g);
        sb.append(", commentCountText=");
        sb.append(this.h);
        sb.append(", likeButtons=");
        sb.append(this.i);
        sb.append(", likeSelected=");
        sb.append(this.j);
        sb.append(", likeDesc=");
        sb.append(this.k);
        sb.append(", videoDesc=");
        sb.append(this.l);
        sb.append(", adLabel=");
        return YK1.c(sb, this.m, ")");
    }
}

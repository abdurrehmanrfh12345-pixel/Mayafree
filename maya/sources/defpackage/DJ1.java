package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class DJ1 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final Map f;
    public final long g;
    public final String h;

    public DJ1(String str, String str2, String str3, boolean z, String str4, Map map, long j, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
        this.f = map;
        this.g = j;
        this.h = str5;
    }

    public static DJ1 a(DJ1 dj1, String str, String str2, String str3, String str4, Map map, long j, String str5, int i) {
        String str6 = (i & 1) != 0 ? dj1.a : str;
        String str7 = (i & 2) != 0 ? dj1.b : str2;
        String str8 = (i & 4) != 0 ? dj1.c : str3;
        boolean z = dj1.d;
        String str9 = (i & 16) != 0 ? dj1.e : str4;
        Map map2 = (i & 32) != 0 ? dj1.f : map;
        long j2 = (i & 64) != 0 ? dj1.g : j;
        String str10 = (i & 128) != 0 ? dj1.h : str5;
        dj1.getClass();
        return new DJ1(str6, str7, str8, z, str9, map2, j2, str10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DJ1)) {
            return false;
        }
        DJ1 dj1 = (DJ1) obj;
        return TX2.b(this.a, dj1.a) && TX2.b(this.b, dj1.b) && TX2.b(this.c, dj1.c) && this.d == dj1.d && TX2.b(this.e, dj1.e) && TX2.b(this.f, dj1.f) && this.g == dj1.g && TX2.b(this.h, dj1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + YK1.b(this.g, (this.f.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31, this.d), this.e, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportTemplate(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", target=");
        sb.append(this.c);
        sb.append(", isGroup=");
        sb.append(this.d);
        sb.append(", format=");
        sb.append(this.e);
        sb.append(", lastValues=");
        sb.append(this.f);
        sb.append(", lastSentAtMs=");
        sb.append(this.g);
        sb.append(", lastSentText=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }

    public /* synthetic */ DJ1(String str, String str2, String str3, String str4, boolean z) {
        this(str, str2, str3, z, str4, I30.N, 0L, "");
    }
}

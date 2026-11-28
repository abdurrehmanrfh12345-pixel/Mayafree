package defpackage;

import java.util.List;
import java.util.Map;

/* renamed from: Vh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2215Vh1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final String f;
    public final Map g;
    public final String h;

    public C2215Vh1(String str, String str2, String str3, String str4, List list, Map map, String str5, int i) {
        str4 = (i & 8) != 0 ? "" : str4;
        map = (i & 64) != 0 ? I30.N : map;
        str5 = (i & 128) != 0 ? "com.getmaya.android.oauth:/callback" : str5;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = " ";
        this.g = map;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2215Vh1)) {
            return false;
        }
        C2215Vh1 c2215Vh1 = (C2215Vh1) obj;
        return TX2.b(this.a, c2215Vh1.a) && TX2.b(this.b, c2215Vh1.b) && TX2.b(this.c, c2215Vh1.c) && TX2.b(this.d, c2215Vh1.d) && TX2.b(this.e, c2215Vh1.e) && TX2.b(this.f, c2215Vh1.f) && TX2.b(this.g, c2215Vh1.g) && TX2.b(this.h, c2215Vh1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + AbstractC2628Zg2.i(AbstractC8232w42.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), this.f, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OAuthConfig(clientId=");
        sb.append(this.a);
        sb.append(", authorizeUrl=");
        sb.append(this.b);
        sb.append(", tokenUrl=");
        sb.append(this.c);
        sb.append(", deviceCodeUrl=");
        sb.append(this.d);
        sb.append(", scopes=");
        sb.append(this.e);
        sb.append(", scopeSeparator=");
        sb.append(this.f);
        sb.append(", extraAuthParams=");
        sb.append(this.g);
        sb.append(", redirectUri=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}

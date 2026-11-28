package defpackage;

/* renamed from: ju0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5188ju0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    public C5188ju0(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
    }

    public final String a() {
        String obj = AbstractC1564Pa2.s0(this.f).toString();
        if (!AbstractC2396Xa2.p(obj)) {
            return obj;
        }
        String str = this.c;
        int hashCode = str.hashCode();
        if (hashCode != -1960875454) {
            if (hashCode != -1249537483) {
                if (hashCode == -1033557701 && str.equals("nvidia")) {
                    return "black-forest-labs/flux.1-dev";
                }
            } else if (str.equals("gemini")) {
                return "gemini-2.5-flash-image";
            }
        } else if (str.equals("pollinations")) {
            return "flux";
        }
        return "gpt-image-1";
    }

    public final boolean b() {
        String str = this.c;
        int hashCode = str.hashCode();
        String str2 = this.e;
        if (hashCode != -1960875454) {
            if (hashCode != -1249537483) {
                if (hashCode == -1033557701 && str.equals("nvidia")) {
                    if (AbstractC2396Xa2.p(str2)) {
                        return false;
                    }
                }
            } else if (str.equals("gemini")) {
                if (AbstractC2396Xa2.p(str2)) {
                    return false;
                }
            }
            return true;
        }
        if (str.equals("pollinations")) {
            return false;
        }
        if (!(!AbstractC2396Xa2.p(this.d)) || !(!AbstractC2396Xa2.p(str2))) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5188ju0)) {
            return false;
        }
        C5188ju0 c5188ju0 = (C5188ju0) obj;
        return TX2.b(this.a, c5188ju0.a) && TX2.b(this.b, c5188ju0.b) && TX2.b(this.c, c5188ju0.c) && TX2.b(this.d, c5188ju0.d) && TX2.b(this.e, c5188ju0.e) && TX2.b(this.f, c5188ju0.f) && this.g == c5188ju0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageProvider(id=");
        sb.append(this.a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", baseUrl=");
        sb.append(this.d);
        sb.append(", apiKey=");
        sb.append(this.e);
        sb.append(", model=");
        sb.append(this.f);
        sb.append(", enabled=");
        return YK1.c(sb, this.g, ")");
    }
}

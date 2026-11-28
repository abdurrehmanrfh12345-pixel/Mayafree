package defpackage;

/* renamed from: sD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7266sD0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;

    public /* synthetic */ C7266sD0(int i, String str, String str2, String str3, String str4, String str5, boolean z) {
        this(str, str2, str3, str4, str5, (String) null, (i & 16) != 0 ? false : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7266sD0)) {
            return false;
        }
        C7266sD0 c7266sD0 = (C7266sD0) obj;
        return TX2.b(this.a, c7266sD0.a) && TX2.b(this.b, c7266sD0.b) && TX2.b(this.c, c7266sD0.c) && TX2.b(this.d, c7266sD0.d) && this.e == c7266sD0.e && TX2.b(this.f, c7266sD0.f) && TX2.b(this.g, c7266sD0.g);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        int i2 = AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.i((i + (str == null ? 0 : str.hashCode())) * 31, this.d, 31), 31, this.e), this.f, 31);
        String str2 = this.g;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LanguageOption(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", code=");
        sb.append(this.c);
        sb.append(", promptName=");
        sb.append(this.d);
        sb.append(", promptOnly=");
        sb.append(this.e);
        sb.append(", script=");
        sb.append(this.f);
        sb.append(", stt=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }

    public C7266sD0(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.g = str6;
    }
}

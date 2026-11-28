package defpackage;

/* renamed from: pe0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6625pe0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public /* synthetic */ C6625pe0(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, false, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6625pe0)) {
            return false;
        }
        C6625pe0 c6625pe0 = (C6625pe0) obj;
        return TX2.b(this.a, c6625pe0.a) && TX2.b(this.b, c6625pe0.b) && TX2.b(this.c, c6625pe0.c) && TX2.b(this.d, c6625pe0.d) && TX2.b(this.e, c6625pe0.e) && TX2.b(this.f, c6625pe0.f) && this.g == c6625pe0.g && this.h == c6625pe0.h && this.i == c6625pe0.i;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        return Boolean.hashCode(this.i) + AbstractC2628Zg2.h(AbstractC2628Zg2.h((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Field(hint=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", id=");
        sb.append(this.c);
        sb.append(", desc=");
        sb.append(this.d);
        sb.append(", autofill=");
        sb.append(this.e);
        sb.append(", name=");
        sb.append(this.f);
        sb.append(", emailType=");
        sb.append(this.g);
        sb.append(", oneDigitNumeric=");
        sb.append(this.h);
        sb.append(", besideCard=");
        return YK1.c(sb, this.i, ")");
    }

    public C6625pe0(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
        this.h = z2;
        this.i = z3;
    }
}

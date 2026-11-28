package defpackage;

import java.util.Set;
import java.util.UUID;

/* renamed from: gb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4363gb2 {
    public static final Set h = AbstractC7835uU1.h("llama-3.3-70b-versatile", "llama-3.1-70b-versatile");
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    public C4363gb2(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
    }

    public final boolean a() {
        return TX2.b(this.f, "anthropic");
    }

    public final boolean b() {
        return TX2.b(this.f, "gemini");
    }

    public final boolean c() {
        return TX2.b(this.f, "maya");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4363gb2)) {
            return false;
        }
        C4363gb2 c4363gb2 = (C4363gb2) obj;
        return TX2.b(this.a, c4363gb2.a) && TX2.b(this.b, c4363gb2.b) && TX2.b(this.c, c4363gb2.c) && TX2.b(this.d, c4363gb2.d) && TX2.b(this.e, c4363gb2.e) && TX2.b(this.f, c4363gb2.f) && this.g == c4363gb2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubAgentKey(id=");
        sb.append(this.a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", baseUrl=");
        sb.append(this.c);
        sb.append(", apiKey=");
        sb.append(this.d);
        sb.append(", model=");
        sb.append(this.e);
        sb.append(", kind=");
        sb.append(this.f);
        sb.append(", enabled=");
        return YK1.c(sb, this.g, ")");
    }

    public /* synthetic */ C4363gb2(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, str4, str5, (i & 32) != 0 ? "openai" : str6, true);
    }
}

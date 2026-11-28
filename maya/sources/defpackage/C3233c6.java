package defpackage;

import java.util.Set;

/* renamed from: c6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3233c6 {
    public static final Set o = AbstractC7835uU1.h("auto", "deepgram", "device", "openrouter", "hunter");
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final boolean n;

    public C3233c6(boolean z, String str, String str2, String str3, boolean z2, boolean z3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z4) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z2;
        this.f = z3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.l = str9;
        this.m = str10;
        this.n = z4;
    }

    public static C3233c6 a(C3233c6 c3233c6, String str, String str2, int i) {
        return new C3233c6(c3233c6.a, c3233c6.b, str, c3233c6.d, c3233c6.e, c3233c6.f, (i & 64) != 0 ? c3233c6.g : str2, c3233c6.h, c3233c6.i, c3233c6.j, c3233c6.k, c3233c6.l, c3233c6.m, c3233c6.n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3233c6)) {
            return false;
        }
        C3233c6 c3233c6 = (C3233c6) obj;
        return this.a == c3233c6.a && TX2.b(this.b, c3233c6.b) && TX2.b(this.c, c3233c6.c) && TX2.b(this.d, c3233c6.d) && this.e == c3233c6.e && this.f == c3233c6.f && TX2.b(this.g, c3233c6.g) && TX2.b(this.h, c3233c6.h) && TX2.b(this.i, c3233c6.i) && TX2.b(this.j, c3233c6.j) && TX2.b(this.k, c3233c6.k) && TX2.b(this.l, c3233c6.l) && TX2.b(this.m, c3233c6.m) && this.n == c3233c6.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e), 31, this.f), this.g, 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31), this.l, 31), this.m, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AgenticConfig(enabled=");
        sb.append(this.a);
        sb.append(", baseUrl=");
        sb.append(this.b);
        sb.append(", model=");
        sb.append(this.c);
        sb.append(", stt=");
        sb.append(this.d);
        sb.append(", think=");
        sb.append(this.e);
        sb.append(", vision=");
        sb.append(this.f);
        sb.append(", eyesModel=");
        sb.append(this.g);
        sb.append(", voice=");
        sb.append(this.h);
        sb.append(", ttsModel=");
        sb.append(this.i);
        sb.append(", orTtsModel=");
        sb.append(this.j);
        sb.append(", ultraVoice=");
        sb.append(this.k);
        sb.append(", orSttModel=");
        sb.append(this.l);
        sb.append(", routing=");
        sb.append(this.m);
        sb.append(", attend=");
        return YK1.c(sb, this.n, ")");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3233c6() {
        this(false, "maya-plan://agentic", "deepseek-flash", "auto", false, false, "", "live", "gemini-3.8-flash-lite-tts", "openai/gpt-audio-mini", "cute", "google/gemini-3.1-flash-lite", "fastest", true);
        EnumC0135Bh0 enumC0135Bh0 = EnumC0135Bh0.Q;
    }
}

package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: Om0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1506Om0 {
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final LinkedHashSet j;
    public static final Set k;
    public static final List l;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;

    static {
        Set h2 = AbstractC7835uU1.h("LANG", "LANGUAGE", "DETECTED", "DETECTED LANGUAGE");
        f = h2;
        Set h3 = AbstractC7835uU1.h("SAME", "SAME LANGUAGE");
        g = h3;
        Set h4 = AbstractC7835uU1.h("ROMAN", "ROMANISED", "ROMANIZED", "TRANSCRIPT", "TRANSCRIPTION");
        h = h4;
        Set h5 = AbstractC7835uU1.h("TRANSLATION", "TRANSLATED", "MEANING");
        i = h5;
        j = AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(h2, h3), h4), h5);
        k = AbstractC7835uU1.h("", "-", "--", "n/a", "na", "none", "unknown", "unclear", "null");
        l = TK.m("i cannot", "i can't", "i can not", "i am unable", "i'm unable", "as an ai", "i am not able", "unable to transcribe", "unable to process", "cannot transcribe", "can't transcribe", "no audio was provided", "i don't have the ability", "sorry, i cannot");
    }

    public C1506Om0(String str, String str2, String str3, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1506Om0)) {
            return false;
        }
        C1506Om0 c1506Om0 = (C1506Om0) obj;
        return TX2.b(this.a, c1506Om0.a) && TX2.b(this.b, c1506Om0.b) && TX2.b(this.c, c1506Om0.c) && this.d == c1506Om0.d && this.e == c1506Om0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeardNote(language=");
        sb.append(this.a);
        sb.append(", roman=");
        sb.append(this.b);
        sb.append(", translation=");
        sb.append(this.c);
        sb.append(", sameLanguage=");
        sb.append(this.d);
        sb.append(", structured=");
        return YK1.c(sb, this.e, ")");
    }
}

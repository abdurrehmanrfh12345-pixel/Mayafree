package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: oJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6292oJ1 {
    public static final Set c;
    public static final Set d;
    public static final LinkedHashSet e;
    public final String a;
    public final String b;

    static {
        Set h = AbstractC7835uU1.h("REPLY", "MESSAGE", "TRANSLATION", "OUT");
        c = h;
        Set h2 = AbstractC7835uU1.h("BACK", "MEANING", "BACK-TRANSLATION", "BACKTRANSLATION", "CHECK");
        d = h2;
        e = AbstractC7835uU1.f(h, h2);
    }

    public C6292oJ1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6292oJ1)) {
            return false;
        }
        C6292oJ1 c6292oJ1 = (C6292oJ1) obj;
        return TX2.b(this.a, c6292oJ1.a) && TX2.b(this.b, c6292oJ1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReplyDraft(reply=");
        sb.append(this.a);
        sb.append(", back=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}

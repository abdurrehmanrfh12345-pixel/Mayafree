package defpackage;

/* loaded from: classes.dex */
public final class MO {
    public static final C6534pH1 c = new C6534pH1("(?i)^\\**\\s*subject\\s*\\**\\s*[:\\-]\\s*(.+)$");
    public static final C6534pH1 d = new C6534pH1("(?i)^\\**\\s*(body|message|email)\\s*\\**\\s*[:\\-]\\s*");
    public static final C6534pH1 e = new C6534pH1("(?i)^(sure[,!.]?\\s*)?(here('?s| is)|below is|this is|i've (written|drafted)|draft)\\b[^\\n]{0,80}[:.]$");
    public final String a;
    public final String b;

    public MO(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MO)) {
            return false;
        }
        MO mo = (MO) obj;
        return TX2.b(this.a, mo.a) && TX2.b(this.b, mo.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComposedDraft(subject=");
        sb.append(this.a);
        sb.append(", body=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}

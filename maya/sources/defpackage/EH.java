package defpackage;

/* loaded from: classes.dex */
public final class EH {
    public final String a;
    public final String b;
    public final String c;

    public EH(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EH)) {
            return false;
        }
        EH eh = (EH) obj;
        return TX2.b(this.a, eh.a) && TX2.b(this.b, eh.b) && TX2.b(this.c, eh.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Attachment(name=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", imageB64=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

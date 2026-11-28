package defpackage;

/* renamed from: oy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6457oy2 {
    public final String a;
    public final String b;

    public C6457oy2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6457oy2)) {
            return false;
        }
        C6457oy2 c6457oy2 = (C6457oy2) obj;
        return TX2.b(this.a, c6457oy2.a) && TX2.b(this.b, c6457oy2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceReplyOffer(chat=");
        sb.append(this.a);
        sb.append(", language=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}

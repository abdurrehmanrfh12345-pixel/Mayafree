package defpackage;

/* loaded from: classes.dex */
public final class MC2 {
    public final String a;
    public final String b;
    public final long c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public MC2(String str, String str2, long j, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MC2)) {
            return false;
        }
        MC2 mc2 = (MC2) obj;
        return TX2.b(this.a, mc2.a) && TX2.b(this.b, mc2.b) && this.c == mc2.c && this.d == mc2.d && this.e == mc2.e && this.f == mc2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhatsAppMessage(sender=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", timestamp=");
        sb.append(this.c);
        sb.append(", isBusiness=");
        sb.append(this.d);
        sb.append(", fromSelf=");
        sb.append(this.e);
        sb.append(", sentByMaya=");
        return YK1.c(sb, this.f, ")");
    }
}

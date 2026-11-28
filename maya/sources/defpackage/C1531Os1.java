package defpackage;

/* renamed from: Os1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1531Os1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public C1531Os1(String str, String str2, String str3, String str4, String str5) {
        long currentTimeMillis = System.currentTimeMillis();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = currentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1531Os1)) {
            return false;
        }
        C1531Os1 c1531Os1 = (C1531Os1) obj;
        return TX2.b(this.a, c1531Os1.a) && TX2.b(this.b, c1531Os1.b) && TX2.b(this.c, c1531Os1.c) && TX2.b(this.d, c1531Os1.d) && TX2.b(this.e, c1531Os1.e) && this.f == c1531Os1.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingVoiceReply(chat=");
        sb.append(this.a);
        sb.append(", language=");
        sb.append(this.b);
        sb.append(", original=");
        sb.append(this.c);
        sb.append(", reply=");
        sb.append(this.d);
        sb.append(", back=");
        sb.append(this.e);
        sb.append(", at=");
        return AbstractC5894mj.h(this.f, ")", sb);
    }
}

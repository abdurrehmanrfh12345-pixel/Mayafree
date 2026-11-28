package defpackage;

/* renamed from: Jh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0966Jh {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C0966Jh(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0966Jh)) {
            return false;
        }
        C0966Jh c0966Jh = (C0966Jh) obj;
        return TX2.b(this.a, c0966Jh.a) && TX2.b(this.b, c0966Jh.b) && TX2.b(this.c, c0966Jh.c) && this.d == c0966Jh.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppNotification(appName=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", timestamp=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}

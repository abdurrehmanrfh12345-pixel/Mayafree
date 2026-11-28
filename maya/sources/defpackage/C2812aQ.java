package defpackage;

/* renamed from: aQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2812aQ {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C2812aQ(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2812aQ)) {
            return false;
        }
        C2812aQ c2812aQ = (C2812aQ) obj;
        return TX2.b(this.a, c2812aQ.a) && TX2.b(this.b, c2812aQ.b) && TX2.b(this.c, c2812aQ.c) && this.d == c2812aQ.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingAuth(id=");
        sb.append(this.a);
        sb.append(", verifier=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", startedAtMs=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}

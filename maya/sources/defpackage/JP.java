package defpackage;

/* loaded from: classes.dex */
public final class JP {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;

    public JP(long j, long j2, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JP)) {
            return false;
        }
        JP jp = (JP) obj;
        return TX2.b(this.a, jp.a) && TX2.b(this.b, jp.b) && TX2.b(this.c, jp.c) && this.d == jp.d && this.e == jp.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + YK1.b(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceCode(deviceCode=");
        sb.append(this.a);
        sb.append(", userCode=");
        sb.append(this.b);
        sb.append(", verificationUri=");
        sb.append(this.c);
        sb.append(", intervalSec=");
        sb.append(this.d);
        sb.append(", expiresInSec=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}

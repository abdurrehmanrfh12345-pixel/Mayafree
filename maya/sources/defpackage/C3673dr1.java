package defpackage;

/* renamed from: dr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3673dr1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C3673dr1(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3673dr1)) {
            return false;
        }
        C3673dr1 c3673dr1 = (C3673dr1) obj;
        return TX2.b(this.a, c3673dr1.a) && TX2.b(this.b, c3673dr1.b) && TX2.b(this.c, c3673dr1.c) && this.d == c3673dr1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutSource(uri=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", mime=");
        sb.append(this.c);
        sb.append(", size=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}

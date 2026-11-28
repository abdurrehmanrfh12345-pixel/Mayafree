package defpackage;

/* renamed from: Cn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0263Cn0 {
    public final long a;
    public final String b;
    public final String c;

    public C0263Cn0(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0263Cn0)) {
            return false;
        }
        C0263Cn0 c0263Cn0 = (C0263Cn0) obj;
        return this.a == c0263Cn0.a && TX2.b(this.b, c0263Cn0.b) && TX2.b(this.c, c0263Cn0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(atMs=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", action=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

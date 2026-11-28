package defpackage;

/* renamed from: m60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5739m60 {
    public final long a;
    public final int b;
    public final String c;

    public C5739m60(long j, int i, String str) {
        this.a = j;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5739m60)) {
            return false;
        }
        C5739m60 c5739m60 = (C5739m60) obj;
        return this.a == c5739m60.a && this.b == c5739m60.b && TX2.b(this.c, c5739m60.c);
    }

    public final int hashCode() {
        int d = IB0.d(this.b, Long.hashCode(this.a) * 31, 31);
        String str = this.c;
        return d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExitRecord(timestampMs=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", description=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

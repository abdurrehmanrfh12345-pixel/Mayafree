package defpackage;

/* renamed from: iA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4757iA2 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public C4757iA2(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4757iA2)) {
            return false;
        }
        C4757iA2 c4757iA2 = (C4757iA2) obj;
        return TX2.b(this.a, c4757iA2.a) && TX2.b(this.b, c4757iA2.b) && this.c == c4757iA2.c && TX2.b(this.d, c4757iA2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchItem(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", addedAt=");
        sb.append(this.c);
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

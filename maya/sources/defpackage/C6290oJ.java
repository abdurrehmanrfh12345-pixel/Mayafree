package defpackage;

/* renamed from: oJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6290oJ {
    public final long a;
    public final String b;
    public final String c;

    public C6290oJ(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6290oJ)) {
            return false;
        }
        C6290oJ c6290oJ = (C6290oJ) obj;
        return this.a == c6290oJ.a && TX2.b(this.b, c6290oJ.b) && TX2.b(this.c, c6290oJ.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(at=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

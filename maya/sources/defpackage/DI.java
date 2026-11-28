package defpackage;

/* loaded from: classes.dex */
public final class DI {
    public final long a;
    public final boolean b;
    public final String c;

    public DI(long j, String str, boolean z) {
        this.a = j;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DI)) {
            return false;
        }
        DI di = (DI) obj;
        return this.a == di.a && this.b == di.b && TX2.b(this.c, di.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.h(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Feedback(at=");
        sb.append(this.a);
        sb.append(", liked=");
        sb.append(this.b);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

package defpackage;

/* renamed from: aI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2780aI {
    public final long a;
    public final ZH b;
    public final String c;

    public C2780aI(long j, ZH zh, String str) {
        this.a = j;
        this.b = zh;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2780aI)) {
            return false;
        }
        C2780aI c2780aI = (C2780aI) obj;
        return this.a == c2780aI.a && this.b == c2780aI.b && TX2.b(this.c, c2780aI.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(seq=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

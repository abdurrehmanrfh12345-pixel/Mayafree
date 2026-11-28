package defpackage;

/* renamed from: nI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6036nI {
    public final long a;
    public final String b;
    public final String c;

    public C6036nI(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6036nI)) {
            return false;
        }
        C6036nI c6036nI = (C6036nI) obj;
        return this.a == c6036nI.a && TX2.b(this.b, c6036nI.b) && TX2.b(this.c, c6036nI.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Note(at=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", project=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

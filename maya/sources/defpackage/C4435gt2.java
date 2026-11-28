package defpackage;

/* renamed from: gt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4435gt2 {
    public final long a;
    public final long b;
    public final int c;
    public final String d;

    public C4435gt2(int i, long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4435gt2)) {
            return false;
        }
        C4435gt2 c4435gt2 = (C4435gt2) obj;
        return this.a == c4435gt2.a && this.b == c4435gt2.b && this.c == c4435gt2.c && TX2.b(this.d, c4435gt2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + IB0.d(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chunk(id=");
        sb.append(this.a);
        sb.append(", docId=");
        sb.append(this.b);
        sb.append(", ord=");
        sb.append(this.c);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

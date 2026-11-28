package defpackage;

/* renamed from: Vq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2252Vq2 {
    public final long a;
    public final long b;
    public final int c;

    public C2252Vq2(int i, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2252Vq2)) {
            return false;
        }
        C2252Vq2 c2252Vq2 = (C2252Vq2) obj;
        return this.a == c2252Vq2.a && this.b == c2252Vq2.b && this.c == c2252Vq2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Now(wallMs=");
        sb.append(this.a);
        sb.append(", elapsedMs=");
        sb.append(this.b);
        sb.append(", bootCount=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}

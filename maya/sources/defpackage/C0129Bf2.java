package defpackage;

/* renamed from: Bf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0129Bf2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final int e;

    public C0129Bf2(int i, long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = i;
    }

    public static C0129Bf2 a(C0129Bf2 c0129Bf2, long j, long j2, int i, int i2) {
        return new C0129Bf2((i2 & 16) != 0 ? c0129Bf2.e : i, (i2 & 1) != 0 ? c0129Bf2.a : j, c0129Bf2.b, c0129Bf2.c, (i2 & 8) != 0 ? c0129Bf2.d : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0129Bf2)) {
            return false;
        }
        C0129Bf2 c0129Bf2 = (C0129Bf2) obj;
        return this.a == c0129Bf2.a && this.b == c0129Bf2.b && this.c == c0129Bf2.c && this.d == c0129Bf2.d && this.e == c0129Bf2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(lastLineMs=");
        sb.append(this.a);
        sb.append(", conversationStartMs=");
        sb.append(this.b);
        sb.append(", gapBeforeMs=");
        sb.append(this.c);
        sb.append(", usualMs=");
        sb.append(this.d);
        sb.append(", conversations=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}

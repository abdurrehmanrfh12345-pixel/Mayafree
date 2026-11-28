package defpackage;

/* renamed from: Gj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0664Gj1 implements InterfaceC0872Ij1 {
    public final long a;
    public final long b;
    public final long c;

    public C0664Gj1(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0664Gj1)) {
            return false;
        }
        C0664Gj1 c0664Gj1 = (C0664Gj1) obj;
        return this.a == c0664Gj1.a && this.b == c0664Gj1.b && this.c == c0664Gj1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Spoke(firstAudioMs=");
        sb.append(this.a);
        sb.append(", audioMs=");
        sb.append(this.b);
        sb.append(", totalMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}

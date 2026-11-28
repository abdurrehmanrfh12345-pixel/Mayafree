package defpackage;

/* renamed from: Xj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2431Xj1 implements InterfaceC2639Zj1 {
    public final double a;
    public final long b;
    public final long c;

    public /* synthetic */ C2431Xj1(double d, long j) {
        this(d, j, -1L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2431Xj1)) {
            return false;
        }
        C2431Xj1 c2431Xj1 = (C2431Xj1) obj;
        return Double.compare(this.a, c2431Xj1.a) == 0 && this.b == c2431Xj1.b && this.c == c2431Xj1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooSlow(rtf=");
        sb.append(this.a);
        sb.append(", firstAudioMs=");
        sb.append(this.b);
        sb.append(", loadMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }

    public C2431Xj1(double d, long j, long j2) {
        this.a = d;
        this.b = j;
        this.c = j2;
    }
}

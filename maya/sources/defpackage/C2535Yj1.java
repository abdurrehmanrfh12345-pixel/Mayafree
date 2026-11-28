package defpackage;

/* renamed from: Yj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2535Yj1 implements InterfaceC2639Zj1 {
    public final double a;
    public final long b;
    public final long c;
    public final boolean d;

    public /* synthetic */ C2535Yj1(double d, long j, long j2, int i) {
        this(d, j, (i & 4) != 0 ? -1L : j2, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2535Yj1)) {
            return false;
        }
        C2535Yj1 c2535Yj1 = (C2535Yj1) obj;
        return Double.compare(this.a, c2535Yj1.a) == 0 && this.b == c2535Yj1.b && this.c == c2535Yj1.c && this.d == c2535Yj1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + YK1.b(this.c, YK1.b(this.b, Double.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Usable(rtf=");
        sb.append(this.a);
        sb.append(", firstAudioMs=");
        sb.append(this.b);
        sb.append(", loadMs=");
        sb.append(this.c);
        sb.append(", byLicence=");
        return YK1.c(sb, this.d, ")");
    }

    public C2535Yj1(double d, long j, long j2, boolean z) {
        this.a = d;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}

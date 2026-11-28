package defpackage;

/* renamed from: Vj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2223Vj1 {
    public final String a;
    public final int b;
    public final boolean c;
    public final double d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;

    public /* synthetic */ C2223Vj1(String str, int i, boolean z, double d, long j, long j2, long j3) {
        this(str, i, z, d, j, j2, j3, "check");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2223Vj1)) {
            return false;
        }
        C2223Vj1 c2223Vj1 = (C2223Vj1) obj;
        return TX2.b(this.a, c2223Vj1.a) && this.b == c2223Vj1.b && this.c == c2223Vj1.c && Double.compare(this.d, c2223Vj1.d) == 0 && this.e == c2223Vj1.e && this.f == c2223Vj1.f && this.g == c2223Vj1.g && TX2.b(this.h, c2223Vj1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, AbstractC2628Zg2.g(this.d, AbstractC2628Zg2.h(IB0.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Remembered(fingerprint=");
        sb.append(this.a);
        sb.append(", appVersion=");
        sb.append(this.b);
        sb.append(", usable=");
        sb.append(this.c);
        sb.append(", rtf=");
        sb.append(this.d);
        sb.append(", firstAudioMs=");
        sb.append(this.e);
        sb.append(", at=");
        sb.append(this.f);
        sb.append(", loadMs=");
        sb.append(this.g);
        sb.append(", from=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }

    public C2223Vj1(String str, int i, boolean z, double d, long j, long j2, long j3, String str2) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = d;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = str2;
    }
}

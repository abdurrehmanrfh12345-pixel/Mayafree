package defpackage;

/* renamed from: Jc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0948Jc1 {
    public final ST1 a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;

    public C0948Jc1(ST1 st1, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2) {
        z5 = (i2 & 64) != 0 ? false : z5;
        this.a = st1;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = "Maya";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0948Jc1)) {
            return false;
        }
        C0948Jc1 c0948Jc1 = (C0948Jc1) obj;
        return this.a == c0948Jc1.a && this.b == c0948Jc1.b && this.c == c0948Jc1.c && this.d == c0948Jc1.d && this.e == c0948Jc1.e && this.f == c0948Jc1.f && this.g == c0948Jc1.g && TX2.b(this.h, c0948Jc1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(IB0.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MsaConfig(sensitivity=");
        sb.append(this.a);
        sb.append(", followUpSec=");
        sb.append(this.b);
        sb.append(", ownerOnly=");
        sb.append(this.c);
        sb.append(", muteDuringMedia=");
        sb.append(this.d);
        sb.append(", jitContext=");
        sb.append(this.e);
        sb.append(", cloudTranscript=");
        sb.append(this.f);
        sb.append(", interjections=");
        sb.append(this.g);
        sb.append(", assistantName=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}

package defpackage;

/* renamed from: Ap2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0065Ap2 {
    public final long a;
    public final float b;
    public final EnumC6804qM1 c;
    public final long d;
    public final boolean e;
    public final long f;
    public final boolean g;

    public C0065Ap2(long j, float f, EnumC6804qM1 enumC6804qM1, long j2, boolean z, long j3, boolean z2) {
        this.a = j;
        this.b = f;
        this.c = enumC6804qM1;
        this.d = j2;
        this.e = z;
        this.f = j3;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0065Ap2)) {
            return false;
        }
        C0065Ap2 c0065Ap2 = (C0065Ap2) obj;
        return this.a == c0065Ap2.a && Float.compare(this.b, c0065Ap2.b) == 0 && this.c == c0065Ap2.c && this.d == c0065Ap2.d && this.e == c0065Ap2.e && this.f == c0065Ap2.f && this.g == c0065Ap2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + YK1.b(this.f, AbstractC2628Zg2.h(YK1.b(this.d, (this.c.hashCode() + AbstractC3830eU.g(this.b, Long.hashCode(this.a) * 31, 31)) * 31, 31), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TurnRecord(tsMs=");
        sb.append(this.a);
        sb.append(", pDirect=");
        sb.append(this.b);
        sb.append(", action=");
        sb.append(this.c);
        sb.append(", speakerHash=");
        sb.append(this.d);
        sb.append(", isOwner=");
        sb.append(this.e);
        sb.append(", gapMs=");
        sb.append(this.f);
        sb.append(", mayaSpokeAfter=");
        return YK1.c(sb, this.g, ")");
    }
}

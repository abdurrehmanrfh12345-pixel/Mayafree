package defpackage;

/* renamed from: Sw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1964Sw2 {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;
    public final int e;
    public final float f;

    public C1964Sw2(String str, String str2, float f, boolean z, int i, float f2) {
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = z;
        this.e = i;
        this.f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1964Sw2)) {
            return false;
        }
        C1964Sw2 c1964Sw2 = (C1964Sw2) obj;
        return TX2.b(this.a, c1964Sw2.a) && TX2.b(this.b, c1964Sw2.b) && Float.compare(this.c, c1964Sw2.c) == 0 && this.d == c1964Sw2.d && this.e == c1964Sw2.e && Float.compare(this.f, c1964Sw2.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC3637di0.i(this.e, AbstractC2628Zg2.h(AbstractC3830eU.g(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d), 31);
    }

    public final String toString() {
        return "Speaker(name=" + this.a + ", role=" + this.b + ", similarity=" + this.c + ", fresh=" + this.d + ", confidence=" + AbstractC2628Zg2.z(this.e) + ", voicedSec=" + this.f + ")";
    }
}

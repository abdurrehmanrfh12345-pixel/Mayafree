package defpackage;

/* loaded from: classes.dex */
public final class U72 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final float e;

    public U72(long j, boolean z, boolean z2, String str, float f) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U72)) {
            return false;
        }
        U72 u72 = (U72) obj;
        return this.a == u72.a && this.b == u72.b && this.c == u72.c && TX2.b(this.d, u72.d) && Float.compare(this.e, u72.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.h(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), this.d, 31);
    }

    public final String toString() {
        return "SpeakerVerdict(hash=" + this.a + ", isOwner=" + this.b + ", known=" + this.c + ", name=" + this.d + ", similarity=" + this.e + ")";
    }
}

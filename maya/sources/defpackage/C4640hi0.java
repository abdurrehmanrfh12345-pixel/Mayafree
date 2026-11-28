package defpackage;

/* renamed from: hi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4640hi0 extends AbstractC5391ki0 {
    public final int a;
    public final String b;
    public final String c;
    public final Long d;
    public final Long e;

    public C4640hi0(int i, String str, String str2, Long l, Long l2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = l;
        this.e = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4640hi0)) {
            return false;
        }
        C4640hi0 c4640hi0 = (C4640hi0) obj;
        return this.a == c4640hi0.a && TX2.b(this.b, c4640hi0.b) && TX2.b(this.c, c4640hi0.c) && TX2.b(this.d, c4640hi0.d) && TX2.b(this.e, c4640hi0.e);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        return hashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "Failed(code=" + this.a + ", body=" + this.b + ", rateRemaining=" + this.c + ", rateReset=" + this.d + ", retryAfter=" + this.e + ")";
    }
}

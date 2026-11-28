package defpackage;

/* renamed from: lA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5506lA1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C5506lA1(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5506lA1)) {
            return false;
        }
        C5506lA1 c5506lA1 = (C5506lA1) obj;
        return TX2.b(this.a, c5506lA1.a) && TX2.b(this.b, c5506lA1.b) && TX2.b(this.c, c5506lA1.c) && this.d == c5506lA1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayedSong(title=");
        sb.append(this.a);
        sb.append(", artist=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", playedAt=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}

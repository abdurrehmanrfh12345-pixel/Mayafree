package defpackage;

/* loaded from: classes.dex */
public final class Y60 {
    public final Z60 a;
    public final String b;
    public final String c;
    public final long d;

    public Y60(Z60 z60, String str, String str2, long j) {
        this.a = z60;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y60)) {
            return false;
        }
        Y60 y60 = (Y60) obj;
        return this.a == y60.a && TX2.b(this.b, y60.b) && TX2.b(this.c, y60.c) && this.d == y60.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ended(outcome=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class LY {
    public final String a;
    public final boolean b;
    public final String c;
    public final long d;
    public final long e;

    public LY(String str, boolean z, String str2, long j, long j2) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LY)) {
            return false;
        }
        LY ly = (LY) obj;
        return TX2.b(this.a, ly.a) && this.b == ly.b && TX2.b(this.c, ly.c) && this.d == ly.d && this.e == ly.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + YK1.b(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Dm(peer=");
        sb.append(this.a);
        sb.append(", fromMe=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", ts=");
        sb.append(this.d);
        sb.append(", seq=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}

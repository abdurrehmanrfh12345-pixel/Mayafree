package defpackage;

/* loaded from: classes.dex */
public final class PC {
    public final boolean a;
    public final String b;
    public final long c;

    public PC(long j, String str, boolean z) {
        this.a = z;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PC)) {
            return false;
        }
        PC pc = (PC) obj;
        return this.a == pc.a && TX2.b(this.b, pc.b) && this.c == pc.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatLine(fromMaya=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}

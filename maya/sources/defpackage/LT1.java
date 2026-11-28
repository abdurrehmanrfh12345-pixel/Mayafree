package defpackage;

/* loaded from: classes.dex */
public final class LT1 {
    public final int a;
    public final String b;
    public final long c;

    public /* synthetic */ LT1(int i, String str, int i2) {
        this(0L, i, (i2 & 2) != 0 ? "" : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LT1)) {
            return false;
        }
        LT1 lt1 = (LT1) obj;
        return this.a == lt1.a && TX2.b(this.b, lt1.b) && this.c == lt1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ask(asked=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "TOO_LATE" : "WILL_STOP" : "NO_TICKET");
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", pressedAt=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }

    public LT1(long j, int i, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }
}

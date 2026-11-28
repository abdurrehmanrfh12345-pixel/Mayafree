package defpackage;

/* renamed from: sI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7287sI1 extends AI1 {
    public final long a;
    public final int b;
    public final int c;
    public final String d;

    public C7287sI1(int i, int i2, long j, String str) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7287sI1)) {
            return false;
        }
        C7287sI1 c7287sI1 = (C7287sI1) obj;
        return this.a == c7287sI1.a && this.b == c7287sI1.b && this.c == c7287sI1.c && TX2.b(this.d, c7287sI1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LimitWeekly(resetsAtMs=");
        sb.append(this.a);
        sb.append(", used=");
        sb.append(this.b);
        sb.append(", limit=");
        sb.append(this.c);
        sb.append(", moreUrl=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

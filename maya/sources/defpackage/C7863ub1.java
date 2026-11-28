package defpackage;

/* renamed from: ub1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7863ub1 {
    public final int a;
    public final long b;
    public final int c;

    public /* synthetic */ C7863ub1(int i, int i2, int i3, long j) {
        this((i2 & 2) != 0 ? 0L : j, (i2 & 1) != 0 ? 0 : i, 2);
    }

    public static C7863ub1 a(C7863ub1 c7863ub1, int i, long j, int i2) {
        if ((i2 & 1) != 0) {
            i = c7863ub1.a;
        }
        return new C7863ub1(j, i, c7863ub1.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7863ub1)) {
            return false;
        }
        C7863ub1 c7863ub1 = (C7863ub1) obj;
        return this.a == c7863ub1.a && this.b == c7863ub1.b && this.c == c7863ub1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + YK1.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(stage=");
        sb.append(this.a);
        sb.append(", handledMs=");
        sb.append(this.b);
        sb.append(", generation=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }

    public C7863ub1(long j, int i, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}

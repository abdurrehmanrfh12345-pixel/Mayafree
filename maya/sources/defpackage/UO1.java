package defpackage;

/* loaded from: classes.dex */
public final class UO1 {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;

    public UO1(int i, int i2, int i3, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UO1)) {
            return false;
        }
        UO1 uo1 = (UO1) obj;
        return this.a == uo1.a && this.b == uo1.b && this.c == uo1.c && this.d == uo1.d && this.e == uo1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + YK1.b(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Report(sent=");
        sb.append(this.a);
        sb.append(", replaced=");
        sb.append(this.b);
        sb.append(", queueWaits=");
        sb.append(this.c);
        sb.append(", avgBytes=");
        sb.append(this.d);
        sb.append(", ageMaxMs=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}

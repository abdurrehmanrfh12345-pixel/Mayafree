package defpackage;

/* loaded from: classes.dex */
public final class EI0 {
    public final String a;
    public final int b;
    public final long c;

    public EI0(long j, int i, String str) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EI0)) {
            return false;
        }
        EI0 ei0 = (EI0) obj;
        return TX2.b(this.a, ei0.a) && this.b == ei0.b && this.c == ei0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Call(number=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}

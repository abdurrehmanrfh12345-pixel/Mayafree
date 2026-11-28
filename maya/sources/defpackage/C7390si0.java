package defpackage;

/* renamed from: si0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7390si0 {
    public final long a;
    public final int b;
    public final int c;
    public final long d;

    public C7390si0(int i, int i2, long j, long j2) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7390si0)) {
            return false;
        }
        C7390si0 c7390si0 = (C7390si0) obj;
        return this.a == c7390si0.a && this.b == c7390si0.b && this.c == c7390si0.c && this.d == c7390si0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Account(fromDay=");
        sb.append(this.a);
        sb.append(", tasks=");
        sb.append(this.b);
        sb.append(", turns=");
        sb.append(this.c);
        sb.append(", minutes=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}

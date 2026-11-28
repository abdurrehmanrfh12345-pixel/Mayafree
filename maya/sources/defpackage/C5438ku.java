package defpackage;

/* renamed from: ku, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5438ku {
    public final int a;
    public final int b;
    public final int c;

    public C5438ku(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5438ku)) {
            return false;
        }
        C5438ku c5438ku = (C5438ku) obj;
        return this.a == c5438ku.a && this.b == c5438ku.b && this.c == c5438ku.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Batch(week=");
        sb.append(this.a);
        sb.append(", firstDay=");
        sb.append(this.b);
        sb.append(", days=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}

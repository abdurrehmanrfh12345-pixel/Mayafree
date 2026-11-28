package defpackage;

/* renamed from: Jn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0990Jn {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final String e;

    public C0990Jn(int i, int i2, int i3, long j, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0990Jn)) {
            return false;
        }
        C0990Jn c0990Jn = (C0990Jn) obj;
        return this.a == c0990Jn.a && this.b == c0990Jn.b && this.c == c0990Jn.c && this.d == c0990Jn.d && TX2.b(this.e, c0990Jn.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + YK1.b(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Summary(memories=");
        sb.append(this.a);
        sb.append(", conversations=");
        sb.append(this.b);
        sb.append(", favorites=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        sb.append(", appVersion=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}

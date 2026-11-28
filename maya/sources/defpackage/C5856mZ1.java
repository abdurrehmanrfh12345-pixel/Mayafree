package defpackage;

/* renamed from: mZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5856mZ1 {
    public final String a;
    public final int b;
    public final long c;
    public final long d;
    public final boolean e;

    public C5856mZ1(int i, long j, long j2, String str, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5856mZ1)) {
            return false;
        }
        C5856mZ1 c5856mZ1 = (C5856mZ1) obj;
        return TX2.b(this.a, c5856mZ1.a) && this.b == c5856mZ1.b && this.c == c5856mZ1.c && this.d == c5856mZ1.d && this.e == c5856mZ1.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + YK1.b(this.d, YK1.b(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Collection(name=");
        sb.append(this.a);
        sb.append(", docs=");
        sb.append(this.b);
        sb.append(", bytes=");
        sb.append(this.c);
        sb.append(", lastMs=");
        sb.append(this.d);
        sb.append(", private=");
        return YK1.c(sb, this.e, ")");
    }
}

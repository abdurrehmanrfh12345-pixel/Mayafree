package defpackage;

/* renamed from: yD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8768yD2 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    public C8768yD2(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8768yD2)) {
            return false;
        }
        C8768yD2 c8768yD2 = (C8768yD2) obj;
        return this.a == c8768yD2.a && this.b == c8768yD2.b && this.c == c8768yD2.c && TX2.b(this.d, c8768yD2.d);
    }

    public final int hashCode() {
        int d = IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        String str = this.d;
        return d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(attempted=");
        sb.append(this.a);
        sb.append(", written=");
        sb.append(this.b);
        sb.append(", consumed=");
        sb.append(this.c);
        sb.append(", skippedReason=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

package defpackage;

/* renamed from: rz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7210rz2 {
    public final long a;
    public final String b;
    public final int c;
    public final int d;
    public final float e;
    public final String f;

    public C7210rz2(long j, String str, int i, int i2, float f, String str2) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = f;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7210rz2)) {
            return false;
        }
        C7210rz2 c7210rz2 = (C7210rz2) obj;
        return this.a == c7210rz2.a && TX2.b(this.b, c7210rz2.b) && this.c == c7210rz2.c && this.d == c7210rz2.d && Float.compare(this.e, c7210rz2.e) == 0 && TX2.b(this.f, c7210rz2.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC3830eU.g(this.e, IB0.d(this.d, IB0.d(this.c, AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Miss(atMs=");
        sb.append(this.a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", streak=");
        sb.append(this.c);
        sb.append(", patience=");
        sb.append(this.d);
        sb.append(", peak=");
        sb.append(this.e);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}

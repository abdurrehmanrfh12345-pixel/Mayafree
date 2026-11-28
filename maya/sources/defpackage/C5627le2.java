package defpackage;

/* renamed from: le2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5627le2 {
    public final double a;
    public final double b;
    public final boolean c;
    public final String d;

    public C5627le2(double d, double d2, boolean z, String str) {
        this.a = d;
        this.b = d2;
        this.c = z;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5627le2)) {
            return false;
        }
        C5627le2 c5627le2 = (C5627le2) obj;
        return Double.compare(this.a, c5627le2.a) == 0 && Double.compare(this.b, c5627le2.b) == 0 && this.c == c5627le2.c && TX2.b(this.d, c5627le2.d);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.g(this.b, Double.hashCode(this.a) * 31, 31), 31, this.c);
        String str = this.d;
        return h + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Known(updatedAt=");
        sb.append(this.a);
        sb.append(", createdAt=");
        sb.append(this.b);
        sb.append(", deleted=");
        sb.append(this.c);
        sb.append(", fingerprint=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

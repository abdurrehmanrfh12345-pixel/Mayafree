package defpackage;

/* renamed from: Rz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1872Rz2 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final boolean e;

    public C1872Rz2(boolean z, boolean z2, String str, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1872Rz2)) {
            return false;
        }
        C1872Rz2 c1872Rz2 = (C1872Rz2) obj;
        return this.a == c1872Rz2.a && this.b == c1872Rz2.b && TX2.b(this.c, c1872Rz2.c) && this.d == c1872Rz2.d && this.e == c1872Rz2.e;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.h((h + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("View(remove=");
        sb.append(this.a);
        sb.append(", busy=");
        sb.append(this.b);
        sb.append(", line=");
        sb.append(this.c);
        sb.append(", problem=");
        sb.append(this.d);
        sb.append(", picker=");
        return YK1.c(sb, this.e, ")");
    }
}

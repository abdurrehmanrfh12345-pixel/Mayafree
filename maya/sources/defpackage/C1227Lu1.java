package defpackage;

/* renamed from: Lu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1227Lu1 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public C1227Lu1(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1227Lu1)) {
            return false;
        }
        C1227Lu1 c1227Lu1 = (C1227Lu1) obj;
        return TX2.b(this.a, c1227Lu1.a) && TX2.b(this.b, c1227Lu1.b) && TX2.b(this.c, c1227Lu1.c) && this.d == c1227Lu1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Who(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", contact=");
        sb.append(this.c);
        sb.append(", owner=");
        return YK1.c(sb, this.d, ")");
    }
}

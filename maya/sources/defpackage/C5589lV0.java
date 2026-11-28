package defpackage;

/* renamed from: lV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5589lV0 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    public C5589lV0(int i, int i2, String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5589lV0)) {
            return false;
        }
        C5589lV0 c5589lV0 = (C5589lV0) obj;
        return TX2.b(this.a, c5589lV0.a) && TX2.b(this.b, c5589lV0.b) && TX2.b(this.c, c5589lV0.c) && this.d == c5589lV0.d && this.e == c5589lV0.e && this.f == c5589lV0.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + IB0.d(this.e, IB0.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Info(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", firmware=");
        sb.append(this.c);
        sb.append(", channels=");
        sb.append(this.d);
        sb.append(", protocol=");
        sb.append(this.e);
        sb.append(", passwordDefault=");
        return YK1.c(sb, this.f, ")");
    }
}

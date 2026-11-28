package defpackage;

/* renamed from: yn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8910yn0 {
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;

    public C8910yn0(int i, int i2, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8910yn0)) {
            return false;
        }
        C8910yn0 c8910yn0 = (C8910yn0) obj;
        return this.a == c8910yn0.a && TX2.b(this.b, c8910yn0.b) && this.c == c8910yn0.c && TX2.b(this.d, c8910yn0.d) && TX2.b(this.e, c8910yn0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(IB0.d(this.c, AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeChannel(ch=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", gpio=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", state=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}

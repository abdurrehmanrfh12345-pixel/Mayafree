package defpackage;

/* renamed from: de2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3623de2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public C3623de2(int i, int i2, String str, String str2, String str3) {
        str = (i2 & 2) != 0 ? "" : str;
        str2 = (i2 & 4) != 0 ? "" : str2;
        str3 = (i2 & 8) != 0 ? "" : str3;
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3623de2)) {
            return false;
        }
        C3623de2 c3623de2 = (C3623de2) obj;
        return this.a == c3623de2.a && TX2.b(this.b, c3623de2.b) && TX2.b(this.c, c3623de2.c) && TX2.b(this.d, c3623de2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "QUICK_SETTINGS" : "PAGE" : "DIRECT");
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", pkg=");
        sb.append(this.c);
        sb.append(", cls=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

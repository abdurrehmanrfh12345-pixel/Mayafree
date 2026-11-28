package defpackage;

/* loaded from: classes.dex */
public final class V90 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public V90(long j, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V90)) {
            return false;
        }
        V90 v90 = (V90) obj;
        return this.a == v90.a && TX2.b(this.b, v90.b) && TX2.b(this.c, v90.c) && this.d == v90.d && this.e == v90.e && this.f == v90.f && this.g == v90.g && this.h == v90.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(IB0.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Favorite(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", number=");
        sb.append(this.c);
        sb.append(", priority=");
        sb.append(this.d);
        sb.append(", isSos=");
        sb.append(this.e);
        sb.append(", sms=");
        sb.append(this.f);
        sb.append(", whatsapp=");
        sb.append(this.g);
        sb.append(", call=");
        return YK1.c(sb, this.h, ")");
    }
}

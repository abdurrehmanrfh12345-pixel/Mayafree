package defpackage;

/* renamed from: f50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3982f50 {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final String j;

    public C3982f50(int i, int i2, boolean z, boolean z2, String str, boolean z3, boolean z4, String str2, String str3, String str4) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
        this.e = str;
        this.f = z3;
        this.g = z4;
        this.h = str2;
        this.i = str3;
        this.j = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3982f50)) {
            return false;
        }
        C3982f50 c3982f50 = (C3982f50) obj;
        return this.a == c3982f50.a && this.b == c3982f50.b && this.c == c3982f50.c && this.d == c3982f50.d && TX2.b(this.e, c3982f50.e) && this.f == c3982f50.f && this.g == c3982f50.g && TX2.b(this.h, c3982f50.h) && TX2.b(this.i, c3982f50.i) && TX2.b(this.j, c3982f50.j);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.h(IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), this.e, 31), 31, this.f), 31, this.g);
        String str = this.h;
        int i = AbstractC2628Zg2.i((h + (str == null ? 0 : str.hashCode())) * 31, this.i, 31);
        String str2 = this.j;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeContext(hourOfDay=");
        sb.append(this.a);
        sb.append(", dayOfWeek=");
        sb.append(this.b);
        sb.append(", isWeekend=");
        sb.append(this.c);
        sb.append(", charging=");
        sb.append(this.d);
        sb.append(", networkType=");
        sb.append(this.e);
        sb.append(", headphonesConnected=");
        sb.append(this.f);
        sb.append(", screenOn=");
        sb.append(this.g);
        sb.append(", foregroundApp=");
        sb.append(this.h);
        sb.append(", regime=");
        sb.append(this.i);
        sb.append(", locationLabel=");
        return AbstractC6454oy.g(sb, this.j, ")");
    }
}

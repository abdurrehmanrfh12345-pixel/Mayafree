package defpackage;

/* renamed from: la1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5610la1 {
    public final EnumC2390Wz0 a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final String f;
    public final Long g;

    public C5610la1(EnumC2390Wz0 enumC2390Wz0, String str, int i, String str2, int i2, String str3, Long l) {
        this.a = enumC2390Wz0;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = i2;
        this.f = str3;
        this.g = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5610la1)) {
            return false;
        }
        C5610la1 c5610la1 = (C5610la1) obj;
        return this.a == c5610la1.a && TX2.b(this.b, c5610la1.b) && this.c == c5610la1.c && TX2.b(this.d, c5610la1.d) && this.e == c5610la1.e && TX2.b(this.f, c5610la1.f) && TX2.b(this.g, c5610la1.g);
    }

    public final int hashCode() {
        int i = AbstractC3637di0.i(this.e, AbstractC2628Zg2.i(IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), 31);
        String str = this.f;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.g;
        return hashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(end=");
        sb.append(this.a);
        sb.append(", report=");
        sb.append(this.b);
        sb.append(", toolCalls=");
        sb.append(this.c);
        sb.append(", task=");
        sb.append(this.d);
        sb.append(", kind=");
        int i = this.e;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "TERMUX" : "PLAYBOOK" : "PLAIN");
        sb.append(", skill=");
        sb.append(this.f);
        sb.append(", resetAtMs=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}

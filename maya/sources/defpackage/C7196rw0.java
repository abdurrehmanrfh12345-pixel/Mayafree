package defpackage;

/* renamed from: rw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7196rw0 {
    public final String a;
    public final C5756mA1 b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final Integer g;

    public C7196rw0(String str, C5756mA1 c5756mA1, String str2, String str3, int i, String str4, Integer num) {
        this.a = str;
        this.b = c5756mA1;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = str4;
        this.g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7196rw0)) {
            return false;
        }
        C7196rw0 c7196rw0 = (C7196rw0) obj;
        return TX2.b(this.a, c7196rw0.a) && TX2.b(this.b, c7196rw0.b) && TX2.b(this.c, c7196rw0.c) && TX2.b(this.d, c7196rw0.d) && this.e == c7196rw0.e && TX2.b(this.f, c7196rw0.f) && TX2.b(this.g, c7196rw0.g);
    }

    public final int hashCode() {
        int d = IB0.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31), 31);
        String str = this.f;
        int hashCode = (d + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.g;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "IncomingInvite(invite=" + this.a + ", from=" + this.b + ", game=" + this.c + ", optionsJson=" + this.d + ", expiresInSec=" + this.e + ", room=" + this.f + ", size=" + this.g + ")";
    }
}

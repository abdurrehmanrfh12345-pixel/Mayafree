package defpackage;

/* renamed from: lA0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5505lA0 extends AbstractC4100fY2 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;

    public C5505lA0(String str, String str2, String str3, Integer num, Integer num2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5505lA0)) {
            return false;
        }
        C5505lA0 c5505lA0 = (C5505lA0) obj;
        return TX2.b(this.a, c5505lA0.a) && TX2.b(this.b, c5505lA0.b) && TX2.b(this.c, c5505lA0.c) && TX2.b(this.d, c5505lA0.d) && TX2.b(this.e, c5505lA0.e);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
        Integer num = this.d;
        int hashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Err(code=" + this.a + ", msg=" + this.b + ", reason=" + this.c + ", waiting=" + this.d + ", online=" + this.e + ")";
    }
}

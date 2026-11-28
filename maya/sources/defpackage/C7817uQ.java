package defpackage;

/* renamed from: uQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7817uQ {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final String i;

    public C7817uQ(long j, String str, String str2, String str3, long j2, int i, boolean z, boolean z2, String str4) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j2;
        this.f = i;
        this.g = z;
        this.h = z2;
        this.i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7817uQ)) {
            return false;
        }
        C7817uQ c7817uQ = (C7817uQ) obj;
        return this.a == c7817uQ.a && TX2.b(this.b, c7817uQ.b) && TX2.b(this.c, c7817uQ.c) && TX2.b(this.d, c7817uQ.d) && this.e == c7817uQ.e && this.f == c7817uQ.f && this.g == c7817uQ.g && this.h == c7817uQ.h && TX2.b(this.i, c7817uQ.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(IB0.d(this.f, YK1.b(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentRecord(id=");
        sb.append(this.a);
        sb.append(", userId=");
        sb.append(this.b);
        sb.append(", deviceId=");
        sb.append(this.c);
        sb.append(", level=");
        sb.append(this.d);
        sb.append(", optedInAt=");
        sb.append(this.e);
        sb.append(", termsVersion=");
        sb.append(this.f);
        sb.append(", ageDeclared18Plus=");
        sb.append(this.g);
        sb.append(", paymentVerified=");
        sb.append(this.h);
        sb.append(", event=");
        return AbstractC6454oy.g(sb, this.i, ")");
    }
}

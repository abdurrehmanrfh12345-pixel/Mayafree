package defpackage;

/* renamed from: cH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3279cH1 {
    public final String a;
    public final String b;
    public final double c;
    public final String d;

    public C3279cH1(String str, String str2, double d, String str3) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3279cH1)) {
            return false;
        }
        C3279cH1 c3279cH1 = (C3279cH1) obj;
        return TX2.b(this.a, c3279cH1.a) && TX2.b(this.b, c3279cH1.b) && Double.compare(this.c, c3279cH1.c) == 0 && TX2.b(this.d, c3279cH1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralEntry(refereeEmail=");
        sb.append(this.a);
        sb.append(", plan=");
        sb.append(this.b);
        sb.append(", amount=");
        sb.append(this.c);
        sb.append(", status=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

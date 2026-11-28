package defpackage;

/* renamed from: gn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4410gn1 {
    public final Double a;
    public final Double b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public C4410gn1(Double d, Double d2, Long l, String str, String str2, String str3, String str4) {
        this.a = d;
        this.b = d2;
        this.c = l;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4410gn1)) {
            return false;
        }
        C4410gn1 c4410gn1 = (C4410gn1) obj;
        return TX2.b(this.a, c4410gn1.a) && TX2.b(this.b, c4410gn1.b) && TX2.b(this.c, c4410gn1.c) && TX2.b(this.d, c4410gn1.d) && TX2.b(this.e, c4410gn1.e) && TX2.b(this.f, c4410gn1.f) && TX2.b(this.g, c4410gn1.g);
    }

    public final int hashCode() {
        Double d = this.a;
        int hashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        int hashCode2 = (hashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l = this.c;
        return this.g.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i((hashCode2 + (l != null ? l.hashCode() : 0)) * 31, this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpsPlaceInfo(lat=");
        sb.append(this.a);
        sb.append(", lon=");
        sb.append(this.b);
        sb.append(", fixAgeSec=");
        sb.append(this.c);
        sb.append(", area=");
        sb.append(this.d);
        sb.append(", country=");
        sb.append(this.e);
        sb.append(", carrier=");
        sb.append(this.f);
        sb.append(", netType=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}

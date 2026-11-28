package defpackage;

/* loaded from: classes.dex */
public final class OL1 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final C0740Hc1 f;
    public final String g;

    public OL1(int i, C0740Hc1 c0740Hc1, String str, String str2, String str3, String str4, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = c0740Hc1;
        this.g = str4;
    }

    public static OL1 a(OL1 ol1, String str, String str2, int i) {
        int i2 = ol1.a;
        if ((i & 2) != 0) {
            str = ol1.b;
        }
        String str3 = str;
        String str4 = ol1.c;
        String str5 = ol1.d;
        boolean z = ol1.e;
        C0740Hc1 c0740Hc1 = ol1.f;
        if ((i & 64) != 0) {
            str2 = ol1.g;
        }
        ol1.getClass();
        return new OL1(i2, c0740Hc1, str3, str4, str5, str2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OL1)) {
            return false;
        }
        OL1 ol1 = (OL1) obj;
        return this.a == ol1.a && TX2.b(this.b, ol1.b) && TX2.b(this.c, ol1.c) && TX2.b(this.d, ol1.d) && this.e == ol1.e && TX2.b(this.f, ol1.f) && TX2.b(this.g, ol1.g);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e);
        C0740Hc1 c0740Hc1 = this.f;
        int hashCode = (h + (c0740Hc1 == null ? 0 : c0740Hc1.hashCode())) * 31;
        String str = this.g;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomMove(seq=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", moveJson=");
        sb.append(this.c);
        sb.append(", hash=");
        sb.append(this.d);
        sb.append(", byMaya=");
        sb.append(this.e);
        sb.append(", end=");
        sb.append(this.f);
        sb.append(", turn=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}

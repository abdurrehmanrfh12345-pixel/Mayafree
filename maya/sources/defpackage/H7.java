package defpackage;

/* loaded from: classes.dex */
public final class H7 extends J7 {
    public final EnumC5044jK0 a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final AbstractC6829qS2 f;

    public H7(EnumC5044jK0 enumC5044jK0, String str, String str2, int i, String str3, AbstractC6829qS2 abstractC6829qS2, int i2) {
        str2 = (i2 & 4) != 0 ? "" : str2;
        i = (i2 & 8) != 0 ? 0 : i;
        str3 = (i2 & 16) != 0 ? "" : str3;
        abstractC6829qS2 = (i2 & 32) != 0 ? null : abstractC6829qS2;
        this.a = enumC5044jK0;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = abstractC6829qS2;
    }

    public final EnumC5044jK0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H7)) {
            return false;
        }
        H7 h7 = (H7) obj;
        return this.a == h7.a && TX2.b(this.b, h7.b) && TX2.b(this.c, h7.c) && this.d == h7.d && TX2.b(this.e, h7.e) && TX2.b(this.f, h7.f);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(IB0.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31);
        AbstractC6829qS2 abstractC6829qS2 = this.f;
        return i + (abstractC6829qS2 == null ? 0 : abstractC6829qS2.hashCode());
    }

    public final String toString() {
        return "Failed(fault=" + this.a + ", detail=" + this.b + ", partial=" + this.c + ", status=" + this.d + ", raw=" + this.e + ", plan=" + this.f + ")";
    }
}

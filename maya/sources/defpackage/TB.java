package defpackage;

/* loaded from: classes.dex */
public final class TB {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public TB(String str, String str2, String str3, String str4, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TB)) {
            return false;
        }
        TB tb = (TB) obj;
        return TX2.b(this.a, tb.a) && TX2.b(this.b, tb.b) && TX2.b(this.c, tb.c) && TX2.b(this.d, tb.d) && this.e == tb.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CatalogSkill(name=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", file=");
        sb.append(this.c);
        sb.append(", updated=");
        sb.append(this.d);
        sb.append(", seed=");
        return YK1.c(sb, this.e, ")");
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class ZL1 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;

    public ZL1(Integer num, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZL1)) {
            return false;
        }
        ZL1 zl1 = (ZL1) obj;
        return TX2.b(this.a, zl1.a) && TX2.b(this.b, zl1.b) && TX2.b(this.c, zl1.c) && TX2.b(this.d, zl1.d);
    }

    public final int hashCode() {
        String str = this.a;
        int i = AbstractC2628Zg2.i((str == null ? 0 : str.hashCode()) * 31, this.b, 31);
        Integer num = this.c;
        int hashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomResult(winner=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", seq=");
        sb.append(this.c);
        sb.append(", by=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

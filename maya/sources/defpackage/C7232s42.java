package defpackage;

/* renamed from: s42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7232s42 {
    public final int a;
    public final String b;
    public final Integer c;
    public final boolean d;

    public C7232s42(int i, String str, Integer num, boolean z) {
        this.a = i;
        this.b = str;
        this.c = num;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7232s42)) {
            return false;
        }
        C7232s42 c7232s42 = (C7232s42) obj;
        return this.a == c7232s42.a && TX2.b(this.b, c7232s42.b) && TX2.b(this.c, c7232s42.c) && this.d == c7232s42.d;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
        Integer num = this.c;
        return Boolean.hashCode(this.d) + ((i + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "ENDED" : "ABORTED" : "LOST" : "WON");
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", winnerSeat=");
        sb.append(this.c);
        sb.append(", fromRules=");
        return YK1.c(sb, this.d, ")");
    }
}

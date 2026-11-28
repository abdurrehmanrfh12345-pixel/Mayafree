package defpackage;

/* loaded from: classes.dex */
public final class VJ0 {
    public final String a;
    public final Boolean b;
    public final String c;
    public final boolean d;

    public VJ0(String str, Boolean bool, String str2, boolean z) {
        this.a = str;
        this.b = bool;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VJ0)) {
            return false;
        }
        VJ0 vj0 = (VJ0) obj;
        return TX2.b(this.a, vj0.a) && TX2.b(this.b, vj0.b) && TX2.b(this.c, vj0.c) && this.d == vj0.d;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i((hashCode + (bool == null ? 0 : bool.hashCode())) * 31, this.c, 31);
    }

    public final String toString() {
        return "LiveLine(opponent=" + this.a + ", myTurn=" + this.b + ", turnName=" + this.c + ", group=" + this.d + ")";
    }
}

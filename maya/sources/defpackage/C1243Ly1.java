package defpackage;

/* renamed from: Ly1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1243Ly1 extends MS2 {
    public final String b;
    public final Integer c;
    public final Integer d;
    public final Integer e;

    public C1243Ly1(String str, Integer num, Integer num2, Integer num3) {
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1243Ly1)) {
            return false;
        }
        C1243Ly1 c1243Ly1 = (C1243Ly1) obj;
        return TX2.b(this.b, c1243Ly1.b) && TX2.b(this.c, c1243Ly1.c) && TX2.b(this.d, c1243Ly1.d) && TX2.b(this.e, c1243Ly1.e);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        Integer num = this.c;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        return hashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "QueueStatus(game=" + this.b + ", waiting=" + this.c + ", online=" + this.d + ", size=" + this.e + ")";
    }
}

package defpackage;

/* renamed from: vS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8076vS0 extends AbstractC8966z03 {
    public final String b;
    public final Integer c;
    public final Integer d;
    public final Integer e;

    public C8076vS0(String str, Integer num, Integer num2, Integer num3) {
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8076vS0)) {
            return false;
        }
        C8076vS0 c8076vS0 = (C8076vS0) obj;
        return TX2.b(this.b, c8076vS0.b) && TX2.b(this.c, c8076vS0.c) && TX2.b(this.d, c8076vS0.d) && TX2.b(this.e, c8076vS0.e);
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
        return "Status(game=" + this.b + ", waiting=" + this.c + ", online=" + this.d + ", size=" + this.e + ")";
    }
}

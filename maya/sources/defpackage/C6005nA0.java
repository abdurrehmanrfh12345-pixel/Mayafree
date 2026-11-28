package defpackage;

/* renamed from: nA0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6005nA0 extends AbstractC4100fY2 {
    public final Integer a;
    public final Integer b;

    public C6005nA0(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6005nA0)) {
            return false;
        }
        C6005nA0 c6005nA0 = (C6005nA0) obj;
        return TX2.b(this.a, c6005nA0.a) && TX2.b(this.b, c6005nA0.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Ok(waiting=" + this.a + ", online=" + this.b + ")";
    }
}

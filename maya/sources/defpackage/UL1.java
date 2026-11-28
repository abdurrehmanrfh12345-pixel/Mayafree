package defpackage;

/* loaded from: classes.dex */
public final class UL1 extends PX2 {
    public final String a;
    public final int b;
    public final int c;

    public UL1(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UL1)) {
            return false;
        }
        UL1 ul1 = (UL1) obj;
        return TX2.b(this.a, ul1.a) && this.b == ul1.b && this.c == ul1.c;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Dispute(room=" + this.a + ", seq=" + this.b + ", why=" + YK1.m(this.c) + ")";
    }
}

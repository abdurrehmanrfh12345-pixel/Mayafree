package defpackage;

/* renamed from: Rq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1835Rq1 extends AbstractC2355Wq1 {
    public final String a;
    public final EnumC5932ms1 b;

    public C1835Rq1(String str, EnumC5932ms1 enumC5932ms1) {
        this.a = str;
        this.b = enumC5932ms1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1835Rq1)) {
            return false;
        }
        C1835Rq1 c1835Rq1 = (C1835Rq1) obj;
        return TX2.b(this.a, c1835Rq1.a) && this.b == c1835Rq1.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ended(text=" + this.a + ", state=" + this.b + ")";
    }
}

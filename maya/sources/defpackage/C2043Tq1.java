package defpackage;

/* renamed from: Tq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2043Tq1 extends AbstractC2355Wq1 {
    public final String a;
    public final C3677ds1 b;

    public C2043Tq1(String str, C3677ds1 c3677ds1) {
        this.a = str;
        this.b = c3677ds1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2043Tq1)) {
            return false;
        }
        C2043Tq1 c2043Tq1 = (C2043Tq1) obj;
        return TX2.b(this.a, c2043Tq1.a) && TX2.b(this.b, c2043Tq1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C3677ds1 c3677ds1 = this.b;
        return hashCode + (c3677ds1 == null ? 0 : c3677ds1.hashCode());
    }

    public final String toString() {
        return "Running(text=" + this.a + ", job=" + this.b + ")";
    }
}

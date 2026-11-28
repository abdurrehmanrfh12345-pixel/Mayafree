package defpackage;

/* renamed from: Sq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1939Sq1 extends AbstractC2355Wq1 {
    public final C3677ds1 a;

    public C1939Sq1(C3677ds1 c3677ds1) {
        this.a = c3677ds1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1939Sq1) && TX2.b(this.a, ((C1939Sq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Repeat(job=" + this.a + ")";
    }
}

package defpackage;

/* renamed from: Jd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0950Jd extends AbstractC1054Kd {
    public final int a;

    public C0950Jd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0950Jd) && this.a == ((C0950Jd) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Unverified(cause=" + AbstractC4244g8.u(this.a) + ")";
    }
}

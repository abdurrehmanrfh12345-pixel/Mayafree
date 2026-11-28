package defpackage;

/* renamed from: cz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3454cz0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;

    public C3454cz0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = i;
        this.g = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3454cz0)) {
            return false;
        }
        C3454cz0 c3454cz0 = (C3454cz0) obj;
        return this.a == c3454cz0.a && this.b == c3454cz0.b && this.c == c3454cz0.c && this.d == c3454cz0.d && this.e == c3454cz0.e && this.f == c3454cz0.f && this.g == c3454cz0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + IB0.d(this.f, AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Evidence(paymentVerified=");
        sb.append(this.a);
        sb.append(", ageDeclared18Plus=");
        sb.append(this.b);
        sb.append(", warningAcknowledged=");
        sb.append(this.c);
        sb.append(", consentRecorded=");
        sb.append(this.d);
        sb.append(", safetyHold=");
        sb.append(this.e);
        sb.append(", acceptedTermsVersion=");
        sb.append(this.f);
        sb.append(", minorLock=");
        return YK1.c(sb, this.g, ")");
    }
}

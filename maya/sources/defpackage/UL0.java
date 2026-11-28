package defpackage;

/* loaded from: classes.dex */
public final class UL0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public /* synthetic */ UL0(boolean z) {
        this(z, false, false, false, false, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UL0)) {
            return false;
        }
        UL0 ul0 = (UL0) obj;
        return this.a == ul0.a && this.b == ul0.b && this.c == ul0.c && this.d == ul0.d && this.e == ul0.e && this.f == ul0.f && this.g == ul0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Evidence(enabled=");
        sb.append(this.a);
        sb.append(", locked=");
        sb.append(this.b);
        sb.append(", inAppSession=");
        sb.append(this.c);
        sb.append(", uiUnlockedRecently=");
        sb.append(this.d);
        sb.append(", voiceOwner=");
        sb.append(this.e);
        sb.append(", fingerRecently=");
        sb.append(this.f);
        sb.append(", ownersScheduledRun=");
        return YK1.c(sb, this.g, ")");
    }

    public UL0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
    }
}

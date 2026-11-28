package defpackage;

/* renamed from: Ro, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1825Ro {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public C1825Ro(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825Ro)) {
            return false;
        }
        C1825Ro c1825Ro = (C1825Ro) obj;
        return this.a == c1825Ro.a && this.b == c1825Ro.b && this.c == c1825Ro.c && this.d == c1825Ro.d && this.e == c1825Ro.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flags(enabled=");
        sb.append(this.a);
        sb.append(", keepWakeWord=");
        sb.append(this.b);
        sb.append(", keepScreenAwareness=");
        sb.append(this.c);
        sb.append(", keepGuardianMonitor=");
        sb.append(this.d);
        sb.append(", keepCharacter=");
        return YK1.c(sb, this.e, ")");
    }
}

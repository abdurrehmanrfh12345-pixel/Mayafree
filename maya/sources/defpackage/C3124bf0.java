package defpackage;

/* renamed from: bf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3124bf0 {
    public final C0142Bj a;
    public final EnumC2873af0 b;
    public final int c;
    public final boolean d;

    public C3124bf0(C0142Bj c0142Bj, EnumC2873af0 enumC2873af0, int i, boolean z) {
        this.a = c0142Bj;
        this.b = enumC2873af0;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3124bf0)) {
            return false;
        }
        C3124bf0 c3124bf0 = (C3124bf0) obj;
        return TX2.b(this.a, c3124bf0.a) && this.b == c3124bf0.b && this.c == c3124bf0.c && this.d == c3124bf0.d;
    }

    public final int hashCode() {
        C0142Bj c0142Bj = this.a;
        int hashCode = (c0142Bj == null ? 0 : c0142Bj.hashCode()) * 31;
        EnumC2873af0 enumC2873af0 = this.b;
        return Boolean.hashCode(this.d) + IB0.d(this.c, (hashCode + (enumC2873af0 != null ? enumC2873af0.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(pick=");
        sb.append(this.a);
        sb.append(", trouble=");
        sb.append(this.b);
        sb.append(", probes=");
        sb.append(this.c);
        sb.append(", changed=");
        return YK1.c(sb, this.d, ")");
    }
}

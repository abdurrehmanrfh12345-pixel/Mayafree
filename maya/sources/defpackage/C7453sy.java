package defpackage;

/* renamed from: sy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7453sy {
    public final boolean a;
    public final String b;
    public final String c;

    public C7453sy(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7453sy)) {
            return false;
        }
        C7453sy c7453sy = (C7453sy) obj;
        return this.a == c7453sy.a && TX2.b(this.b, c7453sy.b) && TX2.b(this.c, c7453sy.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(success=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

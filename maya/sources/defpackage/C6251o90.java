package defpackage;

/* renamed from: o90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6251o90 {
    public final boolean a;
    public final String b;
    public final String c;

    public C6251o90(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6251o90)) {
            return false;
        }
        C6251o90 c6251o90 = (C6251o90) obj;
        return this.a == c6251o90.a && TX2.b(this.b, c6251o90.b) && TX2.b(this.c, c6251o90.c);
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

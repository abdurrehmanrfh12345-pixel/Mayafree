package defpackage;

/* renamed from: jT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5081jT1 {
    public final boolean a;
    public final String b;
    public final String c;

    public C5081jT1(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5081jT1)) {
            return false;
        }
        C5081jT1 c5081jT1 = (C5081jT1) obj;
        return this.a == c5081jT1.a && TX2.b(this.b, c5081jT1.b) && TX2.b(this.c, c5081jT1.c);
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

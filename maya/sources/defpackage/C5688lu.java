package defpackage;

/* renamed from: lu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5688lu {
    public final boolean a;
    public final String b;
    public final String c;

    public C5688lu(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5688lu)) {
            return false;
        }
        C5688lu c5688lu = (C5688lu) obj;
        return this.a == c5688lu.a && TX2.b(this.b, c5688lu.b) && TX2.b(this.c, c5688lu.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

package defpackage;

/* renamed from: be2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3122be2 {
    public final boolean a;
    public final String b;
    public final String c;

    public C3122be2(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3122be2)) {
            return false;
        }
        C3122be2 c3122be2 = (C3122be2) obj;
        return this.a == c3122be2.a && TX2.b(this.b, c3122be2.b) && TX2.b(this.c, c3122be2.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reply(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

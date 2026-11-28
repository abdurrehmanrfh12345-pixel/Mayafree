package defpackage;

/* renamed from: Pm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1610Pm0 {
    public final String a;
    public final String b;
    public final boolean c;

    public C1610Pm0(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1610Pm0)) {
            return false;
        }
        C1610Pm0 c1610Pm0 = (C1610Pm0) obj;
        return TX2.b(this.a, c1610Pm0.a) && TX2.b(this.b, c1610Pm0.b) && this.c == c1610Pm0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(language=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", mine=");
        return YK1.c(sb, this.c, ")");
    }
}

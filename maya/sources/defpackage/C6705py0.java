package defpackage;

/* renamed from: py0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6705py0 {
    public final boolean a;
    public final String b;
    public final String c;

    public C6705py0(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6705py0)) {
            return false;
        }
        C6705py0 c6705py0 = (C6705py0) obj;
        return this.a == c6705py0.a && TX2.b(this.b, c6705py0.b) && TX2.b(this.c, c6705py0.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(ok=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}

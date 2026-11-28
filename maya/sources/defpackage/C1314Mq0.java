package defpackage;

/* renamed from: Mq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1314Mq0 {
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public C1314Mq0(String str, String str2, String str3, String str4, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1314Mq0)) {
            return false;
        }
        C1314Mq0 c1314Mq0 = (C1314Mq0) obj;
        return this.a == c1314Mq0.a && TX2.b(this.b, c1314Mq0.b) && TX2.b(this.c, c1314Mq0.c) && TX2.b(this.d, c1314Mq0.d) && TX2.b(this.e, c1314Mq0.e);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        String str = this.d;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskResult(ok=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", summary=");
        sb.append(this.c);
        sb.append(", url=");
        sb.append(this.d);
        sb.append(", error=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}

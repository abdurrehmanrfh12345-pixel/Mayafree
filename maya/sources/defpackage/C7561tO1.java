package defpackage;

/* renamed from: tO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7561tO1 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;

    public C7561tO1(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7561tO1)) {
            return false;
        }
        C7561tO1 c7561tO1 = (C7561tO1) obj;
        return TX2.b(this.a, c7561tO1.a) && this.b == c7561tO1.b && TX2.b(this.c, c7561tO1.c) && TX2.b(this.d, c7561tO1.d);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int hashCode = (h + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(tool=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", reason=");
        sb.append(this.c);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}

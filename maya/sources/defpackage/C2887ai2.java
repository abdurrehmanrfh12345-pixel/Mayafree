package defpackage;

/* renamed from: ai2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2887ai2 {
    public final boolean a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final Boolean e;
    public final boolean f;

    public /* synthetic */ C2887ai2() {
        this(false, "", "", null, null, false);
    }

    public final boolean a() {
        return AbstractC2396Xa2.u(this.b, "googleplay", true) || TX2.b(this.c, "com.android.vending");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2887ai2)) {
            return false;
        }
        C2887ai2 c2887ai2 = (C2887ai2) obj;
        return this.a == c2887ai2.a && TX2.b(this.b, c2887ai2.b) && TX2.b(this.c, c2887ai2.c) && TX2.b(this.d, c2887ai2.d) && TX2.b(this.e, c2887ai2.e) && this.f == c2887ai2.f;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        Boolean bool = this.d;
        int hashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.e;
        return Boolean.hashCode(this.f) + ((hashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Facts(installed=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", installer=");
        sb.append(this.c);
        sb.append(", permissionDefined=");
        sb.append(this.d);
        sb.append(", serviceDeclared=");
        sb.append(this.e);
        sb.append(", granted=");
        return YK1.c(sb, this.f, ")");
    }

    public C2887ai2(boolean z, String str, String str2, Boolean bool, Boolean bool2, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = bool;
        this.e = bool2;
        this.f = z2;
    }
}

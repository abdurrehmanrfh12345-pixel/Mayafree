package defpackage;

/* renamed from: z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8962z0 {
    public static final C8962z0 d = new C8962z0(EnumC2202Ve0.N, "", false);
    public final EnumC2202Ve0 a;
    public final String b;
    public final boolean c;

    public C8962z0(EnumC2202Ve0 enumC2202Ve0, String str, boolean z) {
        this.a = enumC2202Ve0;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8962z0)) {
            return false;
        }
        C8962z0 c8962z0 = (C8962z0) obj;
        return this.a == c8962z0.a && TX2.b(this.b, c8962z0.b) && this.c == c8962z0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessBlockNotice(kind=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", licensedWhenRaised=");
        return YK1.c(sb, this.c, ")");
    }
}

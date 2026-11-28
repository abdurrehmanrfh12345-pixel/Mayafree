package defpackage;

/* renamed from: Wz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2392Wz2 {
    public final long a;
    public final EnumC2288Vz2 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;
    public final boolean i;
    public final long j;

    public C2392Wz2(long j, EnumC2288Vz2 enumC2288Vz2, String str, String str2, String str3, String str4, long j2, long j3, boolean z, long j4) {
        this.a = j;
        this.b = enumC2288Vz2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = j2;
        this.h = j3;
        this.i = z;
        this.j = j4;
    }

    public static C2392Wz2 a(C2392Wz2 c2392Wz2, long j, long j2, int i) {
        return new C2392Wz2((i & 1) != 0 ? c2392Wz2.a : j, c2392Wz2.b, c2392Wz2.c, c2392Wz2.d, c2392Wz2.e, c2392Wz2.f, c2392Wz2.g, c2392Wz2.h, c2392Wz2.i, (i & 512) != 0 ? c2392Wz2.j : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2392Wz2)) {
            return false;
        }
        C2392Wz2 c2392Wz2 = (C2392Wz2) obj;
        return this.a == c2392Wz2.a && this.b == c2392Wz2.b && TX2.b(this.c, c2392Wz2.c) && TX2.b(this.d, c2392Wz2.d) && TX2.b(this.e, c2392Wz2.e) && TX2.b(this.f, c2392Wz2.f) && this.g == c2392Wz2.g && this.h == c2392Wz2.h && this.i == c2392Wz2.i && this.j == c2392Wz2.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + AbstractC2628Zg2.h(YK1.b(this.h, YK1.b(this.g, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, this.c, 31), this.d, 31), this.e, 31), this.f, 31), 31), 31), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Watch(id=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", what=");
        sb.append(this.c);
        sb.append(", needle=");
        sb.append(this.d);
        sb.append(", app=");
        sb.append(this.e);
        sb.append(", say=");
        sb.append(this.f);
        sb.append(", createdAt=");
        sb.append(this.g);
        sb.append(", expiresAt=");
        sb.append(this.h);
        sb.append(", once=");
        sb.append(this.i);
        sb.append(", firedAt=");
        return AbstractC5894mj.h(this.j, ")", sb);
    }
}

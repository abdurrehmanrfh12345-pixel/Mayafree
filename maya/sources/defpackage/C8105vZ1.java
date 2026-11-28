package defpackage;

/* renamed from: vZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8105vZ1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final long h;
    public final int i;

    public C8105vZ1(String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8105vZ1)) {
            return false;
        }
        C8105vZ1 c8105vZ1 = (C8105vZ1) obj;
        return TX2.b(this.a, c8105vZ1.a) && TX2.b(this.b, c8105vZ1.b) && TX2.b(this.c, c8105vZ1.c) && TX2.b(this.d, c8105vZ1.d) && TX2.b(this.e, c8105vZ1.e) && this.f == c8105vZ1.f && this.g == c8105vZ1.g && this.h == c8105vZ1.h && this.i == c8105vZ1.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Site(name=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", status=");
        sb.append(this.d);
        sb.append(", statusReason=");
        sb.append(this.e);
        sb.append(", bytes=");
        sb.append(this.f);
        sb.append(", updatedAtMs=");
        sb.append(this.g);
        sb.append(", dbBytes=");
        sb.append(this.h);
        sb.append(", dbDocs=");
        return AbstractC5894mj.m(sb, this.i, ")");
    }
}

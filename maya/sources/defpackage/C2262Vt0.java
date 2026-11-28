package defpackage;

/* renamed from: Vt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2262Vt0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final long g;
    public final EnumC2470Xt0 h;

    public C2262Vt0(String str, String str2, String str3, String str4, int i, int i2, long j, EnumC2470Xt0 enumC2470Xt0) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = i2;
        this.g = j;
        this.h = enumC2470Xt0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262Vt0)) {
            return false;
        }
        C2262Vt0 c2262Vt0 = (C2262Vt0) obj;
        return TX2.b(this.a, c2262Vt0.a) && TX2.b(this.b, c2262Vt0.b) && TX2.b(this.c, c2262Vt0.c) && TX2.b(this.d, c2262Vt0.d) && this.e == c2262Vt0.e && this.f == c2262Vt0.f && this.g == c2262Vt0.g && this.h == c2262Vt0.h;
    }

    public final int hashCode() {
        return this.h.hashCode() + YK1.b(this.g, IB0.d(this.f, IB0.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), 31);
    }

    public final String toString() {
        return "Pending(requestId=" + this.a + ", prompt=" + this.b + ", aspect=" + this.c + ", sizeLabel=" + this.d + ", width=" + this.e + ", height=" + this.f + ", createdAt=" + this.g + ", state=" + this.h + ")";
    }

    public /* synthetic */ C2262Vt0(String str, String str2, String str3, String str4, int i, int i2, long j) {
        this(str, str2, str3, str4, i, i2, j, EnumC2470Xt0.P);
    }
}

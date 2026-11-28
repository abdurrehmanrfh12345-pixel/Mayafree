package defpackage;

/* renamed from: Ba1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0108Ba1 {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final long f;

    public C0108Ba1(int i, long j, String str, String str2, String str3, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0108Ba1)) {
            return false;
        }
        C0108Ba1 c0108Ba1 = (C0108Ba1) obj;
        return this.a == c0108Ba1.a && TX2.b(this.b, c0108Ba1.b) && TX2.b(this.c, c0108Ba1.c) && this.d == c0108Ba1.d && TX2.b(this.e, c0108Ba1.e) && this.f == c0108Ba1.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31, this.d), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MissionStep(step=");
        sb.append(this.a);
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", args=");
        sb.append(this.c);
        sb.append(", ok=");
        sb.append(this.d);
        sb.append(", result=");
        sb.append(this.e);
        sb.append(", at=");
        return AbstractC5894mj.h(this.f, ")", sb);
    }
}

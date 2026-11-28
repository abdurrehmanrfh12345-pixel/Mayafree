package defpackage;

/* renamed from: Hr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0801Hr2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final long g;

    public C0801Hr2(int i, String str, String str2, String str3, String str4, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = currentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0801Hr2)) {
            return false;
        }
        C0801Hr2 c0801Hr2 = (C0801Hr2) obj;
        return this.a == c0801Hr2.a && TX2.b(this.b, c0801Hr2.b) && TX2.b(this.c, c0801Hr2.c) && TX2.b(this.d, c0801Hr2.d) && TX2.b(this.e, c0801Hr2.e) && this.f == c0801Hr2.f && this.g == c0801Hr2.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateInfo(versionCode=");
        sb.append(this.a);
        sb.append(", versionName=");
        sb.append(this.b);
        sb.append(", releaseNotes=");
        sb.append(this.c);
        sb.append(", apkUrl=");
        sb.append(this.d);
        sb.append(", apkSha256=");
        sb.append(this.e);
        sb.append(", mandatory=");
        sb.append(this.f);
        sb.append(", fetchedAt=");
        return AbstractC5894mj.h(this.g, ")", sb);
    }
}

package defpackage;

/* renamed from: Nj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1392Nj2 {
    public final String a;
    public final float b;
    public final float c;
    public final String d;
    public final boolean e;
    public final String f;

    public /* synthetic */ C1392Nj2(String str, float f, float f2, String str2, String str3, int i) {
        this(str, f, f2, str2, false, (i & 32) != 0 ? null : str3);
    }

    public final String a() {
        return this.f;
    }

    public final float b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1392Nj2)) {
            return false;
        }
        C1392Nj2 c1392Nj2 = (C1392Nj2) obj;
        return TX2.b(this.a, c1392Nj2.a) && Float.compare(this.b, c1392Nj2.b) == 0 && Float.compare(this.c, c1392Nj2.c) == 0 && TX2.b(this.d, c1392Nj2.d) && this.e == c1392Nj2.e && TX2.b(this.f, c1392Nj2.f);
    }

    public final int hashCode() {
        String str = this.a;
        int g = AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.d;
        int h = AbstractC2628Zg2.h((g + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        return h + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "TestLine(who=" + this.a + ", score=" + this.b + ", voicedSec=" + this.c + ", note=" + this.d + ", held=" + this.e + ", models=" + this.f + ")";
    }

    public C1392Nj2(String str, float f, float f2, String str2, boolean z, String str3) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = str2;
        this.e = z;
        this.f = str3;
    }
}

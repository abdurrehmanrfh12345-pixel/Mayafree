package defpackage;

/* renamed from: qK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6794qK {
    public final String a;
    public final String b;
    public final boolean c;

    public C6794qK(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6794qK)) {
            return false;
        }
        C6794qK c6794qK = (C6794qK) obj;
        return TX2.b(this.a, c6794qK.a) && TX2.b(this.b, c6794qK.b) && this.c == c6794qK.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cut(path=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", append=");
        return YK1.c(sb, this.c, ")");
    }
}

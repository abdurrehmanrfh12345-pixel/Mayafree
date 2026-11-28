package defpackage;

/* renamed from: kn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5411kn0 {
    public final String a;
    public final String b;
    public final boolean c;

    public C5411kn0(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5411kn0)) {
            return false;
        }
        C5411kn0 c5411kn0 = (C5411kn0) obj;
        return TX2.b(this.a, c5411kn0.a) && TX2.b(this.b, c5411kn0.b) && this.c == c5411kn0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileWrite(path=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", append=");
        return YK1.c(sb, this.c, ")");
    }
}

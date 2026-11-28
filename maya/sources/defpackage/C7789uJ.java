package defpackage;

/* renamed from: uJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7789uJ {
    public final String a;
    public final String b;
    public final boolean c;

    public C7789uJ(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7789uJ)) {
            return false;
        }
        C7789uJ c7789uJ = (C7789uJ) obj;
        return TX2.b(this.a, c7789uJ.a) && TX2.b(this.b, c7789uJ.b) && this.c == c7789uJ.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finding(code=");
        sb.append(this.a);
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", certain=");
        return YK1.c(sb, this.c, ")");
    }
}

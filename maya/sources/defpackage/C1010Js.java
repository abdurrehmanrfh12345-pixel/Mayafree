package defpackage;

/* renamed from: Js, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1010Js {
    public final String a;
    public final String b;
    public final boolean c;

    public C1010Js(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1010Js)) {
            return false;
        }
        C1010Js c1010Js = (C1010Js) obj;
        return TX2.b(this.a, c1010Js.a) && TX2.b(this.b, c1010Js.b) && this.c == c1010Js.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Saved(url=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", desktop=");
        return YK1.c(sb, this.c, ")");
    }
}

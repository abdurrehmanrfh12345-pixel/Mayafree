package defpackage;

/* renamed from: cl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3400cl2 {
    public final C7494t72 a;
    public final C7494t72 b;
    public final C7494t72 c;
    public final C7494t72 d;

    public C3400cl2(C7494t72 c7494t72, C7494t72 c7494t722, C7494t72 c7494t723, C7494t72 c7494t724) {
        this.a = c7494t72;
        this.b = c7494t722;
        this.c = c7494t723;
        this.d = c7494t724;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3400cl2)) {
            return false;
        }
        C3400cl2 c3400cl2 = (C3400cl2) obj;
        return TX2.b(this.a, c3400cl2.a) && TX2.b(this.b, c3400cl2.b) && TX2.b(this.c, c3400cl2.c) && TX2.b(this.d, c3400cl2.d);
    }

    public final int hashCode() {
        C7494t72 c7494t72 = this.a;
        int hashCode = (c7494t72 != null ? c7494t72.hashCode() : 0) * 31;
        C7494t72 c7494t722 = this.b;
        int hashCode2 = (hashCode + (c7494t722 != null ? c7494t722.hashCode() : 0)) * 31;
        C7494t72 c7494t723 = this.c;
        int hashCode3 = (hashCode2 + (c7494t723 != null ? c7494t723.hashCode() : 0)) * 31;
        C7494t72 c7494t724 = this.d;
        return hashCode3 + (c7494t724 != null ? c7494t724.hashCode() : 0);
    }
}

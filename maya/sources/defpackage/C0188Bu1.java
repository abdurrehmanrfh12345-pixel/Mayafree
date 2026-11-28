package defpackage;

/* renamed from: Bu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0188Bu1 {
    public final boolean a;
    public final String b;
    public final String c;

    public /* synthetic */ C0188Bu1(String str) {
        this(str, null, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0188Bu1)) {
            return false;
        }
        C0188Bu1 c0188Bu1 = (C0188Bu1) obj;
        return this.a == c0188Bu1.a && TX2.b(this.b, c0188Bu1.b) && TX2.b(this.c, c0188Bu1.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Answer(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }

    public C0188Bu1(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }
}

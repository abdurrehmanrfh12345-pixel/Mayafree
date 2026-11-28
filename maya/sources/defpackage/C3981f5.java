package defpackage;

/* renamed from: f5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3981f5 extends AbstractC4232g5 {
    public final String a;
    public final String b;
    public final boolean c;

    public C3981f5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    @Override // defpackage.AbstractC4232g5
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3981f5)) {
            return false;
        }
        C3981f5 c3981f5 = (C3981f5) obj;
        return TX2.b(this.a, c3981f5.a) && TX2.b(this.b, c3981f5.b) && this.c == c3981f5.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Header(title=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", warn=");
        return YK1.c(sb, this.c, ")");
    }
}

package defpackage;

/* renamed from: cc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3363cc1 extends AbstractC3864ec1 {
    public final int a;
    public final String b;
    public final int c;
    public final boolean d;

    public C3363cc1(int i, int i2, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3363cc1)) {
            return false;
        }
        C3363cc1 c3363cc1 = (C3363cc1) obj;
        return this.a == c3363cc1.a && TX2.b(this.b, c3363cc1.b) && this.c == c3363cc1.c && this.d == c3363cc1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + IB0.d(this.c, AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lost(code=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", httpCode=");
        sb.append(this.c);
        sb.append(", wasReady=");
        return YK1.c(sb, this.d, ")");
    }
}

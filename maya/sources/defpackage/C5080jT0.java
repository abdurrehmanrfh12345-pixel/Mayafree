package defpackage;

/* renamed from: jT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5080jT0 {
    public final String a;
    public final int b;
    public final int c;

    public C5080jT0(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5080jT0)) {
            return false;
        }
        C5080jT0 c5080jT0 = (C5080jT0) obj;
        return TX2.b(this.a, c5080jT0.a) && this.b == c5080jT0.b && this.c == c5080jT0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenText(text=");
        sb.append(this.a);
        sb.append(", shown=");
        sb.append(this.b);
        sb.append(", total=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}

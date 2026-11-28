package defpackage;

/* renamed from: Vw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2274Vw0 extends AbstractC2482Xw0 {
    public final String a;
    public final String b;
    public final int c;

    public C2274Vw0(int i, int i2, String str, String str2) {
        str2 = (i2 & 2) != 0 ? "" : str2;
        i = (i2 & 4) != 0 ? 0 : i;
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2274Vw0)) {
            return false;
        }
        C2274Vw0 c2274Vw0 = (C2274Vw0) obj;
        return TX2.b(this.a, c2274Vw0.a) && TX2.b(this.b, c2274Vw0.b) && this.c == c2274Vw0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Denied(code=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", http=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}

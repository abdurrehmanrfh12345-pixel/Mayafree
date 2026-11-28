package defpackage;

/* loaded from: classes.dex */
public final class IW {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public IW(int i, int i2, int i3, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IW)) {
            return false;
        }
        IW iw = (IW) obj;
        return TX2.b(this.a, iw.a) && this.b == iw.b && this.c == iw.c && this.d == iw.d && TX2.b(this.e, iw.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bubble(text=");
        sb.append(this.a);
        sb.append(", left=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", top=");
        sb.append(this.d);
        sb.append(", statusHint=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}

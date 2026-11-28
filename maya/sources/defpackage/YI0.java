package defpackage;

/* loaded from: classes.dex */
public final class YI0 {
    public final String a;
    public final int b;

    public YI0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YI0)) {
            return false;
        }
        YI0 yi0 = (YI0) obj;
        return TX2.b(this.a, yi0.a) && this.b == yi0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LinkCheck(url=");
        sb.append(this.a);
        sb.append(", status=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}

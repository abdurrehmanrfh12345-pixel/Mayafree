package defpackage;

/* renamed from: Sv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1958Sv0 {
    public final C1854Rv0 a;
    public final int b;

    public C1958Sv0(C1854Rv0 c1854Rv0, int i) {
        this.a = c1854Rv0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1958Sv0)) {
            return false;
        }
        C1958Sv0 c1958Sv0 = (C1958Sv0) obj;
        return TX2.b(this.a, c1958Sv0.a) && this.b == c1958Sv0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.a);
        sb.append(", configFlags=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class YL1 {
    public final C3299cM1 a;
    public final PX2 b;

    public YL1(C3299cM1 c3299cM1, PX2 px2) {
        this.a = c3299cM1;
        this.b = px2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YL1)) {
            return false;
        }
        YL1 yl1 = (YL1) obj;
        return TX2.b(this.a, yl1.a) && TX2.b(this.b, yl1.b);
    }

    public final int hashCode() {
        C3299cM1 c3299cM1 = this.a;
        return this.b.hashCode() + ((c3299cM1 == null ? 0 : c3299cM1.hashCode()) * 31);
    }

    public final String toString() {
        return "Result(room=" + this.a + ", outcome=" + this.b + ")";
    }
}

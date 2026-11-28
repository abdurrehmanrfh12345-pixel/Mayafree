package defpackage;

/* loaded from: classes.dex */
public final class EN1 {
    public final float a;
    public final long b;
    public final InterfaceC6113nb0 c;

    public EN1(float f, long j, InterfaceC6113nb0 interfaceC6113nb0) {
        this.a = f;
        this.b = j;
        this.c = interfaceC6113nb0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EN1)) {
            return false;
        }
        EN1 en1 = (EN1) obj;
        return Float.compare(this.a, en1.a) == 0 && C0269Co2.a(this.b, en1.b) && TX2.b(this.c, en1.c);
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.a) * 31;
        int i = C0269Co2.c;
        return this.c.hashCode() + YK1.b(this.b, hashCode, 31);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) C0269Co2.d(this.b)) + ", animationSpec=" + this.c + ')';
    }
}

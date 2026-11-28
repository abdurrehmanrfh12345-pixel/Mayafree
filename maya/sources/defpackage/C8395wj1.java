package defpackage;

/* renamed from: wj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8395wj1 implements InterfaceC8645xj1 {
    public final double a;
    public final long b;

    public C8395wj1(double d, long j) {
        this.a = d;
        this.b = j;
    }

    @Override // defpackage.InterfaceC8645xj1
    public final C1548Ow2 a() {
        return PO2.g(this);
    }

    @Override // defpackage.InterfaceC8645xj1
    public final String b() {
        return PO2.f(this);
    }

    @Override // defpackage.InterfaceC8645xj1
    public final String c() {
        return PO2.e(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8395wj1)) {
            return false;
        }
        C8395wj1 c8395wj1 = (C8395wj1) obj;
        return Double.compare(this.a, c8395wj1.a) == 0 && this.b == c8395wj1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooSlow(rtf=");
        sb.append(this.a);
        sb.append(", restMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}

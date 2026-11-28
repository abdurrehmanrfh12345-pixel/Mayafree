package defpackage;

/* renamed from: Os, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1529Os implements InterfaceC0981Jk2 {
    public final AbstractC4099fY1 a;
    public final float b;

    public C1529Os(AbstractC4099fY1 abstractC4099fY1, float f) {
        this.a = abstractC4099fY1;
        this.b = f;
    }

    @Override // defpackage.InterfaceC0981Jk2
    public final long a() {
        int i = ZK.i;
        return ZK.h;
    }

    @Override // defpackage.InterfaceC0981Jk2
    public final AbstractC1321Ms b() {
        return this.a;
    }

    @Override // defpackage.InterfaceC0981Jk2
    public final float c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1529Os)) {
            return false;
        }
        C1529Os c1529Os = (C1529Os) obj;
        return TX2.b(this.a, c1529Os.a) && Float.compare(this.b, c1529Os.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.a);
        sb.append(", alpha=");
        return AbstractC4244g8.m(sb, this.b, ')');
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class DL1 implements InterfaceC0507Ew0 {
    public final boolean a;
    public final float b;
    public final long c;

    public DL1(float f, long j, boolean z) {
        this.a = z;
        this.b = f;
        this.c = j;
    }

    @Override // defpackage.InterfaceC0507Ew0
    public final InterfaceC8341wW b(C7121rd1 c7121rd1) {
        CW cw = new CW(this, 1);
        return new EW(c7121rd1, this.a, this.b, cw);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DL1)) {
            return false;
        }
        DL1 dl1 = (DL1) obj;
        if (this.a == dl1.a && LZ.a(this.b, dl1.b) && TX2.b(null, null)) {
            return ZK.c(this.c, dl1.c);
        }
        return false;
    }

    public final int hashCode() {
        int g = AbstractC3830eU.g(this.b, Boolean.hashCode(this.a) * 31, 961);
        int i = ZK.i;
        return Long.hashCode(this.c) + g;
    }
}

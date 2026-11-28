package defpackage;

import sun.misc.Unsafe;

/* renamed from: wr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8428wr2 extends AbstractC8928yr2 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8428wr2(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.AbstractC8928yr2
    public final boolean c(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (AbstractC9178zr2.g) {
                    if (AbstractC9178zr2.h(obj, j) == 0) {
                        return false;
                    }
                } else if (AbstractC9178zr2.i(obj, j) == 0) {
                    return false;
                }
                return true;
            default:
                if (AbstractC9178zr2.g) {
                    if (AbstractC9178zr2.h(obj, j) == 0) {
                        return false;
                    }
                } else if (AbstractC9178zr2.i(obj, j) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final byte d(Object obj, long j) {
        switch (this.b) {
            case 0:
                return AbstractC9178zr2.g ? AbstractC9178zr2.h(obj, j) : AbstractC9178zr2.i(obj, j);
            default:
                return AbstractC9178zr2.g ? AbstractC9178zr2.h(obj, j) : AbstractC9178zr2.i(obj, j);
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final double e(Object obj, long j) {
        switch (this.b) {
            case 0:
                return Double.longBitsToDouble(h(obj, j));
            default:
                return Double.longBitsToDouble(h(obj, j));
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final float f(Object obj, long j) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat(g(obj, j));
            default:
                return Float.intBitsToFloat(g(obj, j));
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final void k(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (AbstractC9178zr2.g) {
                    AbstractC9178zr2.o(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    AbstractC9178zr2.p(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (AbstractC9178zr2.g) {
                    AbstractC9178zr2.o(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    AbstractC9178zr2.p(obj, j, z ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final void l(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (AbstractC9178zr2.g) {
                    AbstractC9178zr2.o(obj, j, b);
                    return;
                } else {
                    AbstractC9178zr2.p(obj, j, b);
                    return;
                }
            default:
                if (AbstractC9178zr2.g) {
                    AbstractC9178zr2.o(obj, j, b);
                    return;
                } else {
                    AbstractC9178zr2.p(obj, j, b);
                    return;
                }
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final void m(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                p(obj, j, Double.doubleToLongBits(d));
                return;
            default:
                p(obj, j, Double.doubleToLongBits(d));
                return;
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                o(obj, j, Float.floatToIntBits(f));
                return;
            default:
                o(obj, j, Float.floatToIntBits(f));
                return;
        }
    }

    @Override // defpackage.AbstractC8928yr2
    public final boolean s() {
        switch (this.b) {
            case 0:
                return false;
            default:
                return false;
        }
    }
}

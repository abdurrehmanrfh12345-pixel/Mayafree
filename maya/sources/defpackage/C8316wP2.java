package defpackage;

import sun.misc.Unsafe;

/* renamed from: wP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8316wP2 extends CP2 {
    public C8316wP2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.CP2
    public final double r(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.N).getLong(obj, j));
    }

    @Override // defpackage.CP2
    public final float s(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.N).getInt(obj, j));
    }

    @Override // defpackage.CP2
    public final void t(Object obj, long j, boolean z) {
        if (FP2.g) {
            FP2.b(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            FP2.c(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.CP2
    public final void u(Object obj, long j, byte b) {
        if (FP2.g) {
            FP2.b(obj, j, b);
        } else {
            FP2.c(obj, j, b);
        }
    }

    @Override // defpackage.CP2
    public final void v(Object obj, long j, double d) {
        ((Unsafe) this.N).putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.CP2
    public final void w(Object obj, long j, float f) {
        ((Unsafe) this.N).putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.CP2
    public final boolean x(long j, Object obj) {
        return FP2.g ? FP2.q(j, obj) : FP2.r(j, obj);
    }
}

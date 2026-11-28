package defpackage;

/* renamed from: cR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3320cR2 extends IM2 implements NN2 {
    private static final C3320cR2 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    /* JADX WARN: Type inference failed for: r0v0, types: [cR2, IM2] */
    static {
        ?? im2 = new IM2();
        zzb = im2;
        IM2.h(C3320cR2.class, im2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", C8538xI2.n, "zzf"});
        }
        if (i2 == 3) {
            return new IM2();
        }
        if (i2 == 4) {
            return new C3328cT2(23, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

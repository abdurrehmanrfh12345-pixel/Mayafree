package defpackage;

/* loaded from: classes.dex */
public final class XS2 extends IM2 implements NN2 {
    private static final XS2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        XS2 xs2 = new XS2();
        zzb = xs2;
        IM2.h(XS2.class, xs2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", C8538xI2.A, "zzg"});
        }
        if (i2 == 3) {
            return new XS2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

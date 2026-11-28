package defpackage;

/* loaded from: classes.dex */
public final class LS2 extends IM2 implements NN2 {
    private static final LS2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        LS2 ls2 = new LS2();
        zzb = ls2;
        IM2.h(LS2.class, ls2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new LS2();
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

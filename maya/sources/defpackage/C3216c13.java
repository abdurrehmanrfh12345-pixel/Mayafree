package defpackage;

/* renamed from: c13, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3216c13 extends IM2 implements NN2 {
    private static final C3216c13 zzb;
    private int zzd;
    private C5070jQ2 zzf;
    private JL2 zze = JL2.O;
    private int zzg = 1;
    private float zzh = 0.75f;
    private boolean zzi = true;

    static {
        C3216c13 c3216c13 = new C3216c13();
        zzb = c3216c13;
        IM2.h(C3216c13.class, c3216c13);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C3216c13();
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

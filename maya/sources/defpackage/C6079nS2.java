package defpackage;

/* renamed from: nS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6079nS2 extends IM2 implements NN2 {
    private static final C6079nS2 zzb;
    private int zzd;
    private VM2 zze = C4060fO2.Q;
    private C7328sS2 zzf;
    private C6321oQ2 zzg;

    static {
        C6079nS2 c6079nS2 = new C6079nS2();
        zzb = c6079nS2;
        IM2.h(C6079nS2.class, c6079nS2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", QS2.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C6079nS2();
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

package defpackage;

/* renamed from: uX2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7848uX2 extends IM2 implements NN2 {
    private static final C7848uX2 zzb;
    private int zzd;
    private C4080fT2 zzj;
    private byte zzk = 2;
    private TM2 zze = KM2.Q;
    private RM2 zzf = C7304sM2.Q;
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        C7848uX2 c7848uX2 = new C7848uX2();
        zzb = c7848uX2;
        IM2.h(C7848uX2.class, c7848uX2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new C7848uX2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzk = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}

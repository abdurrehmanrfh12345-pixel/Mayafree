package defpackage;

/* renamed from: dS2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3575dS2 extends IM2 implements NN2 {
    private static final C3575dS2 zzb;
    private int zzd;
    private String zze = "";
    private VM2 zzf = C4060fO2.Q;

    static {
        C3575dS2 c3575dS2 = new C3575dS2();
        zzb = c3575dS2;
        IM2.h(C3575dS2.class, c3575dS2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", o13.class});
        }
        if (i2 == 3) {
            return new C3575dS2();
        }
        if (i2 == 4) {
            return new C3328cT2(22, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

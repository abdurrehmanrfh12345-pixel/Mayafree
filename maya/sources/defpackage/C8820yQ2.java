package defpackage;

/* renamed from: yQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8820yQ2 extends IM2 implements NN2 {
    private static final C8820yQ2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C8820yQ2 c8820yQ2 = new C8820yQ2();
        zzb = c8820yQ2;
        IM2.h(C8820yQ2.class, c8820yQ2);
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
            return new C8820yQ2();
        }
        if (i2 == 4) {
            return new C3328cT2(18, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

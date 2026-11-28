package defpackage;

/* renamed from: oQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6321oQ2 extends IM2 implements NN2 {
    private static final C6321oQ2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C6321oQ2 c6321oQ2 = new C6321oQ2();
        zzb = c6321oQ2;
        IM2.h(C6321oQ2.class, c6321oQ2);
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
            return new C6321oQ2();
        }
        if (i2 == 4) {
            return new C3328cT2(16, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

package defpackage;

/* renamed from: oI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6289oI2 extends IM2 implements NN2 {
    private static final C6289oI2 zzb;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        C6289oI2 c6289oI2 = new C6289oI2();
        zzb = c6289oI2;
        IM2.h(C6289oI2.class, c6289oI2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C8538xI2.B, "zzf"});
        }
        if (i2 == 3) {
            return new C6289oI2();
        }
        if (i2 == 4) {
            return new C3328cT2(3, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

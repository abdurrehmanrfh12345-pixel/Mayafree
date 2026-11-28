package defpackage;

/* renamed from: gI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4287gI2 extends IM2 implements NN2 {
    private static final C4287gI2 zzb;
    private int zzd;
    private C6289oI2 zze;
    private boolean zzf;

    /* JADX WARN: Type inference failed for: r0v0, types: [gI2, IM2] */
    static {
        ?? im2 = new IM2();
        zzb = im2;
        IM2.h(C4287gI2.class, im2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new IM2();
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

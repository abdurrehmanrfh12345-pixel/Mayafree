package defpackage;

/* renamed from: qI2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6789qI2 extends IM2 implements NN2 {
    private static final C6789qI2 zzb;
    private VM2 zzd = C4060fO2.Q;

    static {
        C6789qI2 c6789qI2 = new C6789qI2();
        zzb = c6789qI2;
        IM2.h(C6789qI2.class, c6789qI2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C5789mI2.class});
        }
        if (i2 == 3) {
            return new C6789qI2();
        }
        if (i2 == 4) {
            return new C3328cT2(1, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}

package defpackage;

/* renamed from: mW2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5845mW2 extends IM2 implements NN2 {
    private static final C5845mW2 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        C5845mW2 c5845mW2 = new C5845mW2();
        zzb = c5845mW2;
        IM2.h(C5845mW2.class, c5845mW2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", CZ2.class, J13.class, C3216c13.class});
        }
        if (i2 == 3) {
            return new C5845mW2();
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

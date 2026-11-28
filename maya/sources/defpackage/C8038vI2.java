package defpackage;

/* renamed from: vI2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8038vI2 extends IM2 implements NN2 {
    private static final C8038vI2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        C8038vI2 c8038vI2 = new C8038vI2();
        zzb = c8038vI2;
        IM2.h(C8038vI2.class, c8038vI2);
    }

    public static C7288sI2 p() {
        return (C7288sI2) zzb.d();
    }

    public static /* synthetic */ void q(C8038vI2 c8038vI2, int i) {
        c8038vI2.zzd |= 1;
        c8038vI2.zze = i;
    }

    public static /* synthetic */ void r(C8038vI2 c8038vI2, int i) {
        c8038vI2.zzd |= 2;
        c8038vI2.zzf = i;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C8038vI2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int n() {
        return this.zze;
    }

    public final int o() {
        return this.zzf;
    }
}

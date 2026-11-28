package defpackage;

/* renamed from: e03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3712e03 extends IM2 implements NN2 {
    private static final C3712e03 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private C4080fT2 zzg;
    private byte zzh = 2;

    static {
        C3712e03 c3712e03 = new C3712e03();
        zzb = c3712e03;
        IM2.h(C3712e03.class, c3712e03);
        C4080fT2 o = C4080fT2.o();
        XP2 xp2 = XP2.O;
        if (o == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C3712e03();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}

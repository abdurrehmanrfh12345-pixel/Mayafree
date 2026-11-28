package defpackage;

/* renamed from: nN2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6059nN2 extends IM2 implements NN2 {
    private static final C6059nN2 zzb;
    private int zzd;
    private VM2 zzf;
    private VM2 zzg;
    private VM2 zzh;
    private C4080fT2 zzi;
    private C6059nN2 zzj;
    private m13 zzk;
    private byte zzl = 2;
    private String zze = "";

    static {
        C6059nN2 c6059nN2 = new C6059nN2();
        zzb = c6059nN2;
        IM2.h(C6059nN2.class, c6059nN2);
        C4080fT2 o = C4080fT2.o();
        XP2 xp2 = XP2.O;
        if (o == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    public C6059nN2() {
        C4060fO2 c4060fO2 = C4060fO2.Q;
        this.zzf = c4060fO2;
        this.zzg = c4060fO2;
        this.zzh = c4060fO2;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", C3074bS2.class, "zzh", C3074bS2.class, "zzg", C8090vV2.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C6059nN2();
        }
        if (i2 == 4) {
            return new C3328cT2(12, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}

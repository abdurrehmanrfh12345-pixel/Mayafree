package defpackage;

/* renamed from: oN2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6309oN2 extends IM2 implements NN2 {
    private static final C6309oN2 zzb;
    private VM2 zzd = C4060fO2.Q;

    static {
        C6309oN2 c6309oN2 = new C6309oN2();
        zzb = c6309oN2;
        IM2.h(C6309oN2.class, c6309oN2);
    }

    public static C7804uM2 n() {
        return (C7804uM2) zzb.d();
    }

    public static void o(C6309oN2 c6309oN2, EK2 ek2) {
        VM2 vm2 = c6309oN2.zzd;
        if (!((AbstractC5551lL2) vm2).N) {
            int size = vm2.size();
            c6309oN2.zzd = vm2.b(size == 0 ? 10 : size + size);
        }
        c6309oN2.zzd.add(ek2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", EK2.class});
        }
        if (i2 == 3) {
            return new C6309oN2();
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

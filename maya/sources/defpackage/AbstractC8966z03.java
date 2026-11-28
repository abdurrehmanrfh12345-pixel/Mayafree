package defpackage;

/* renamed from: z03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8966z03 {
    public static C1854Rv0 a;

    public static J72 a(O72 o72, int[] iArr) {
        int i;
        int C = AbstractC8195vw.C(o72.e);
        if (C == 0) {
            int i2 = -1;
            if (iArr.length >= 3 && AbstractC6140ni.B(iArr) == 80) {
                return new J72(2, -1);
            }
            if (iArr.length == 2 && (i = iArr[1]) > 0) {
                i2 = i;
            }
            return new J72(1, i2);
        }
        if (C != 1) {
            throw new RuntimeException();
        }
        int i3 = o72.f;
        if (i3 <= 0 || iArr.length != 3 || iArr[0] != 1 || iArr[1] != i3 || iArr[2] != 80) {
            return null;
        }
        C0021Ae2 c0021Ae2 = YA0.a;
        if (i3 >= 1) {
            return new J72(3, ((i3 - 1) * 160) + 400);
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("frames ", i3).toString());
    }
}

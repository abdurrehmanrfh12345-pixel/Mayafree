package defpackage;

/* loaded from: classes.dex */
public class FP {
    public final AbstractC5047jL a;
    public final AbstractC5047jL b;
    public final AbstractC5047jL c;
    public final float[] d;

    public FP(AbstractC5047jL abstractC5047jL, AbstractC5047jL abstractC5047jL2, AbstractC5047jL abstractC5047jL3, float[] fArr) {
        this.a = abstractC5047jL;
        this.b = abstractC5047jL2;
        this.c = abstractC5047jL3;
        this.d = fArr;
    }

    public long a(long j) {
        float h = ZK.h(j);
        float g = ZK.g(j);
        float e = ZK.e(j);
        float d = ZK.d(j);
        AbstractC5047jL abstractC5047jL = this.b;
        long d2 = abstractC5047jL.d(h, g, e);
        float intBitsToFloat = Float.intBitsToFloat((int) (d2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (d2 & 4294967295L));
        float e2 = abstractC5047jL.e(h, g, e);
        float[] fArr = this.d;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            e2 *= fArr[2];
        }
        float f = intBitsToFloat;
        float f2 = intBitsToFloat2;
        return this.c.f(f, f2, e2, d, this.a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FP(AbstractC5047jL abstractC5047jL, AbstractC5047jL abstractC5047jL2, int i) {
        this(abstractC5047jL2, r4, r5, r8);
        long j = abstractC5047jL.b;
        long j2 = AbstractC4045fL.a;
        AbstractC5047jL a = AbstractC4045fL.a(j, j2) ? AbstractC5717m03.a(abstractC5047jL) : abstractC5047jL;
        AbstractC5047jL a2 = AbstractC4045fL.a(abstractC5047jL2.b, j2) ? AbstractC5717m03.a(abstractC5047jL2) : abstractC5047jL2;
        float[] fArr = null;
        if (i == 3) {
            boolean a3 = AbstractC4045fL.a(abstractC5047jL.b, j2);
            boolean a4 = AbstractC4045fL.a(abstractC5047jL2.b, j2);
            if ((!a3 || !a4) && (a3 || a4)) {
                abstractC5047jL = a3 ? abstractC5047jL : abstractC5047jL2;
                float[] fArr2 = UJ2.e;
                C5519lD2 c5519lD2 = ((C4298gL1) abstractC5047jL).d;
                float[] a5 = a3 ? c5519lD2.a() : fArr2;
                fArr2 = a4 ? c5519lD2.a() : fArr2;
                fArr = new float[]{a5[0] / fArr2[0], a5[1] / fArr2[1], a5[2] / fArr2[2]};
            }
        }
    }
}

package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class EP extends FP {
    public final C4298gL1 e;
    public final C4298gL1 f;
    public final float[] g;

    public EP(C4298gL1 c4298gL1, C4298gL1 c4298gL12, int i) {
        super(c4298gL12, c4298gL1, c4298gL12, null);
        float[] f;
        this.e = c4298gL1;
        this.f = c4298gL12;
        C5519lD2 c5519lD2 = c4298gL12.d;
        C5519lD2 c5519lD22 = c4298gL1.d;
        boolean c = AbstractC5717m03.c(c5519lD22, c5519lD2);
        float[] fArr = c4298gL1.i;
        float[] fArr2 = c4298gL12.j;
        if (c) {
            f = AbstractC5717m03.f(fArr2, fArr);
        } else {
            float[] a = c5519lD22.a();
            C5519lD2 c5519lD23 = c4298gL12.d;
            float[] a2 = c5519lD23.a();
            C5519lD2 c5519lD24 = UJ2.b;
            boolean c2 = AbstractC5717m03.c(c5519lD22, c5519lD24);
            float[] fArr3 = UJ2.e;
            float[] fArr4 = (float[]) C4804iM1.R.O;
            fArr = c2 ? fArr : AbstractC5717m03.f(AbstractC5717m03.b(fArr4, a, Arrays.copyOf(fArr3, 3)), fArr);
            f = AbstractC5717m03.f(AbstractC5717m03.c(c5519lD23, c5519lD24) ? fArr2 : AbstractC5717m03.e(AbstractC5717m03.f(AbstractC5717m03.b(fArr4, a2, Arrays.copyOf(fArr3, 3)), c4298gL12.i)), i == 3 ? AbstractC5717m03.g(new float[]{a[0] / a2[0], a[1] / a2[1], a[2] / a2[2]}, fArr) : fArr);
        }
        this.g = f;
    }

    @Override // defpackage.FP
    public final long a(long j) {
        float h = ZK.h(j);
        float g = ZK.g(j);
        float e = ZK.e(j);
        float d = ZK.d(j);
        C4298gL1 c4298gL1 = this.e;
        float d2 = (float) c4298gL1.p.d(h);
        C3295cL1 c3295cL1 = c4298gL1.p;
        float d3 = (float) c3295cL1.d(g);
        float d4 = (float) c3295cL1.d(e);
        float[] fArr = this.g;
        float f = (fArr[6] * d4) + (fArr[3] * d3) + (fArr[0] * d2);
        float f2 = (fArr[7] * d4) + (fArr[4] * d3) + (fArr[1] * d2);
        float f3 = (fArr[8] * d4) + (fArr[5] * d3) + (fArr[2] * d2);
        C4298gL1 c4298gL12 = this.f;
        float d5 = (float) c4298gL12.m.d(f);
        double d6 = f2;
        C3295cL1 c3295cL12 = c4298gL12.m;
        return AbstractC5216k03.a(d5, (float) c3295cL12.d(d6), (float) c3295cL12.d(f3), d, c4298gL12);
    }
}

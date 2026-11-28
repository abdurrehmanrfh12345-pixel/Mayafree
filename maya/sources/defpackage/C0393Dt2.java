package defpackage;

import java.util.List;

/* renamed from: Dt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0393Dt2 extends AbstractC0081At2 {
    public final String N;
    public final List O;
    public final int P;
    public final AbstractC1321Ms Q;
    public final float R;
    public final AbstractC1321Ms S;
    public final float T;
    public final float U;
    public final int V;
    public final int W;
    public final float X;
    public final float Y;
    public final float Z;
    public final float a0;

    public C0393Dt2(String str, List list, int i, AbstractC1321Ms abstractC1321Ms, float f, AbstractC1321Ms abstractC1321Ms2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.N = str;
        this.O = list;
        this.P = i;
        this.Q = abstractC1321Ms;
        this.R = f;
        this.S = abstractC1321Ms2;
        this.T = f2;
        this.U = f3;
        this.V = i2;
        this.W = i3;
        this.X = f4;
        this.Y = f5;
        this.Z = f6;
        this.a0 = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0393Dt2.class == obj.getClass()) {
            C0393Dt2 c0393Dt2 = (C0393Dt2) obj;
            return TX2.b(this.N, c0393Dt2.N) && TX2.b(this.Q, c0393Dt2.Q) && this.R == c0393Dt2.R && TX2.b(this.S, c0393Dt2.S) && this.T == c0393Dt2.T && this.U == c0393Dt2.U && AbstractC1417Nq.g(this.V, c0393Dt2.V) && AbstractC7583tU.b(this.W, c0393Dt2.W) && this.X == c0393Dt2.X && this.Y == c0393Dt2.Y && this.Z == c0393Dt2.Z && this.a0 == c0393Dt2.a0 && this.P == c0393Dt2.P && TX2.b(this.O, c0393Dt2.O);
        }
        return false;
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.O, this.N.hashCode() * 31, 31);
        AbstractC1321Ms abstractC1321Ms = this.Q;
        int g = AbstractC3830eU.g(this.R, (d + (abstractC1321Ms != null ? abstractC1321Ms.hashCode() : 0)) * 31, 31);
        AbstractC1321Ms abstractC1321Ms2 = this.S;
        return Integer.hashCode(this.P) + AbstractC3830eU.g(this.a0, AbstractC3830eU.g(this.Z, AbstractC3830eU.g(this.Y, AbstractC3830eU.g(this.X, IB0.d(this.W, IB0.d(this.V, AbstractC3830eU.g(this.U, AbstractC3830eU.g(this.T, (g + (abstractC1321Ms2 != null ? abstractC1321Ms2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}

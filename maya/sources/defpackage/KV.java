package defpackage;

/* loaded from: classes.dex */
public final class KV implements F61 {
    public final /* synthetic */ int N;
    public final F61 O;
    public final int P;
    public final int Q;

    public /* synthetic */ KV(F61 f61, int i, int i2, int i3) {
        this.N = i3;
        this.O = f61;
        this.P = i;
        this.Q = i2;
    }

    @Override // defpackage.F61
    public final int X(int i) {
        switch (this.N) {
            case 0:
                return this.O.X(i);
            case 1:
                return this.O.X(i);
            default:
                return this.O.X(i);
        }
    }

    @Override // defpackage.F61
    public final AbstractC8693xv1 b(long j) {
        switch (this.N) {
            case 0:
                int i = this.Q;
                int i2 = this.P;
                F61 f61 = this.O;
                if (i == 1) {
                    return new C7362sb0(i2 == 2 ? f61.d0(JQ.h(j)) : f61.X(JQ.h(j)), JQ.d(j) ? JQ.h(j) : 32767, 0);
                }
                return new C7362sb0(JQ.e(j) ? JQ.i(j) : 32767, i2 == 2 ? f61.e(JQ.i(j)) : f61.i0(JQ.i(j)), 0);
            case 1:
                int i3 = this.Q;
                int i4 = this.P;
                F61 f612 = this.O;
                if (i3 == 1) {
                    return new C7362sb0(i4 == 2 ? f612.d0(JQ.h(j)) : f612.X(JQ.h(j)), JQ.d(j) ? JQ.h(j) : 32767, 1);
                }
                return new C7362sb0(JQ.e(j) ? JQ.i(j) : 32767, i4 == 2 ? f612.e(JQ.i(j)) : f612.i0(JQ.i(j)), 1);
            default:
                int i5 = this.Q;
                int i6 = this.P;
                F61 f613 = this.O;
                if (i5 == 1) {
                    return new C7362sb0(i6 == 2 ? f613.d0(JQ.h(j)) : f613.X(JQ.h(j)), JQ.d(j) ? JQ.h(j) : 32767, 2);
                }
                return new C7362sb0(JQ.e(j) ? JQ.i(j) : 32767, i6 == 2 ? f613.e(JQ.i(j)) : f613.i0(JQ.i(j)), 2);
        }
    }

    @Override // defpackage.F61
    public final int d0(int i) {
        switch (this.N) {
            case 0:
                return this.O.d0(i);
            case 1:
                return this.O.d0(i);
            default:
                return this.O.d0(i);
        }
    }

    @Override // defpackage.F61
    public final int e(int i) {
        switch (this.N) {
            case 0:
                return this.O.e(i);
            case 1:
                return this.O.e(i);
            default:
                return this.O.e(i);
        }
    }

    @Override // defpackage.F61
    public final Object i() {
        switch (this.N) {
            case 0:
                return this.O.i();
            case 1:
                return this.O.i();
            default:
                return this.O.i();
        }
    }

    @Override // defpackage.F61
    public final int i0(int i) {
        switch (this.N) {
            case 0:
                return this.O.i0(i);
            case 1:
                return this.O.i0(i);
            default:
                return this.O.i0(i);
        }
    }
}

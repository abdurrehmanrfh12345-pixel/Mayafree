package defpackage;

/* loaded from: classes2.dex */
public final class H92 implements DY1 {
    public final long N;
    public final long O;

    public H92(long j, long j2) {
        this.N = j;
        this.O = j2;
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC1815Rl1.f(j, "stopTimeout(", " ms) cannot be negative").toString());
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(AbstractC1815Rl1.f(j2, "replayExpiration(", " ms) cannot be negative").toString());
        }
    }

    @Override // defpackage.DY1
    public final InterfaceC1047Kb0 a(C1880Sb2 c1880Sb2) {
        F92 f92 = new F92(this, null);
        int i = AbstractC3613dc0.a;
        return AbstractC7070rQ2.h(new C2398Xb0(new C8261wC(f92, c1880Sb2, F30.N, -2, 1), new AbstractC8122vd2(2, null), 1));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof H92) {
            H92 h92 = (H92) obj;
            if (this.N == h92.N && this.O == h92.O) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.O) + (Long.hashCode(this.N) * 31);
    }

    public final String toString() {
        C5040jJ0 c5040jJ0 = new C5040jJ0(2);
        long j = this.N;
        if (j > 0) {
            c5040jJ0.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.O;
        if (j2 < Long.MAX_VALUE) {
            c5040jJ0.add("replayExpiration=" + j2 + "ms");
        }
        return AT0.j(new StringBuilder("SharingStarted.WhileSubscribed("), SK.R(AbstractC4716i03.e(c5040jJ0), null, null, null, null, 63), ')');
    }
}

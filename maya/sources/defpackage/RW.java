package defpackage;

/* loaded from: classes.dex */
public final class RW implements PW {
    public final float N;
    public final float O;
    public final InterfaceC2198Vd0 P;

    public RW(float f, float f2, InterfaceC2198Vd0 interfaceC2198Vd0) {
        this.N = f;
        this.O = f2;
        this.P = interfaceC2198Vd0;
    }

    @Override // defpackage.PW
    public final float L(long j) {
        if (C7654tl2.a(C7404sl2.b(j), 4294967296L)) {
            return this.P.b(C7404sl2.c(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    @Override // defpackage.PW
    public final float a() {
        return this.N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RW)) {
            return false;
        }
        RW rw = (RW) obj;
        return Float.compare(this.N, rw.N) == 0 && Float.compare(this.O, rw.O) == 0 && TX2.b(this.P, rw.P);
    }

    public final int hashCode() {
        return this.P.hashCode() + AbstractC3830eU.g(this.O, Float.hashCode(this.N) * 31, 31);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.O;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.N + ", fontScale=" + this.O + ", converter=" + this.P + ')';
    }

    @Override // defpackage.PW
    public final long x(float f) {
        return UO2.g(this.P.a(f), 4294967296L);
    }
}

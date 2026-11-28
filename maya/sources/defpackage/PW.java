package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* loaded from: classes.dex */
public interface PW {
    default float B(float f) {
        return a() * f;
    }

    default float B0(float f) {
        return f / a();
    }

    default int J(long j) {
        return Math.round(k0(j));
    }

    default float L(long j) {
        if (!C7654tl2.a(C7404sl2.b(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = AbstractC2302Wd0.a;
        if (n() < 1.03f) {
            return n() * C7404sl2.c(j);
        }
        InterfaceC2198Vd0 a = AbstractC2302Wd0.a(n());
        float c = C7404sl2.c(j);
        return a == null ? n() * c : a.b(c);
    }

    default int T(float f) {
        float B = B(f);
        return Float.isInfinite(B) ? Reader.READ_DONE : Math.round(B);
    }

    float a();

    default long f0(long j) {
        if (j != 9205357640488583168L) {
            return KZ2.a(B(OZ.b(j)), B(OZ.a(j)));
        }
        return 9205357640488583168L;
    }

    default float k0(long j) {
        if (C7654tl2.a(C7404sl2.b(j), 4294967296L)) {
            return B(L(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    float n();

    default long r0(float f) {
        return x(B0(f));
    }

    default long x(float f) {
        float[] fArr = AbstractC2302Wd0.a;
        if (!(n() >= 1.03f)) {
            return UO2.g(f / n(), 4294967296L);
        }
        InterfaceC2198Vd0 a = AbstractC2302Wd0.a(n());
        return UO2.g(a != null ? a.a(f) : f / n(), 4294967296L);
    }

    default long y(long j) {
        if (j != 9205357640488583168L) {
            return AbstractC3042bK2.a(B0(C5716m02.d(j)), B0(C5716m02.b(j)));
        }
        return 9205357640488583168L;
    }

    default float y0(int i) {
        return i / a();
    }
}

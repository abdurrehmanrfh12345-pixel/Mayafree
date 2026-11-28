package defpackage;

import androidx.compose.material3.a;

/* renamed from: Tl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2024Tl2 extends AbstractC0112Bb1 implements OD0 {
    public C7121rd1 a0;
    public boolean b0;
    public boolean c0;
    public C1569Pc d0;
    public C1569Pc e0;
    public float f0;
    public float g0;

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        KX2.d(E0(), null, 0, new C1920Sl2(this, null), 3);
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        float B = k61.B(this.c0 ? AbstractC5126je2.a : ((f61.e(JQ.i(j)) != 0 && f61.d0(JQ.h(j)) != 0) || this.b0) ? a.a : a.b);
        C1569Pc c1569Pc = this.e0;
        int floatValue = (int) (c1569Pc != null ? ((Number) c1569Pc.d()).floatValue() : B);
        if (!(floatValue >= 0 && floatValue >= 0)) {
            DX2.b("width(" + floatValue + ") and height(" + floatValue + ") must be >= 0");
            throw null;
        }
        AbstractC8693xv1 b = f61.b(I03.j(floatValue, floatValue, floatValue, floatValue));
        float B2 = k61.B((a.d - k61.B0(B)) / 2.0f);
        float B3 = k61.B((a.c - a.a) - a.e);
        boolean z = this.c0;
        if (z && this.b0) {
            B2 = B3 - k61.B(AbstractC5126je2.e);
        } else if (z && !this.b0) {
            B2 = k61.B(AbstractC5126je2.e);
        } else if (this.b0) {
            B2 = B3;
        }
        C1569Pc c1569Pc2 = this.e0;
        Float f = c1569Pc2 != null ? (Float) c1569Pc2.e.getValue() : null;
        if (f == null || f.floatValue() != B) {
            KX2.d(E0(), null, 0, new C1712Ql2(this, B, null), 3);
        }
        C1569Pc c1569Pc3 = this.d0;
        Float f2 = c1569Pc3 != null ? (Float) c1569Pc3.e.getValue() : null;
        if (f2 == null || f2.floatValue() != B2) {
            KX2.d(E0(), null, 0, new C1816Rl2(this, B2, null), 3);
        }
        if (Float.isNaN(this.g0) && Float.isNaN(this.f0)) {
            this.g0 = B;
            this.f0 = B2;
        }
        return k61.o(floatValue, floatValue, I30.N, new C5734m5(b, this, B2));
    }
}

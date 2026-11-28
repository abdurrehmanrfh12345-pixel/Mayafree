package defpackage;

import java.util.Map;

/* renamed from: Sh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1901Sh implements K61, InterfaceC5459kz0 {
    public final QD0 N;

    public C1901Sh(QD0 qd0) {
        this.N = qd0;
    }

    @Override // defpackage.PW
    public final float B(float f) {
        return this.N.a() * f;
    }

    @Override // defpackage.PW
    public final float B0(float f) {
        return f / this.N.a();
    }

    @Override // defpackage.K61
    public final J61 D0(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C1797Rh(i, i2, map, interfaceC0543Ff0, this, 0);
        }
        EX2.e("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // defpackage.PW
    public final int J(long j) {
        return this.N.J(j);
    }

    @Override // defpackage.PW
    public final float L(long j) {
        return this.N.L(j);
    }

    @Override // defpackage.PW
    public final int T(float f) {
        return this.N.T(f);
    }

    @Override // defpackage.PW
    public final float a() {
        return this.N.a();
    }

    @Override // defpackage.PW
    public final long f0(long j) {
        return this.N.f0(j);
    }

    @Override // defpackage.InterfaceC5459kz0
    public final HD0 getLayoutDirection() {
        return this.N.Y.f0;
    }

    @Override // defpackage.PW
    public final float k0(long j) {
        return this.N.k0(j);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.N.n();
    }

    @Override // defpackage.K61
    public final J61 o(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return this.N.D0(i, i2, map, interfaceC0543Ff0);
    }

    @Override // defpackage.PW
    public final long r0(float f) {
        return this.N.r0(f);
    }

    @Override // defpackage.InterfaceC5459kz0
    public final boolean u() {
        return false;
    }

    @Override // defpackage.PW
    public final long x(float f) {
        return this.N.x(f);
    }

    @Override // defpackage.PW
    public final long y(long j) {
        return this.N.y(j);
    }

    @Override // defpackage.PW
    public final float y0(int i) {
        return this.N.y0(i);
    }
}

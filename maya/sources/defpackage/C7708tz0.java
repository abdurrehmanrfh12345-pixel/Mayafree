package defpackage;

import java.util.Map;

/* renamed from: tz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7708tz0 implements K61, InterfaceC5459kz0 {
    public final HD0 N;
    public final /* synthetic */ InterfaceC5459kz0 O;

    public C7708tz0(InterfaceC5459kz0 interfaceC5459kz0, HD0 hd0) {
        this.N = hd0;
        this.O = interfaceC5459kz0;
    }

    @Override // defpackage.PW
    public final float B(float f) {
        return this.O.B(f);
    }

    @Override // defpackage.PW
    public final float B0(float f) {
        return this.O.B0(f);
    }

    @Override // defpackage.K61
    public final J61 D0(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C7458sz0(i, i2, map);
        }
        EX2.e("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // defpackage.PW
    public final int J(long j) {
        return this.O.J(j);
    }

    @Override // defpackage.PW
    public final float L(long j) {
        return this.O.L(j);
    }

    @Override // defpackage.PW
    public final int T(float f) {
        return this.O.T(f);
    }

    @Override // defpackage.PW
    public final float a() {
        return this.O.a();
    }

    @Override // defpackage.PW
    public final long f0(long j) {
        return this.O.f0(j);
    }

    @Override // defpackage.InterfaceC5459kz0
    public final HD0 getLayoutDirection() {
        return this.N;
    }

    @Override // defpackage.PW
    public final float k0(long j) {
        return this.O.k0(j);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.O.n();
    }

    @Override // defpackage.PW
    public final long r0(float f) {
        return this.O.r0(f);
    }

    @Override // defpackage.InterfaceC5459kz0
    public final boolean u() {
        return this.O.u();
    }

    @Override // defpackage.PW
    public final long x(float f) {
        return this.O.x(f);
    }

    @Override // defpackage.PW
    public final long y(long j) {
        return this.O.y(j);
    }

    @Override // defpackage.PW
    public final float y0(int i) {
        return this.O.y0(i);
    }
}

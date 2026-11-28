package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: dE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3517dE0 implements InterfaceC1153Lb2, K61 {
    public final /* synthetic */ C4018fE0 N;
    public final /* synthetic */ C5271kE0 O;

    public C3517dE0(C5271kE0 c5271kE0) {
        this.O = c5271kE0;
        this.N = c5271kE0.U;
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
        return this.N.D0(i, i2, map, interfaceC0543Ff0);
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
        return this.N.O;
    }

    @Override // defpackage.InterfaceC1153Lb2
    public final List c0(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        C5271kE0 c5271kE0 = this.O;
        UD0 ud0 = (UD0) c5271kE0.T.get(obj);
        List m = ud0 != null ? ud0.m() : null;
        if (m != null) {
            return m;
        }
        C2199Vd1 c2199Vd1 = c5271kE0.Z;
        int i = c2199Vd1.P;
        int i2 = c5271kE0.R;
        if (i < i2) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.".toString());
        }
        if (i == i2) {
            c2199Vd1.c(obj);
        } else {
            Object[] objArr = c2199Vd1.N;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        c5271kE0.R++;
        HashMap hashMap = c5271kE0.W;
        if (!hashMap.containsKey(obj)) {
            c5271kE0.Y.put(obj, c5271kE0.g(obj, interfaceC0959Jf0));
            UD0 ud02 = c5271kE0.N;
            if (ud02.k0.c == 3) {
                ud02.R(true);
            } else {
                UD0.S(ud02, true, 6);
            }
        }
        UD0 ud03 = (UD0) hashMap.get(obj);
        if (ud03 == null) {
            return H30.N;
        }
        List t0 = ud03.k0.r.t0();
        C1887Sd1 c1887Sd1 = (C1887Sd1) t0;
        int i3 = c1887Sd1.N.P;
        for (int i4 = 0; i4 < i3; i4++) {
            ((C2765aE0) c1887Sd1.get(i4)).u0.b = true;
        }
        return t0;
    }

    @Override // defpackage.PW
    public final long f0(long j) {
        return this.N.f0(j);
    }

    @Override // defpackage.InterfaceC5459kz0
    public final HD0 getLayoutDirection() {
        return this.N.N;
    }

    @Override // defpackage.PW
    public final float k0(long j) {
        return this.N.k0(j);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.N.P;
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
        return this.N.u();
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

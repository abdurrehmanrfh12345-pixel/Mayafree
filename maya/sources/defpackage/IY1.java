package defpackage;

import androidx.compose.material3.internal.a;

/* loaded from: classes.dex */
public final class IY1 {
    public final boolean a;
    public final boolean b;
    public final C6027nF2 c;

    public IY1(boolean z, PW pw, JY1 jy1, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z2) {
        this.a = z;
        this.b = z2;
        if (z && jy1 == JY1.P) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.".toString());
        }
        if (z2 && jy1 == JY1.N) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.".toString());
        }
        this.c = new C6027nF2(jy1, new C6428or1(pw, 23), new C5776mF1(pw, 11), HY1.b, interfaceC0543Ff0);
    }

    public static Object a(IY1 iy1, JY1 jy1, CS cs) {
        Object b = a.b(iy1.c, jy1, ((C2559Yp1) iy1.c.k).h(), cs);
        return b == EnumC7579tT.N ? b : C0589Fq2.a;
    }

    public final Object b(CS cs) {
        if (!(!this.b)) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.".toString());
        }
        Object a = a(this, JY1.N, cs);
        return a == EnumC7579tT.N ? a : C0589Fq2.a;
    }

    public final boolean c() {
        return ((C3419cq1) this.c.g).getValue() != JY1.N;
    }

    public final Object d(CS cs) {
        if (!(!this.a)) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.".toString());
        }
        Object a = a(this, JY1.P, cs);
        return a == EnumC7579tT.N ? a : C0589Fq2.a;
    }
}

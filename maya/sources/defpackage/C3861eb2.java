package defpackage;

import androidx.compose.foundation.text.handwriting.a;

/* renamed from: eb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3861eb2 extends AbstractC9091zW implements OD0, RA1, InterfaceC9116zc0 {
    public InterfaceC0439Ef0 c0;
    public boolean d0;
    public final C0329Dd2 e0;

    public C3861eb2(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.c0 = interfaceC0439Ef0;
        C3611db2 c3611db2 = new C3611db2(this, null);
        HA1 ha1 = AbstractC8372wd2.a;
        C0329Dd2 c0329Dd2 = new C0329Dd2(null, null, null, c3611db2);
        Q0(c0329Dd2);
        this.e0 = c0329Dd2;
    }

    @Override // defpackage.RA1
    public final void K(HA1 ha1, IA1 ia1, long j) {
        this.e0.K(ha1, ia1, j);
    }

    @Override // defpackage.InterfaceC9116zc0
    public final void X(EnumC1778Rc0 enumC1778Rc0) {
        this.d0 = enumC1778Rc0.a();
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        int T = k61.T(a.a);
        int T2 = k61.T(a.b);
        int i = T2 * 2;
        int i2 = T * 2;
        AbstractC8693xv1 b = f61.b(I03.m(j, i, i2));
        int i3 = b.O - i2;
        return k61.o(b.N - i, i3, I30.N, new C0303Cx0(b, T2, T, 3));
    }

    @Override // defpackage.RA1
    public final void m0() {
        this.e0.m0();
    }
}

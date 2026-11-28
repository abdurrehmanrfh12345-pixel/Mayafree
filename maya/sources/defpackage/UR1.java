package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class UR1 extends AbstractC9091zW implements OD0, Z00, InterfaceC7144rj0 {
    public C3824eS1 c0;
    public final InterfaceC0543Ff0 d0 = null;
    public final C2016Tj2 e0;

    public UR1(C9119zd c9119zd, C6655pl2 c6655pl2, InterfaceC0119Bd0 interfaceC0119Bd0, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, List list, InterfaceC0543Ff0 interfaceC0543Ff02, C3824eS1 c3824eS1, InterfaceC4296gL interfaceC4296gL) {
        this.c0 = c3824eS1;
        C2016Tj2 c2016Tj2 = new C2016Tj2(c9119zd, c6655pl2, interfaceC0119Bd0, interfaceC0543Ff0, i, z, i2, i3, list, interfaceC0543Ff02, c3824eS1, interfaceC4296gL, null);
        Q0(c2016Tj2);
        this.e0 = c2016Tj2;
        if (this.c0 == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null".toString());
        }
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.e0.b(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.e0.c(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        this.e0.e(wd0);
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.e0.g(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        return this.e0.h(k61, f61, j);
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.e0.i(interfaceC5459kz0, f61, i);
    }

    @Override // defpackage.InterfaceC7144rj0
    public final void v(AbstractC8883yg1 abstractC8883yg1) {
        C3824eS1 c3824eS1 = this.c0;
        if (c3824eS1 != null) {
            c3824eS1.Q = C7700tx0.z(c3824eS1.Q, abstractC8883yg1, null, 2);
            DS1 ds1 = (DS1) c3824eS1.O;
            ds1.a = false;
            InterfaceC0543Ff0 interfaceC0543Ff0 = ds1.e;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(Long.valueOf(c3824eS1.N));
            }
        }
    }
}

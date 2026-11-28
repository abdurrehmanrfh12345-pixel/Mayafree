package defpackage;

import androidx.compose.ui.focus.b;
import java.util.List;

/* loaded from: classes.dex */
public final class US extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7032rH0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ US(C7032rH0 c7032rH0, int i) {
        super(1);
        this.O = i;
        this.P = c7032rH0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        C0589Fq2 c0589Fq2;
        I62 i62;
        boolean z = false;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        C7032rH0 c7032rH0 = this.P;
        switch (this.O) {
            case 0:
                GD0 gd0 = (GD0) obj;
                C2436Xk2 d = c7032rH0.d();
                if (d != null) {
                    d.c = gd0;
                }
                return c0589Fq22;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                c7032rH0.q.setValue(bool);
                return c0589Fq22;
            case 2:
                List list = (List) obj;
                if (c7032rH0.d() != null) {
                    list.add(c7032rH0.d().a);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                C9119zd c9119zd = (C9119zd) obj;
                C1708Qk2 c1708Qk2 = c7032rH0.e;
                US us = c7032rH0.t;
                if (c1708Qk2 != null) {
                    C0669Gk2 i = c7032rH0.d.i(TK.m(new Object(), new EL(c9119zd, 1)));
                    c1708Qk2.a(null, i);
                    us.l(i);
                    r3 = c0589Fq22;
                }
                if (r3 == null) {
                    String str = c9119zd.N;
                    int length = str.length();
                    us.l(new C0669Gk2(JO2.a(length, length), 4, str));
                }
                return Boolean.TRUE;
            case 4:
                int i2 = ((C2374Wv0) obj).a;
                C5263kC0 c5263kC0 = c7032rH0.r;
                c5263kC0.getClass();
                if (C2374Wv0.a(i2, 7)) {
                    C5513lC0 c5513lC0 = c5263kC0.b;
                    if (c5513lC0 == null) {
                        c5513lC0 = null;
                    }
                    interfaceC0543Ff0 = c5513lC0.a;
                } else if (C2374Wv0.a(i2, 2)) {
                    C5513lC0 c5513lC02 = c5263kC0.b;
                    if (c5513lC02 == null) {
                        c5513lC02 = null;
                    }
                    interfaceC0543Ff0 = c5513lC02.b;
                } else if (C2374Wv0.a(i2, 6)) {
                    C5513lC0 c5513lC03 = c5263kC0.b;
                    if (c5513lC03 == null) {
                        c5513lC03 = null;
                    }
                    interfaceC0543Ff0 = c5513lC03.c;
                } else if (C2374Wv0.a(i2, 5)) {
                    C5513lC0 c5513lC04 = c5263kC0.b;
                    if (c5513lC04 == null) {
                        c5513lC04 = null;
                    }
                    interfaceC0543Ff0 = c5513lC04.d;
                } else if (C2374Wv0.a(i2, 3)) {
                    C5513lC0 c5513lC05 = c5263kC0.b;
                    if (c5513lC05 == null) {
                        c5513lC05 = null;
                    }
                    interfaceC0543Ff0 = c5513lC05.e;
                } else if (C2374Wv0.a(i2, 4)) {
                    C5513lC0 c5513lC06 = c5263kC0.b;
                    if (c5513lC06 == null) {
                        c5513lC06 = null;
                    }
                    interfaceC0543Ff0 = c5513lC06.f;
                } else {
                    if (!(C2374Wv0.a(i2, 1) ? true : C2374Wv0.a(i2, 0))) {
                        throw new IllegalStateException("invalid ImeAction".toString());
                    }
                    interfaceC0543Ff0 = null;
                }
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(c5263kC0);
                    c0589Fq2 = c0589Fq22;
                } else {
                    c0589Fq2 = null;
                }
                if (c0589Fq2 == null) {
                    if (C2374Wv0.a(i2, 6)) {
                        InterfaceC0843Ic0 interfaceC0843Ic0 = c5263kC0.c;
                        ((b) (interfaceC0843Ic0 != null ? interfaceC0843Ic0 : null)).d(1);
                    } else if (C2374Wv0.a(i2, 5)) {
                        InterfaceC0843Ic0 interfaceC0843Ic02 = c5263kC0.c;
                        ((b) (interfaceC0843Ic02 != null ? interfaceC0843Ic02 : null)).d(2);
                    } else if (C2374Wv0.a(i2, 7) && (i62 = c5263kC0.a) != null) {
                        ((BW) i62).a();
                    }
                }
                return c0589Fq22;
            default:
                C0669Gk2 c0669Gk2 = (C0669Gk2) obj;
                String str2 = c0669Gk2.a.N;
                C9119zd c9119zd2 = c7032rH0.j;
                if (!TX2.b(str2, c9119zd2 != null ? c9119zd2.N : null)) {
                    c7032rH0.k.setValue(EnumC2438Xl0.N);
                }
                long j = C4904il2.b;
                c7032rH0.g(j);
                c7032rH0.f(j);
                c7032rH0.s.l(c0669Gk2);
                C5276kF1 c5276kF1 = c7032rH0.b;
                YO yo = c5276kF1.b;
                if (yo != null) {
                    yo.q(c5276kF1, null);
                }
                return c0589Fq22;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public US(C7032rH0 c7032rH0, C6332oT1 c6332oT1) {
        super(1);
        this.O = 3;
        this.P = c7032rH0;
    }
}

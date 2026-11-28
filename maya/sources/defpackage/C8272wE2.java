package defpackage;

import android.view.View;

/* renamed from: wE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8272wE2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ UG1 T;
    public final /* synthetic */ C7025rF1 U;
    public final /* synthetic */ InterfaceC9036zI0 V;
    public final /* synthetic */ C8522xE2 W;
    public final /* synthetic */ View X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8272wE2(UG1 ug1, C7025rF1 c7025rF1, InterfaceC9036zI0 interfaceC9036zI0, C8522xE2 c8522xE2, View view, CS cs) {
        super(2, cs);
        this.T = ug1;
        this.U = c7025rF1;
        this.V = interfaceC9036zI0;
        this.W = c8522xE2;
        this.X = view;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8272wE2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8272wE2 c8272wE2 = new C8272wE2(this.T, this.U, this.V, this.W, this.X, cs);
        c8272wE2.S = obj;
        return c8272wE2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a0  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        F82 f82;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C8522xE2 c8522xE2 = this.W;
        InterfaceC9036zI0 interfaceC9036zI0 = this.V;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            try {
                C2087Ub1 c2087Ub1 = (C2087Ub1) this.T.N;
                if (c2087Ub1 != null) {
                    K92 a = AbstractC9022zE2.a(this.X.getContext().getApplicationContext());
                    c2087Ub1.N.i(((Number) a.getValue()).floatValue());
                    f82 = KX2.d(interfaceC7329sT, null, 0, new C8022vE2(a, c2087Ub1, null), 3);
                } else {
                    f82 = null;
                }
                try {
                    C7025rF1 c7025rF1 = this.U;
                    this.S = f82;
                    this.R = 1;
                    c7025rF1.getClass();
                    Object h = KX2.h(c7025rF1.a, new C6526pF1(c7025rF1, new C6776qF1(c7025rF1, null), AbstractC7542tJ2.f(this.O), null), this);
                    if (h != enumC7579tT) {
                        h = c0589Fq2;
                    }
                    if (h != enumC7579tT) {
                        h = c0589Fq2;
                    }
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC1974Sz0 = f82;
                } catch (Throwable th) {
                    interfaceC1974Sz0 = f82;
                    th = th;
                    if (interfaceC1974Sz0 != null) {
                    }
                    interfaceC9036zI0.f().f(c8522xE2);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                interfaceC1974Sz0 = null;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1974Sz0 = (InterfaceC1974Sz0) this.S;
            try {
                LX2.c(obj);
            } catch (Throwable th3) {
                th = th3;
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
                interfaceC9036zI0.f().f(c8522xE2);
                throw th;
            }
        }
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(null);
        }
        interfaceC9036zI0.f().f(c8522xE2);
        return c0589Fq2;
    }
}

package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Mb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1253Mb implements InterfaceC7329sT {
    public final View N;
    public final C1292Mk2 O;
    public final InterfaceC7329sT P;
    public final AtomicReference Q = new AtomicReference(null);

    public C1253Mb(View view, C1292Mk2 c1292Mk2, InterfaceC7329sT interfaceC7329sT) {
        this.N = view;
        this.O = c1292Mk2;
        this.P = interfaceC7329sT;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(C7282sH0 c7282sH0, CS cs) {
        C1046Kb c1046Kb;
        int i;
        if (cs instanceof C1046Kb) {
            c1046Kb = (C1046Kb) cs;
            int i2 = c1046Kb.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1046Kb.S = i2 - Integer.MIN_VALUE;
                Object obj = c1046Kb.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1046Kb.S;
                if (i != 0) {
                    LX2.c(obj);
                    AtomicReference atomicReference = this.Q;
                    C1 c1 = new C1(6, c7282sH0, this);
                    C1150Lb c1150Lb = new C1150Lb(this, null);
                    c1046Kb.S = 1;
                    if (AbstractC5815mP0.c(new C6336oU1(c1, atomicReference, c1150Lb, null), c1046Kb) == enumC7579tT) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                throw new RuntimeException();
            }
        }
        c1046Kb = new C1046Kb(this, cs);
        Object obj2 = c1046Kb.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1046Kb.S;
        if (i != 0) {
        }
        throw new RuntimeException();
    }

    @Override // defpackage.InterfaceC7329sT
    public final InterfaceC5580lT i() {
        return this.P.i();
    }
}

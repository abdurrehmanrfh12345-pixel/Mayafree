package androidx.compose.material3.internal;

import defpackage.AbstractC5815mP0;
import defpackage.C0589Fq2;
import defpackage.C4999j9;
import defpackage.C5250k9;
import defpackage.C6027nF2;
import defpackage.C6250o9;
import defpackage.CS;
import defpackage.DS;
import defpackage.EnumC2407Xd1;
import defpackage.EnumC7579tT;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0959Jf0;
import defpackage.LX2;

/* loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C5250k9 c5250k9;
        int i;
        if (cs instanceof C5250k9) {
            C5250k9 c5250k92 = (C5250k9) cs;
            int i2 = c5250k92.R;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5250k92.R = i2 - Integer.MIN_VALUE;
                c5250k9 = c5250k92;
                Object obj = c5250k9.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5250k9.R;
                if (i != 0) {
                    LX2.c(obj);
                    C6250o9 c6250o9 = new C6250o9(interfaceC0439Ef0, interfaceC0959Jf0, null);
                    c5250k9.R = 1;
                    if (AbstractC5815mP0.c(c6250o9, c5250k9) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            }
        }
        c5250k9 = new DS(cs);
        Object obj2 = c5250k9.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5250k9.R;
        if (i != 0) {
        }
        return C0589Fq2.a;
    }

    public static final Object b(C6027nF2 c6027nF2, Object obj, float f, CS cs) {
        Object b = c6027nF2.b(obj, EnumC2407Xd1.N, new C4999j9(c6027nF2, f, null), cs);
        return b == EnumC7579tT.N ? b : C0589Fq2.a;
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, C6027nF2 c6027nF2, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return interfaceC0216Cb1.k(new DraggableAnchorsElement(c6027nF2, interfaceC0959Jf0));
    }
}

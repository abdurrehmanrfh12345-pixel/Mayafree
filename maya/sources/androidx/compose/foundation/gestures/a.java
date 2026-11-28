package androidx.compose.foundation.gestures;

import defpackage.C4318gQ1;
import defpackage.C4569hQ1;
import defpackage.C4820iQ1;
import defpackage.C5069jQ1;
import defpackage.C5850mY;
import defpackage.C7121rd1;
import defpackage.C7891ui1;
import defpackage.CS;
import defpackage.DS;
import defpackage.EnumC2135Un1;
import defpackage.EnumC2407Xd1;
import defpackage.EnumC7579tT;
import defpackage.FQ1;
import defpackage.GV;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0959Jf0;
import defpackage.InterfaceC1307Mo1;
import defpackage.InterfaceC4428gs;
import defpackage.InterfaceC8069vQ1;
import defpackage.LX2;
import defpackage.RG1;

/* loaded from: classes.dex */
public abstract class a {
    public static final C4318gQ1 a = new Object();
    public static final C5850mY b = new C5850mY(1);
    public static final C4569hQ1 c = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object, RG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(FQ1 fq1, long j, CS cs) {
        C4820iQ1 c4820iQ1;
        int i;
        RG1 rg1;
        FQ1 fq12;
        if (cs instanceof C4820iQ1) {
            C4820iQ1 c4820iQ12 = (C4820iQ1) cs;
            int i2 = c4820iQ12.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4820iQ12.T = i2 - Integer.MIN_VALUE;
                c4820iQ1 = c4820iQ12;
                Object obj = c4820iQ1.S;
                Object obj2 = EnumC7579tT.N;
                i = c4820iQ1.T;
                if (i != 0) {
                    LX2.c(obj);
                    ?? obj3 = new Object();
                    EnumC2407Xd1 enumC2407Xd1 = EnumC2407Xd1.N;
                    InterfaceC0959Jf0 c5069jQ1 = new C5069jQ1(fq1, j, obj3, null);
                    c4820iQ1.Q = fq1;
                    c4820iQ1.R = obj3;
                    c4820iQ1.T = 1;
                    Object e = fq1.e(enumC2407Xd1, c5069jQ1, c4820iQ1);
                    fq12 = fq1;
                    rg1 = obj3;
                    if (e == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    RG1 rg12 = c4820iQ1.R;
                    FQ1 fq13 = c4820iQ1.Q;
                    LX2.c(obj);
                    rg1 = rg12;
                    fq12 = fq13;
                }
                return new C7891ui1(fq12.g(rg1.N));
            }
        }
        c4820iQ1 = new DS(cs);
        Object obj4 = c4820iQ1.S;
        Object obj22 = EnumC7579tT.N;
        i = c4820iQ1.T;
        if (i != 0) {
        }
        return new C7891ui1(fq12.g(rg1.N));
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC8069vQ1 interfaceC8069vQ1, EnumC2135Un1 enumC2135Un1, InterfaceC1307Mo1 interfaceC1307Mo1, boolean z, boolean z2, GV gv, C7121rd1 c7121rd1, InterfaceC4428gs interfaceC4428gs) {
        return interfaceC0216Cb1.k(new ScrollableElement(interfaceC4428gs, gv, c7121rd1, enumC2135Un1, interfaceC1307Mo1, interfaceC8069vQ1, z, z2));
    }
}

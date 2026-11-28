package defpackage;

import android.content.Context;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;

/* renamed from: me1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5876me1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5876me1(List list, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.T = list;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = context;
        this.Y = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5876me1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        return new C5876me1(this.T, (InterfaceC1367Nd1) this.U, this.V, interfaceC1367Nd1, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List list;
        Object obj2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C2678Zt0 c2678Zt0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Y;
        if (i == 0) {
            LX2.c(obj);
            DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
            String str = (String) this.U.getValue();
            if (str == null || (list = this.T) == null) {
                return c0589Fq2;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                AbstractC2054Tt0 abstractC2054Tt0 = (AbstractC2054Tt0) obj2;
                C1846Rt0 c1846Rt0 = abstractC2054Tt0 instanceof C1846Rt0 ? (C1846Rt0) abstractC2054Tt0 : null;
                if (TX2.b((c1846Rt0 == null || (c2678Zt0 = c1846Rt0.a) == null) ? null : c2678Zt0.b, str)) {
                    break;
                }
            }
            AbstractC2054Tt0 abstractC2054Tt02 = (AbstractC2054Tt0) obj2;
            if (abstractC2054Tt02 != null) {
                this.V.setValue(abstractC2054Tt02);
                OY1.b.i(null);
            } else {
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.W;
                if (!TX2.b((String) interfaceC1367Nd13.getValue(), str)) {
                    interfaceC1367Nd13.setValue(str);
                    LV lv = AbstractC7349sY.b;
                    C5626le1 c5626le1 = new C5626le1(this.X, null);
                    this.R = interfaceC1367Nd12;
                    this.S = 1;
                    obj = KX2.h(lv, c5626le1, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC1367Nd1 = interfaceC1367Nd12;
                }
            }
            return c0589Fq2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC1367Nd1 = this.R;
        LX2.c(obj);
        C2933au0 c2933au0 = (C2933au0) obj;
        if (c2933au0 == null) {
            DateTimeFormatter dateTimeFormatter2 = AbstractC8375we1.a;
            c2933au0 = (C2933au0) interfaceC1367Nd12.getValue();
        }
        DateTimeFormatter dateTimeFormatter3 = AbstractC8375we1.a;
        interfaceC1367Nd1.setValue(c2933au0);
        return c0589Fq2;
    }
}

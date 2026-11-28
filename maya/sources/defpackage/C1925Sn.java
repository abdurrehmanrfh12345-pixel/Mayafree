package defpackage;

import android.content.Context;

/* renamed from: Sn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1925Sn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1925Sn(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1925Sn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1925Sn(cs, this.T, this.U, this.V, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C1821Rn c1821Rn = new C1821Rn(this.S, null);
            this.R = 1;
            obj = KX2.h(lv, c1821Rn, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C7420sp2 c7420sp2 = (C7420sp2) obj;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c7420sp2 == null) {
            return c0589Fq2;
        }
        this.T.setValue(Integer.valueOf(((Number) c7420sp2.N).intValue()));
        this.U.setValue(Integer.valueOf(((Number) c7420sp2.O).intValue()));
        this.V.setValue(Integer.valueOf(((Number) c7420sp2.P).intValue()));
        return c0589Fq2;
    }
}

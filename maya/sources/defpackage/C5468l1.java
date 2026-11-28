package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5468l1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C2663Zp1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5468l1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, Context context) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5468l1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5468l1(cs, this.T, this.U, this.V, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            C3707e c3707e = C3707e.a;
            Context context = this.S;
            if (C3707e.l(context) == EnumC6462p.P && context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new C5211k(null, context, "page"), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        if (((Boolean) obj).booleanValue()) {
            this.U.setValue(new Integer(R.string.a11y_result_fixed));
        }
        interfaceC1367Nd1.setValue(Boolean.FALSE);
        AbstractC4244g8.o(1, this.V);
        return C0589Fq2.a;
    }
}

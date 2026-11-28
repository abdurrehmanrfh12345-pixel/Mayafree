package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: oQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6319oQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ QP0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6319oQ0(QP0 qp0, String str, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = qp0;
        this.U = str;
        this.V = context;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6319oQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6319oQ0(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        String str = this.U;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
        if (i == 0) {
            LX2.c(obj);
            this.R = interfaceC1367Nd12;
            this.S = 1;
            C0868Ii1 c0868Ii1 = QP0.a;
            obj = this.T.i(6, this, str);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((List) obj);
        this.X.setValue(Boolean.FALSE);
        if (((List) interfaceC1367Nd12.getValue()).isEmpty()) {
            this.Y.setValue(AbstractC8320wQ2.h(this.V, R.string.toolsui_market_no_match, str));
        }
        return C0589Fq2.a;
    }
}

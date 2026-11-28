package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Ur1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2151Ur1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3534dI1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2151Ur1(C3534dI1 c3534dI1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = c3534dI1;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2151Ur1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2151Ur1(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String obj2 = AbstractC1564Pa2.s0((String) this.U.getValue()).toString();
            this.R = 1;
            obj = this.S.f(obj2, "pc", 45000L, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC2355Wq1 abstractC2355Wq1 = (AbstractC2355Wq1) obj;
        boolean z = abstractC2355Wq1 instanceof C2043Tq1;
        Context context = this.T;
        if (z) {
            str = AbstractC3830eU.j(((C2043Tq1) abstractC2355Wq1).a, "\n\n", AbstractC8320wQ2.h(context, R.string.toolsui_pcwork_ask_running, new Object[0]));
        } else if (abstractC2355Wq1 instanceof C1939Sq1) {
            str = AbstractC8320wQ2.h(context, R.string.toolsui_pcwork_ask_running, new Object[0]);
        } else if (abstractC2355Wq1 instanceof C1731Qq1) {
            str = ((C1731Qq1) abstractC2355Wq1).a;
        } else if (abstractC2355Wq1 instanceof C1835Rq1) {
            str = ((C1835Rq1) abstractC2355Wq1).a;
        } else if (abstractC2355Wq1 instanceof C2251Vq1) {
            str = ((C2251Vq1) abstractC2355Wq1).a;
        } else {
            if (!(abstractC2355Wq1 instanceof C2147Uq1)) {
                throw new RuntimeException();
            }
            ((C2147Uq1) abstractC2355Wq1).getClass();
            str = "PC ne time pe jawab nahi diya.";
        }
        this.V.setValue(AbstractC1564Pa2.s0(str).toString());
        this.W.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}

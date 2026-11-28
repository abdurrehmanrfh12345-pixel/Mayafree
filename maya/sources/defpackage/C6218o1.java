package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6218o1 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R = 0;
    public InterfaceC1367Nd1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6218o1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(1, cs);
        this.U = context;
        this.S = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new C6218o1(cs, this.S, this.V, this.U).u(C0589Fq2.a);
            default:
                return new C6218o1(cs, this.V, this.U).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Integer num;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.U;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.R) {
            case 0:
                int i = this.T;
                if (i == 0) {
                    LX2.c(obj);
                    if (!((Boolean) this.S.getValue()).booleanValue()) {
                        C3707e c3707e = C3707e.a;
                        C3707e.j(context);
                        return c0589Fq2;
                    }
                    this.T = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C5211k(null, context, "button"), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    interfaceC1367Nd1.setValue(new Integer(R.string.a11y_result_fixed));
                    return c0589Fq2;
                }
                interfaceC1367Nd1.setValue(new Integer(R.string.a11y_result_fix_failed));
                C3707e c3707e2 = C3707e.a;
                C3707e.j(context);
                return c0589Fq2;
            default:
                int i2 = this.T;
                if (i2 == 0) {
                    LX2.c(obj);
                    this.S = interfaceC1367Nd1;
                    this.T = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C4711i(context, null), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1367Nd1 = this.S;
                    LX2.c(obj);
                }
                int ordinal = ((EnumC4460h) obj).ordinal();
                if (ordinal == 0) {
                    num = new Integer(R.string.a11y_root_granted);
                } else if (ordinal == 1) {
                    num = new Integer(R.string.a11y_root_none);
                } else if (ordinal == 2) {
                    num = new Integer(R.string.a11y_root_refused);
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    num = new Integer(R.string.a11y_root_timeout);
                }
                interfaceC1367Nd1.setValue(num);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6218o1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(1, cs);
        this.U = context;
        this.V = interfaceC1367Nd1;
    }
}

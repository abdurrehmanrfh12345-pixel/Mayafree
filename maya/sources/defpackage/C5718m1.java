package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: m1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5718m1 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5718m1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new C5718m1(this.T, this.U, cs, 0).u(C0589Fq2.a);
            default:
                return new C5718m1(this.T, this.U, cs, 1).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        Context context = this.T;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.R) {
            case 0:
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C5712m(context, null), this);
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
                    interfaceC1367Nd1.setValue(new Integer(R.string.a11y_result_turned_off));
                    return c0589Fq2;
                }
                interfaceC1367Nd1.setValue(new Integer(R.string.a11y_result_turn_off_failed));
                C3707e c3707e = C3707e.a;
                C3707e.j(context);
                return c0589Fq2;
            default:
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C5962n(context, null), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    interfaceC1367Nd1.setValue(new Integer(R.string.a11y_result_turned_on));
                    return c0589Fq2;
                }
                C3707e c3707e2 = C3707e.a;
                C3707e.j(context);
                return c0589Fq2;
        }
    }
}

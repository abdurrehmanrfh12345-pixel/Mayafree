package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: fh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4133fh extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ EnumC2163Uu1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ C2663Zp1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4133fh(Context context, String str, EnumC2163Uu1 enumC2163Uu1, Context context2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = str;
        this.U = enumC2163Uu1;
        this.V = context2;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4133fh) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4133fh(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4625he1 c4625he1 = C6444ov1.a;
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.a, new C6194nv1(this.T, this.U, this.S, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        this.W.setValue(Boolean.FALSE);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
        if (booleanValue) {
            C0030Ah c0030Ah = C0030Ah.N;
            C0030Ah.g();
            interfaceC1367Nd1.setValue(null);
            this.Y.i(2);
        } else {
            interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(this.V, R.string.settings_safety_applock_pin_save_failed, new Object[0]));
        }
        return C0589Fq2.a;
    }
}

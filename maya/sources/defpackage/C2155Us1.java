package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaNotificationListener;

/* renamed from: Us1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2155Us1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2155Us1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2155Us1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2155Us1(cs, this.T, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            interfaceC1367Nd1.setValue(Boolean.FALSE);
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            C1310Mp0.r(context);
            this.R = 1;
            if (AbstractC4040fJ2.d(2000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
        if (!C1310Mp0.A(context) || (MayaNotificationListener.Z && MayaNotificationListener.Y != null)) {
            z = false;
        }
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
        return C0589Fq2.a;
    }
}

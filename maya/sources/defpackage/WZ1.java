package defpackage;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes.dex */
public final class WZ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ KZ1 T;
    public final /* synthetic */ C8105vZ1 U;
    public final /* synthetic */ InterfaceC7355sZ1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WZ1(Context context, KZ1 kz1, C8105vZ1 c8105vZ1, C7105rZ1 c7105rZ1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = kz1;
        this.U = c8105vZ1;
        this.V = c7105rZ1;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WZ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WZ1(this.S, this.T, this.U, (C7105rZ1) this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC7355sZ1 interfaceC7355sZ1 = this.V;
        if (i == 0) {
            LX2.c(obj);
            String str = this.U.a;
            C7105rZ1 c7105rZ1 = (C7105rZ1) interfaceC7355sZ1;
            String str2 = c7105rZ1.a;
            String str3 = c7105rZ1.c;
            this.R = 1;
            obj = AbstractC5466l02.j(this.S, this.T, str, str2, str3, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        InterfaceC7355sZ1 interfaceC7355sZ12 = (InterfaceC7355sZ1) obj;
        C9169zp1 c9169zp1 = AbstractC5466l02.a;
        this.W.setValue(Boolean.FALSE);
        if (interfaceC7355sZ12 instanceof C7105rZ1) {
            C7105rZ1 c7105rZ12 = (C7105rZ1) interfaceC7355sZ1;
            C7105rZ1 c7105rZ13 = (C7105rZ1) interfaceC7355sZ12;
            this.X.setValue(new C7105rZ1(c7105rZ12.a, c7105rZ13.c, SK.d0(c7105rZ13.b, c7105rZ12.b)));
        } else {
            boolean z = interfaceC7355sZ12 instanceof C6356oZ1;
            Context context = this.S;
            if (z) {
                Toast.makeText(context, ((C6356oZ1) interfaceC7355sZ12).a, 0).show();
            } else if (interfaceC7355sZ12 instanceof C6856qZ1) {
                Toast.makeText(context, ((C6856qZ1) interfaceC7355sZ12).a, 0).show();
            }
        }
        return C0589Fq2.a;
    }
}

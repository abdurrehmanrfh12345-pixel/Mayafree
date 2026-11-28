package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: fE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4019fE1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4019fE1(C4971j2 c4971j2, String str, String str2, Context context, C8584xU0 c8584xU0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = c4971j2;
        this.T = str;
        this.U = str2;
        this.V = context;
        this.W = c8584xU0;
        this.X = interfaceC1367Nd1;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
        this.a0 = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4019fE1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        return new C4019fE1(this.S, this.T, this.U, this.V, (C8584xU0) this.W, this.X, interfaceC1367Nd1, this.Z, this.a0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object n;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C3841eW2 c3841eW2 = C4971j2.f;
            n = this.S.n(this.T, this.U, null, this);
            if (n == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            n = ((SK1) obj).N;
        }
        Boolean bool = Boolean.FALSE;
        this.X.setValue(bool);
        boolean z2 = !(n instanceof RK1);
        Context context = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        if (z2) {
            interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_pc_linked, new Object[0]));
            this.W.a();
        } else {
            Throwable a = SK1.a(n);
            ZI0 zi0 = a instanceof ZI0 ? (ZI0) a : null;
            int i2 = zi0 != null ? zi0.N : 0;
            interfaceC1367Nd1.setValue(i2 != 0 ? IB0.b(i2) : AbstractC8320wQ2.h(context, R.string.toolsui_pc_couldnt_link_qr, new Object[0]));
            if (i2 != 13 && i2 != 12 && i2 != 11 && i2 != 10) {
                z = false;
            }
            Boolean valueOf = Boolean.valueOf(z);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.Z;
            interfaceC1367Nd12.setValue(valueOf);
            if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                this.a0.setValue(bool);
            }
        }
        return C0589Fq2.a;
    }
}

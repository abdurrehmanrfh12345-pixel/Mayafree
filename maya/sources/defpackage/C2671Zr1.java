package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Zr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2671Zr1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC7329sT c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2671Zr1(C4971j2 c4971j2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd19, CS cs) {
        super(2, cs);
        this.S = c4971j2;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.Z = interfaceC1367Nd16;
        this.a0 = interfaceC1367Nd17;
        this.b0 = interfaceC1367Nd18;
        this.c0 = interfaceC7329sT;
        this.d0 = interfaceC1367Nd19;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2671Zr1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2671Zr1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object r;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
        C4971j2 c4971j2 = this.S;
        if (i == 0) {
            LX2.c(obj);
            String obj2 = AbstractC1564Pa2.s0((String) this.U.getValue()).toString();
            String str = (String) interfaceC1367Nd12.getValue();
            String str2 = (String) interfaceC1367Nd1.getValue();
            this.R = 1;
            r = c4971j2.r(obj2, str, str2, this);
            if (r == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            r = ((SK1) obj).N;
        }
        AbstractC2819aR2.d(this.X, false);
        boolean z = !(r instanceof RK1);
        Context context = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.b0;
        if (z) {
            this.Y.setValue(Boolean.FALSE);
            interfaceC1367Nd12.setValue("");
            interfaceC1367Nd1.setValue("");
            this.Z.setValue("");
            this.a0.setValue(Boolean.valueOf(c4971j2.i()));
            interfaceC1367Nd13.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_pc_pw_changed_in, new Object[0]));
            AbstractC2819aR2.n(this.c0, c4971j2, this.d0);
        } else {
            interfaceC1367Nd13.setValue(AbstractC2819aR2.p(r, AbstractC8320wQ2.h(context, R.string.toolsui_pc_code_failed, new Object[0])));
        }
        return C0589Fq2.a;
    }
}

package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: as1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2926as1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C4971j2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC7329sT a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2926as1(boolean z, C4971j2 c4971j2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = c4971j2;
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
        this.a0 = interfaceC7329sT;
        this.b0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2926as1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2926as1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object k;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C4971j2 c4971j2 = this.T;
        if (i == 0) {
            LX2.c(obj);
            boolean z = this.S;
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            if (z) {
                String obj2 = AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString();
                String str = (String) interfaceC1367Nd1.getValue();
                this.R = 1;
                C3841eW2 c3841eW2 = C4971j2.f;
                k = c4971j2.p(obj2, str, null, this);
                if (k == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                String obj3 = AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString();
                String str2 = (String) interfaceC1367Nd1.getValue();
                this.R = 2;
                k = c4971j2.k(obj3, str2, this);
                if (k == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            k = ((SK1) obj).N;
        }
        AbstractC2819aR2.d(this.X, false);
        boolean z2 = !(k instanceof RK1);
        Context context = this.U;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.Z;
        if (z2) {
            this.Y.setValue(Boolean.valueOf(c4971j2.i()));
            interfaceC1367Nd13.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_pc_linked_done, new Object[0]));
            AbstractC2819aR2.n(this.a0, c4971j2, this.b0);
        } else {
            interfaceC1367Nd13.setValue(AbstractC2819aR2.p(k, AbstractC8320wQ2.h(context, R.string.toolsui_pc_couldnt_link, new Object[0])));
        }
        return C0589Fq2.a;
    }
}

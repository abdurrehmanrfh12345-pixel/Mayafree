package defpackage;

import android.content.Context;

/* renamed from: kh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5386kh extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ C2663Zp1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5386kh(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = interfaceC1367Nd1;
        this.R = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                Boolean bool = Boolean.TRUE;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                interfaceC1367Nd1.setValue(bool);
                C0767Hj0.w(this.P, true, new C5135jh(0, interfaceC1367Nd1, this.R), 2);
                return C0589Fq2.a;
            default:
                Boolean bool2 = Boolean.TRUE;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                interfaceC1367Nd12.setValue(bool2);
                C0767Hj0.w(this.P, true, new C5135jh(1, interfaceC1367Nd12, this.R), 2);
                return C0589Fq2.a;
        }
    }
}

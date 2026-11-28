package defpackage;

import android.content.Context;

/* renamed from: bX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3093bX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ C6719q10 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ InterfaceC1367Nd1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3093bX1(IW1 iw1, C6719q10 c6719q10, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = c6719q10;
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
        this.a0 = interfaceC1367Nd16;
        this.b0 = interfaceC1367Nd17;
        this.c0 = interfaceC1367Nd18;
        this.d0 = interfaceC1367Nd19;
        this.e0 = interfaceC1367Nd110;
        this.f0 = interfaceC1367Nd111;
        this.g0 = interfaceC1367Nd112;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3093bX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3093bX1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = AbstractC7070rQ2.i(this.S.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        V41 v41 = (V41) obj;
        this.V.setValue(v41.I);
        this.W.setValue(v41.n);
        this.X.setValue(v41.b0);
        this.Y.setValue(Boolean.valueOf(v41.k));
        this.Z.setValue(Boolean.valueOf(v41.v));
        C6719q10 c6719q10 = this.T;
        this.a0.setValue(Boolean.valueOf(c6719q10.a()));
        this.b0.setValue(c6719q10.d());
        C0398Dv c0398Dv = C0398Dv.a;
        Context context = this.U;
        this.c0.setValue(Boolean.valueOf(C0398Dv.h(context)));
        this.d0.setValue(Boolean.valueOf(C0398Dv.f(context)));
        try {
            z = context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
        } catch (Exception unused) {
        }
        this.e0.setValue(Boolean.valueOf(z));
        PG1 pg1 = PG1.a;
        this.f0.setValue(Boolean.valueOf(PG1.c(context)));
        this.g0.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}

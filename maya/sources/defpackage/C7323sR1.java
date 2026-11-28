package defpackage;

import android.content.Context;

/* renamed from: sR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7323sR1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7323sR1(IW1 iw1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.Z = interfaceC1367Nd16;
        this.a0 = interfaceC1367Nd17;
        this.b0 = interfaceC1367Nd18;
        this.c0 = interfaceC1367Nd19;
        this.d0 = interfaceC1367Nd110;
        this.e0 = interfaceC1367Nd111;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7323sR1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7323sR1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cb  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C8317wQ c8317wQ;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C7817uQ c7817uQ = null;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = AbstractC7070rQ2.i(this.S.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                c8317wQ = (C8317wQ) obj;
                if (c8317wQ != null && !c8317wQ.b) {
                    c7817uQ = c8317wQ.a;
                }
                this.c0.setValue(Boolean.valueOf(c7817uQ == null));
                this.d0.setValue(Boolean.valueOf(c8317wQ == null && c8317wQ.b));
                this.e0.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        V41 v41 = (V41) obj;
        KY2.c(this.U, v41.o);
        this.V.setValue(Boolean.valueOf(TX2.b(v41.j, "female")));
        IW1.g.getClass();
        long j = v41.r;
        this.W.setValue(Boolean.valueOf((v41.q || v41.p > 0) && j > 0));
        KY2.b(this.X, v41.u);
        this.Y.setValue(Boolean.valueOf(j > 0));
        this.Z.setValue(Boolean.valueOf(v41.s));
        this.a0.setValue(Integer.valueOf(v41.t));
        C2566Yr0 c2566Yr0 = C4536hI0.w;
        Context context = this.T;
        this.b0.setValue(Boolean.valueOf(c2566Yr0.r(context).s()));
        LV lv = AbstractC7349sY.b;
        C7073rR1 c7073rR1 = new C7073rR1(context, null);
        this.R = 2;
        obj = KX2.h(lv, c7073rR1, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        c8317wQ = (C8317wQ) obj;
        if (c8317wQ != null) {
            c7817uQ = c8317wQ.a;
        }
        this.c0.setValue(Boolean.valueOf(c7817uQ == null));
        this.d0.setValue(Boolean.valueOf(c8317wQ == null && c8317wQ.b));
        this.e0.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}

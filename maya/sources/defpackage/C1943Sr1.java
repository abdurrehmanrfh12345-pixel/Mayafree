package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Sr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1943Sr1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3534dI1 S;
    public final /* synthetic */ C4971j2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1943Sr1(C3534dI1 c3534dI1, C4971j2 c4971j2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, CS cs) {
        super(2, cs);
        this.S = c3534dI1;
        this.T = c4971j2;
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC7329sT;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
        this.Z = interfaceC1367Nd14;
        this.a0 = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
        this.c0 = interfaceC1367Nd17;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C1943Sr1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1943Sr1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (((Boolean) this.V.getValue()).booleanValue()) {
                AbstractC2819aR2.n(this.W, this.T, this.X);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        do {
            this.Y.setValue(Boolean.valueOf(this.S.B instanceof C0918Iv));
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.Z;
            AbstractC4100fY2 abstractC4100fY2 = this.S.B;
            C1126Kv c1126Kv = abstractC4100fY2 instanceof C1126Kv ? (C1126Kv) abstractC4100fY2 : null;
            interfaceC1367Nd1.setValue(Boolean.valueOf(c1126Kv != null && c1126Kv.f));
            this.a0.setValue(Boolean.valueOf(!(this.S.B instanceof C0918Iv) && this.S.p()));
            this.b0.setValue(Boolean.valueOf(this.S.S));
            boolean i2 = this.T.i();
            if (i2 != ((Boolean) this.V.getValue()).booleanValue()) {
                this.V.setValue(Boolean.valueOf(i2));
                if (i2) {
                    this.c0.setValue(AbstractC8320wQ2.h(this.U, R.string.toolsui_pc_linked_done, new Object[0]));
                    AbstractC2819aR2.n(this.W, this.T, this.X);
                } else if (this.T.d) {
                    this.c0.setValue(AbstractC8320wQ2.h(this.U, R.string.toolsui_pc_pw_changed_signin, new Object[0]));
                    this.T.d = false;
                }
            }
            this.R = 1;
        } while (AbstractC4040fJ2.d(1000L, this) != enumC7579tT);
        return enumC7579tT;
    }
}

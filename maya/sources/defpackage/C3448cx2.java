package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: cx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3448cx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C6986r52 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3448cx2(C6675pq2 c6675pq2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, CS cs) {
        super(2, cs);
        this.S = c6675pq2;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = c6986r52;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
        this.a0 = interfaceC1367Nd16;
        this.b0 = interfaceC1367Nd17;
        this.c0 = interfaceC1367Nd18;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3448cx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3448cx2(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C3198bx2 c3198bx2 = new C3198bx2(this.T, null);
            this.R = 1;
            obj = KX2.h(lv, c3198bx2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        Object obj2 = ((SK1) obj).N;
        boolean z = obj2 instanceof RK1;
        this.U.setValue(Boolean.valueOf(TX2.b(z ? null : obj2, Boolean.FALSE)));
        if (z) {
            this.V.setValue(this.S.a(new Object[0], R.string.settings_voice_guardian_load_failed));
        }
        this.W.setValue(Boolean.TRUE);
        AS2.f(this.X, this.Y, this.Z, this.a0, this.b0, this.c0);
        return C0589Fq2.a;
    }
}

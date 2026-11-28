package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: an, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2904an extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C2663Zp1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2904an(C6675pq2 c6675pq2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.S = c6675pq2;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = c2663Zp1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2904an) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2904an(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C2649Zm c2649Zm = new C2649Zm(this.T, this.U, this.V, this.W, this.X, null);
            this.R = 1;
            obj = KX2.h(lv, c2649Zm, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C8829yT c8829yT = (C8829yT) obj;
        this.Y.setValue(Boolean.FALSE);
        String str = c8829yT.g;
        if (str == null) {
            str = this.S.a(new Object[]{String.valueOf(c8829yT.a), String.valueOf(c8829yT.b), String.valueOf(c8829yT.c), String.valueOf(c8829yT.d), String.valueOf(c8829yT.e)}, R.string.settings_voice_awareness_replay_result);
        }
        this.Z.setValue(str);
        return C0589Fq2.a;
    }
}

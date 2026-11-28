package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Ww2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2380Ww2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ C1727Qp1 T;
    public final /* synthetic */ C6675pq2 U;
    public final /* synthetic */ C6986r52 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ C6986r52 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2380Ww2(C6453ox2 c6453ox2, C1727Qp1 c1727Qp1, C6675pq2 c6675pq2, C6986r52 c6986r52, Context context, C6986r52 c6986r522, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = c6453ox2;
        this.T = c1727Qp1;
        this.U = c6675pq2;
        this.V = c6986r52;
        this.W = context;
        this.X = c6986r522;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
        this.a0 = interfaceC1367Nd13;
        this.b0 = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2380Ww2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2380Ww2((C6453ox2) this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C2276Vw2 c2276Vw2 = new C2276Vw2(this.T, this.W, this.V, this.X, this.Y, this.Z, null);
            this.R = 1;
            obj = KX2.h(lv, c2276Vw2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC7648tk0 abstractC7648tk0 = (AbstractC7648tk0) obj;
        if (abstractC7648tk0 instanceof C7398sk0) {
            C1727Qp1 c1727Qp1 = this.T;
            C6986r52 c6986r52 = this.V;
            C6675pq2 c6675pq2 = this.U;
            if (c1727Qp1 != null) {
                a = c6675pq2.a(new Object[]{String.valueOf(c6986r52.size()), ((C7398sk0) abstractC7648tk0).a}, R.string.settings_voice_enroll_added);
            } else {
                C7398sk0 c7398sk0 = (C7398sk0) abstractC7648tk0;
                a = c6675pq2.a(new Object[]{c7398sk0.a, AS2.h(c6675pq2, c7398sk0.b), String.valueOf(c6986r52.size())}, R.string.settings_voice_enroll_saved);
            }
            this.S.l(a);
        } else if (abstractC7648tk0 instanceof C7148rk0) {
            this.a0.setValue(Boolean.FALSE);
            this.b0.setValue(String.valueOf(((C7148rk0) abstractC7648tk0).a));
        }
        return C0589Fq2.a;
    }
}

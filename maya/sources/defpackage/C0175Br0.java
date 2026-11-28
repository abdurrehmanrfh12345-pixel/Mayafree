package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Br0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0175Br0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ C5654ll1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0175Br0(C6675pq2 c6675pq2, C5654ll1 c5654ll1, boolean z, C8758yB0 c8758yB0, Context context, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.S = c6675pq2;
        this.T = c5654ll1;
        this.U = z;
        this.V = c8758yB0;
        this.W = context;
        this.X = str;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
        this.a0 = interfaceC1367Nd13;
        this.b0 = interfaceC1367Nd14;
        this.c0 = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0175Br0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.a0;
        return new C0175Br0(this.S, this.T, this.U, (C8758yB0) this.V, this.W, this.X, this.Y, this.Z, interfaceC1367Nd1, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C0071Ar0 c0071Ar0 = new C0071Ar0(null, this.W, this.X);
            this.R = 1;
            obj = KX2.h(lv, c0071Ar0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        C6675pq2 c6675pq2 = this.S;
        this.Y.setValue(booleanValue ? new C1727Qp1(Boolean.TRUE, c6675pq2.a(new Object[]{this.T.a.b}, R.string.settings_voice_hunter_removed)) : new C1727Qp1(Boolean.FALSE, c6675pq2.a(new Object[0], R.string.settings_voice_hunter_remove_failed)));
        Boolean bool = Boolean.FALSE;
        this.Z.setValue(bool);
        this.a0.setValue(null);
        this.b0.setValue(bool);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.c0;
        interfaceC1367Nd1.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd1) + 1));
        if (this.U) {
            this.V.a();
        }
        return C0589Fq2.a;
    }
}

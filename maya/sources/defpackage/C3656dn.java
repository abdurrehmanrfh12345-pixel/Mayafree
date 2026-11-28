package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: dn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3656dn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C6675pq2 T;
    public final /* synthetic */ C2663Zp1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3656dn(Context context, C6675pq2 c6675pq2, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c6675pq2;
        this.U = c2663Zp1;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3656dn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3656dn(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C3405cn c3405cn = new C3405cn(context, null);
            this.R = 1;
            obj = KX2.h(lv, c3405cn, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C5417ko2 c5417ko2 = (C5417ko2) obj;
        this.U.i(C4526hF2.U.z(context).i().size());
        String str = c5417ko2.c;
        if (str == null) {
            str = this.T.a(new Object[]{String.valueOf(c5417ko2.b)}, R.string.settings_voice_awareness_exported);
        }
        this.V.setValue(str);
        return C0589Fq2.a;
    }
}

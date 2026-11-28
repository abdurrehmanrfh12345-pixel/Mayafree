package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class HT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HT0(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        HT0 ht0 = new HT0(this.T, cs);
        ht0.S = obj;
        return ht0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            if (AbstractC2396Xa2.p((CharSequence) MayaForegroundService.F6.N.getValue())) {
                Context context = this.T;
                this.R = 1;
                Object h = KX2.h(AbstractC7349sY.b, new YV0(context, null), this);
                if (h != enumC7579tT) {
                    h = c0589Fq2;
                }
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return c0589Fq2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        return c0589Fq2;
    }
}

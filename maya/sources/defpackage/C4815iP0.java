package defpackage;

import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: iP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4815iP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MainActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4815iP0(MainActivity mainActivity, CS cs) {
        super(2, cs);
        this.S = mainActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4815iP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4815iP0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MainActivity mainActivity = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C4564hP0 c4564hP0 = new C4564hP0(mainActivity, null);
            this.R = 1;
            obj = KX2.h(lv, c4564hP0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC5759mB0 abstractC5759mB0 = (AbstractC5759mB0) obj;
        boolean z = abstractC5759mB0 instanceof C5259kB0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            C5744m71 c5744m71 = C2586Yw0.a;
            if (C2586Yw0.a() ? false : !IW1.g.d(mainActivity.getApplicationContext()).t()) {
                C3160bo0.u(mainActivity);
                return c0589Fq2;
            }
            C3160bo0.E(mainActivity, new Intent(mainActivity, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.USER_START").putExtra("com.getmaya.android.extra.IN_APP", true));
            return c0589Fq2;
        }
        AS as = AbstractC2102Uf0.a;
        AbstractC2102Uf0.b(mainActivity.getApplicationContext(), "KEYGATE start turned away from=mic reason=" + ((C5259kB0) abstractC5759mB0).a.N + " lease=not-asked");
        AbstractC3759eC0.a("mic");
        return c0589Fq2;
    }
}

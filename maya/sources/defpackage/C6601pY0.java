package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: pY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6601pY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C5312kO1 T;
    public final /* synthetic */ C5343kW0 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6601pY0(MayaForegroundService mayaForegroundService, long j, C5312kO1 c5312kO1, C5343kW0 c5343kW0, Context context, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = j;
        this.T = c5312kO1;
        this.U = c5343kW0;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6601pY0 c6601pY0 = (C6601pY0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6601pY0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6601pY0(this.R, this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        long currentTimeMillis = System.currentTimeMillis();
        C9061zO1 N = MayaForegroundService.N(this.R);
        C5343kW0 c5343kW0 = this.U;
        C5312kO1 c5312kO1 = this.T;
        C8811yO1 h = N.h(this.S, new C2609Zc(c5343kW0, currentTimeMillis, c5312kO1, 3));
        if (c5312kO1.a == 2) {
            C8811yO1 c8811yO1 = c5343kW0.a;
            if (c8811yO1.b == EnumC8561xO1.P) {
                if (h == null) {
                    h = c8811yO1;
                }
                String str = c5312kO1.d;
                if (str == null) {
                    str = "";
                }
                boolean p = AbstractC2396Xa2.p(str);
                Context context = this.V;
                if (p) {
                    str = AbstractC8320wQ2.h(context, R.string.system_task_failed_unknown, new Object[0]);
                }
                String h2 = AbstractC8320wQ2.h(context, R.string.system_task_failed_text, AbstractC8292wJ2.f(h), str);
                AbstractC8292wJ2.e(context, h.a, AbstractC8320wQ2.h(context, R.string.system_task_failed_title, new Object[0]), h2, false);
            }
        }
        return C0589Fq2.a;
    }
}

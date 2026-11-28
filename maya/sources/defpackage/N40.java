package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.time.LocalDate;

/* loaded from: classes.dex */
public final class N40 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ EnumC2668Zq2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N40(Context context, EnumC2668Zq2 enumC2668Zq2, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = enumC2668Zq2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((N40) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        N40 n40 = new N40(this.S, this.T, cs);
        n40.R = obj;
        return n40;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        EnumC2668Zq2 enumC2668Zq2 = this.T;
        try {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("maya_guardian_enrol_notice", 0);
            long epochDay = LocalDate.now().toEpochDay();
            long j = sharedPreferences.getLong("posted_day", -1L);
            if (enumC2668Zq2.b() && j != epochDay) {
                C1779Rc1.h(context);
                sharedPreferences.edit().putLong("posted_day", epochDay).apply();
                z = true;
            }
            rk1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? Boolean.FALSE : rk1;
    }
}

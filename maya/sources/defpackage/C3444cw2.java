package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;

/* renamed from: cw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3444cw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3444cw2(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3444cw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3444cw2 c3444cw2 = new C3444cw2(this.S, cs);
        c3444cw2.R = obj;
        return c3444cw2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        Object rk13;
        LX2.c(obj);
        Context applicationContext = this.S.getApplicationContext();
        try {
            C2172Uw2 c2172Uw2 = C2172Uw2.a;
            C2172Uw2.y(applicationContext);
        } catch (Throwable unused) {
        }
        if (RQ2.b(applicationContext, "android.permission.RECORD_AUDIO") != 0) {
            return EnumC2943aw2.O;
        }
        try {
            C2172Uw2 c2172Uw22 = C2172Uw2.a;
            rk1 = Boolean.valueOf(C2172Uw2.t());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (!((Boolean) rk1).booleanValue()) {
            return EnumC2943aw2.P;
        }
        try {
            rk12 = I72.g.g(applicationContext);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        if (rk12 == null) {
            return EnumC2943aw2.Q;
        }
        try {
            boolean z = HunterSttNative.INSTANCE.getAvailable() && C3923er0.o.g(applicationContext);
            if (z) {
                C0767Hj0.X = true;
            }
            rk13 = Boolean.valueOf(z);
        } catch (Throwable th3) {
            rk13 = new RK1(th3);
        }
        Object obj3 = Boolean.FALSE;
        if (rk13 instanceof RK1) {
            rk13 = obj3;
        }
        return !((Boolean) rk13).booleanValue() ? EnumC2943aw2.R : EnumC2943aw2.N;
    }
}

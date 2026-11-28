package defpackage;

import android.content.Context;

/* renamed from: v71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7993v71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7993v71(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7993v71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7993v71 c7993v71 = new C7993v71(this.S, cs);
        c7993v71.R = obj;
        return c7993v71;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        try {
            C3494d81 c3494d81 = C3494d81.a;
            int a = C3494d81.a(context, null);
            boolean z = C3494d81.d(context) != null;
            boolean z2 = context.getSharedPreferences("memsearch", 0).getBoolean("fetched_slow", false);
            boolean booleanValue = ((Boolean) G81.o.m(context).j.a()).booleanValue();
            EnumC7743u71 enumC7743u71 = EnumC7743u71.FETCH;
            rk1 = Boolean.valueOf((z ? EnumC7743u71.HAVE_IT : a != 1 ? EnumC7743u71.DEVICE : z2 ? EnumC7743u71.SLOW_BEFORE : !booleanValue ? EnumC7743u71.FREE : enumC7743u71) == enumC7743u71);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? Boolean.FALSE : rk1;
    }
}

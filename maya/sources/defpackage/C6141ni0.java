package defpackage;

import android.content.Context;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/* renamed from: ni0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6141ni0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C4195fw1 T;
    public final /* synthetic */ ZoneId U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6141ni0(Context context, C4195fw1 c4195fw1, ZoneId zoneId, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c4195fw1;
        this.U = zoneId;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6141ni0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6141ni0 c6141ni0 = new C6141ni0(this.S, this.T, this.U, cs);
        c6141ni0.R = obj;
        return c6141ni0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        C4195fw1 c4195fw1 = this.T;
        try {
            DateTimeFormatter dateTimeFormatter = AbstractC7890ui0.a;
            rk1 = AbstractC7890ui0.a(C1779Rc1.R.o(context), c4195fw1, System.currentTimeMillis(), this.U);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}

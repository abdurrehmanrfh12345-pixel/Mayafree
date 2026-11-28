package defpackage;

import android.content.Context;
import java.util.Collections;

/* loaded from: classes.dex */
public final class AS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AS0(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((AS0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AS0(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.R;
        String str = this.S;
        try {
            rk1 = Integer.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getInt("match_size_".concat(str), 2));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = 2;
        }
        if (!((str.equals("ludo") || str.equals("snakes")) ? TK.m(2, 4) : Collections.singletonList(2)).contains(Integer.valueOf(((Number) rk1).intValue()))) {
            rk1 = null;
        }
        Integer num = (Integer) rk1;
        return new Integer(num != null ? num.intValue() : 2);
    }
}

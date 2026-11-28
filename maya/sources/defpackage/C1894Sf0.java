package defpackage;

import android.content.Context;
import com.getmaya.android.telemetry.OpsUploader;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* renamed from: Sf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1894Sf0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1894Sf0(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1894Sf0 c1894Sf0 = (C1894Sf0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1894Sf0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1894Sf0 c1894Sf0 = new C1894Sf0(this.S, cs);
        c1894Sf0.R = obj;
        return c1894Sf0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            C3160bo0 c3160bo0 = OpsUploader.U;
            Context context = this.S;
            if (C3160bo0.j(context)) {
                C0880Il1 c0880Il1 = new C0880Il1(OpsUploader.class);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ((C5777mF2) c0880Il1.b).g = timeUnit.toMillis(45L);
                if (Long.MAX_VALUE - System.currentTimeMillis() <= ((C5777mF2) c0880Il1.b).g) {
                    throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!".toString());
                }
                ((C5777mF2) c0880Il1.b).j = new IQ(2, false, false, false, false, -1L, -1L, SK.t0(new LinkedHashSet()));
                new LE2(C3022bF2.l(context), "maya_ops_funnel_flush", 2, Collections.singletonList((C0984Jl1) c0880Il1.b())).d();
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}

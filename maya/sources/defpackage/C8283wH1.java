package defpackage;

import android.content.ComponentName;
import android.content.Context;
import com.getmaya.android.relay.SendToPcActivity;

/* renamed from: wH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8283wH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3534dI1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8283wH1(C3534dI1 c3534dI1, CS cs) {
        super(2, cs);
        this.R = c3534dI1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8283wH1 c8283wH1 = (C8283wH1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8283wH1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8283wH1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            Context applicationContext = this.R.a.getApplicationContext();
            int i = C4971j2.f.t(applicationContext).i() ? 1 : 2;
            ComponentName componentName = new ComponentName(applicationContext, (Class<?>) SendToPcActivity.class);
            if (applicationContext.getPackageManager().getComponentEnabledSetting(componentName) != i) {
                applicationContext.getPackageManager().setComponentEnabledSetting(componentName, i, 1);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}

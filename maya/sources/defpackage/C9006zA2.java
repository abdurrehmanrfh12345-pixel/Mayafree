package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.ui.facelock.WatchmanActivity;

/* renamed from: zA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9006zA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ WatchmanActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9006zA2(WatchmanActivity watchmanActivity, CS cs) {
        super(2, cs);
        this.R = watchmanActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9006zA2 c9006zA2 = (C9006zA2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c9006zA2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9006zA2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Integer num;
        Object value;
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        C5751m90.e(this.R.getApplicationContext());
        this.R.k0 = C5751m90.c();
        if (RQ2.b(this.R, "android.permission.CAMERA") != 0) {
            num = new Integer(R.string.settings_safety_watchman_need_camera);
        } else {
            P80 p80 = Y80.a;
            if (Y80.g(this.R.getApplicationContext())) {
                num = D70.m.b(this.R.getApplicationContext()) == null ? new Integer(R.string.settings_safety_lock_engine_failed) : null;
            } else {
                Y80.c(this.R.getApplicationContext());
                num = new Integer(R.string.settings_safety_watchman_model_downloading);
            }
        }
        M92 m92 = this.R.h0;
        do {
            value = m92.getValue();
        } while (!m92.h(value, C8006vA2.a((C8006vA2) value, num == null ? R.string.settings_safety_watchman_watching : R.string.settings_safety_watchman_cant_watch, 0, null, 0, num, 14)));
        return C0589Fq2.a;
    }
}

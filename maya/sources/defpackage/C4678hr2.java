package defpackage;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;

/* renamed from: hr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4678hr2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4678hr2(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4678hr2 c4678hr2 = (C4678hr2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4678hr2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4678hr2 c4678hr2 = new C4678hr2(this.S, cs);
        c4678hr2.R = obj;
        return c4678hr2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            ((NotificationManager) this.S.getSystemService("notification")).cancel(7365);
        } catch (Throwable unused) {
        }
        BroadcastReceiver broadcastReceiver = NQ2.b;
        if (broadcastReceiver != null) {
            try {
                this.S.unregisterReceiver(broadcastReceiver);
            } catch (Throwable unused2) {
            }
        }
        NQ2.b = null;
        return C0589Fq2.a;
    }
}

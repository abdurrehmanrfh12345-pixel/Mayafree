package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.internal.a;

/* renamed from: fI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4036fI2 {
    public Object a;
    public boolean b;
    public final /* synthetic */ a c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ a f;

    public AbstractC4036fI2(a aVar, int i, Bundle bundle) {
        this.f = aVar;
        Boolean bool = Boolean.TRUE;
        this.c = aVar;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public final /* bridge */ void a() {
        a aVar = this.f;
        int i = this.d;
        if (i != 0) {
            aVar.v(1, null);
            Bundle bundle = this.e;
            b(new C8313wP(i, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (c()) {
                return;
            }
            aVar.v(1, null);
            b(new C8313wP(8, null));
        }
    }

    public abstract void b(C8313wP c8313wP);

    public abstract boolean c();

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
        synchronized (this.c.k) {
            this.c.k.remove(this);
        }
    }
}

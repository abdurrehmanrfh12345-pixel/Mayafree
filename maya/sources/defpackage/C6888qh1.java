package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* renamed from: qh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6888qh1 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public int i;
    public int j;
    public C6510pB1 l;
    public CharSequence m;
    public String o;
    public Bundle p;
    public Notification r;
    public String s;
    public long t;
    public final boolean u;
    public final Notification v;
    public boolean w;
    public final ArrayList x;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean k = true;
    public boolean n = false;
    public int q = 0;

    public C6888qh1(Context context, String str) {
        Notification notification = new Notification();
        this.v = notification;
        this.a = context;
        this.s = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.j = 0;
        this.x = new ArrayList();
        this.u = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, String str, PendingIntent pendingIntent) {
        this.b.add(new C6638ph1(i == 0 ? null : IconCompat.a(i), str, pendingIntent, new Bundle(), null, null, true, 0, true, false, false));
    }

    public final Notification b() {
        Bundle bundle;
        C4526hF2 c4526hF2 = new C4526hF2(this);
        C6888qh1 c6888qh1 = (C6888qh1) c4526hF2.P;
        C6510pB1 c6510pB1 = c6888qh1.l;
        Notification.Builder builder = (Notification.Builder) c4526hF2.O;
        if (c6510pB1 != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText((CharSequence) c6510pB1.P);
        }
        Notification build = builder.build();
        if (c6510pB1 != null) {
            c6888qh1.l.getClass();
        }
        if (c6510pB1 != null && (bundle = build.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return build;
    }

    public final void d(int i) {
        Notification notification = this.v;
        notification.flags = i | notification.flags;
    }

    public final void e(C6510pB1 c6510pB1) {
        if (this.l != c6510pB1) {
            this.l = c6510pB1;
            if (c6510pB1 == null || ((C6888qh1) c6510pB1.O) == this) {
                return;
            }
            c6510pB1.O = this;
            e(c6510pB1);
        }
    }
}

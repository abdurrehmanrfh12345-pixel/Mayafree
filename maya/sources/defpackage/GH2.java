package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public final class GH2 extends ZH2 {
    public final Context a;
    public final /* synthetic */ C0143Bj0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GH2(C0143Bj0 c0143Bj0, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.b = c0143Bj0;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = C0247Cj0.a;
        C0143Bj0 c0143Bj0 = this.b;
        Context context = this.a;
        int c = c0143Bj0.c(context, i);
        int i2 = AbstractC0663Gj0.c;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent b = c0143Bj0.b(c, context, "n");
            c0143Bj0.g(context, c, b == null ? null : PendingIntent.getActivity(context, 0, b, 201326592));
        }
    }
}

package com.getmaya.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import defpackage.AbstractC2396Xa2;
import defpackage.C0706Gu;
import defpackage.C0810Hu;
import defpackage.C0914Iu;
import defpackage.C3160bo0;
import defpackage.TX2;
import defpackage.XX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/PhoneStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class PhoneStateReceiver extends BroadcastReceiver {
    public static volatile C0706Gu a = new C0706Gu(null, null);
    public static volatile boolean b;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        XX2 c0810Hu;
        C0706Gu c0706Gu;
        if (TX2.b(intent.getAction(), "android.intent.action.PHONE_STATE") && (stringExtra = intent.getStringExtra("state")) != null) {
            String stringExtra2 = intent.getStringExtra("incoming_number");
            C0706Gu c0706Gu2 = a;
            if (stringExtra2 == null || !(!AbstractC2396Xa2.p(stringExtra2))) {
                stringExtra2 = null;
            }
            if (stringExtra.equals(c0706Gu2.a)) {
                if (stringExtra2 != null) {
                    String str = c0706Gu2.b;
                    if (!(!(str == null || AbstractC2396Xa2.p(str)))) {
                        c0810Hu = new C0914Iu(stringExtra2, new C0706Gu(stringExtra, stringExtra2));
                    }
                }
                c0810Hu = new C0810Hu(c0706Gu2);
            } else {
                c0810Hu = new C0914Iu(stringExtra2, new C0706Gu(stringExtra, stringExtra2));
            }
            boolean z = c0810Hu instanceof C0914Iu;
            if (z) {
                c0706Gu = ((C0914Iu) c0810Hu).b;
            } else {
                if (!(c0810Hu instanceof C0810Hu)) {
                    throw new RuntimeException();
                }
                c0706Gu = ((C0810Hu) c0810Hu).a;
            }
            a = c0706Gu;
            C0914Iu c0914Iu = z ? (C0914Iu) c0810Hu : null;
            if (c0914Iu == null) {
                return;
            }
            String str2 = c0914Iu.a;
            if (stringExtra.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
                b = true;
            } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                if (!b) {
                    return;
                }
            } else if (!stringExtra.equals(TelephonyManager.EXTRA_STATE_IDLE) || !b) {
                return;
            } else {
                b = false;
            }
            try {
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.INCOMING_CALL").putExtra("extra_call_state", stringExtra).putExtra("extra_call_number", str2));
            } catch (Exception unused) {
            }
        }
    }
}

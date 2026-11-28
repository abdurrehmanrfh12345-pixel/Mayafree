package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: Mo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1305Mo extends EQ {
    public final C5680ls f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1305Mo(Context context, C3773eF2 c3773eF2, int i) {
        super(context, c3773eF2);
        this.g = i;
        this.f = new C5680ls(this, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L21;
     */
    @Override // defpackage.EQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Context context = this.b;
        switch (this.g) {
            case 0:
                Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver != null) {
                    int intExtra = registerReceiver.getIntExtra("status", -1);
                    return Boolean.valueOf(intExtra == 2 || intExtra == 5);
                }
                C7363sb1 m = C7363sb1.m();
                int i = AbstractC1409No.a;
                m.getClass();
                return Boolean.FALSE;
            case 1:
                Intent registerReceiver2 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver2 != null) {
                    return Boolean.valueOf(registerReceiver2.getIntExtra("status", -1) == 1 || ((float) registerReceiver2.getIntExtra("level", -1)) / ((float) registerReceiver2.getIntExtra("scale", -1)) > 0.15f);
                }
                C7363sb1 m2 = C7363sb1.m();
                int i2 = AbstractC1513Oo.a;
                m2.getClass();
                return Boolean.FALSE;
            default:
                Intent registerReceiver3 = context.registerReceiver(null, e());
                if (registerReceiver3 != null && registerReceiver3.getAction() != null) {
                    String action = registerReceiver3.getAction();
                    if (action != null) {
                        int hashCode = action.hashCode();
                        if (hashCode == -1181163412) {
                            action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                        } else if (hashCode == -730838620) {
                            break;
                        }
                    }
                    return Boolean.valueOf(r3);
                }
                r3 = true;
                return Boolean.valueOf(r3);
        }
    }

    @Override // defpackage.EQ
    public final void c() {
        C7363sb1 m = C7363sb1.m();
        int i = AbstractC5930ms.a;
        m.getClass();
        this.b.registerReceiver(this.f, e());
    }

    @Override // defpackage.EQ
    public final void d() {
        C7363sb1 m = C7363sb1.m();
        int i = AbstractC5930ms.a;
        m.getClass();
        this.b.unregisterReceiver(this.f);
    }

    public final IntentFilter e() {
        switch (this.g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }

    public final void f(Intent intent) {
        switch (this.g) {
            case 0:
                String action = intent.getAction();
                if (action == null) {
                    return;
                }
                C7363sb1 m = C7363sb1.m();
                int i = AbstractC1409No.a;
                m.getClass();
                switch (action.hashCode()) {
                    case -1886648615:
                        if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                            b(Boolean.FALSE);
                            return;
                        }
                        return;
                    case -54942926:
                        if (action.equals("android.os.action.DISCHARGING")) {
                            b(Boolean.FALSE);
                            return;
                        }
                        return;
                    case 948344062:
                        if (action.equals("android.os.action.CHARGING")) {
                            b(Boolean.TRUE);
                            return;
                        }
                        return;
                    case 1019184907:
                        if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                            b(Boolean.TRUE);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            case 1:
                if (intent.getAction() == null) {
                    return;
                }
                C7363sb1 m2 = C7363sb1.m();
                int i2 = AbstractC1513Oo.a;
                intent.getAction();
                m2.getClass();
                String action2 = intent.getAction();
                if (action2 != null) {
                    int hashCode = action2.hashCode();
                    if (hashCode == -1980154005) {
                        if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                            b(Boolean.TRUE);
                            return;
                        }
                        return;
                    } else {
                        if (hashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                            b(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                if (intent.getAction() == null) {
                    return;
                }
                C7363sb1 m3 = C7363sb1.m();
                int i3 = AbstractC6861qa2.a;
                intent.getAction();
                m3.getClass();
                String action3 = intent.getAction();
                if (action3 != null) {
                    int hashCode2 = action3.hashCode();
                    if (hashCode2 == -1181163412) {
                        if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                            b(Boolean.FALSE);
                            return;
                        }
                        return;
                    } else {
                        if (hashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                            b(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }
}

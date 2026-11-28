package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Locale;

/* renamed from: gP2 */
/* loaded from: classes.dex */
public abstract class AbstractC4315gP2 {
    public static final R50 a = new R50("NO_VALUE", 2);

    public static final void a(int i, TO to) {
        to.d0(-268334795);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-1219263057);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = I50.b.x(context);
                to.l0(Q);
            }
            I50 i50 = (I50) Q;
            Object k = AbstractC2628Zg2.k(-1219261158, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == obj) {
                k = AbstractC6217o03.g(Boolean.valueOf(i50.c()), c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1219258820, to, false);
            if (k2 == obj) {
                k2 = AbstractC6217o03.g(Boolean.valueOf(i50.a.getBoolean("_speak_asleep", true)), c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1219256420, to, false);
            if (k3 == obj) {
                k3 = AbstractC6217o03.g(Boolean.valueOf(i50.a.getBoolean("_speak_when_silent", false)), c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-1219251428, to, false);
            Object obj2 = k4;
            if (k4 == obj) {
                C7486t52 c7486t52 = new C7486t52();
                C2980b50 c2980b50 = EnumC6735q50.n0;
                C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
                while (j.hasNext()) {
                    EnumC6735q50 enumC6735q50 = (EnumC6735q50) j.next();
                    i50.getClass();
                    c7486t52.put(enumC6735q50, Boolean.valueOf(i50.a.getBoolean(enumC6735q50.N, enumC6735q50.Q)));
                }
                to.l0(c7486t52);
                obj2 = c7486t52;
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1626307329, to, new C2975b4(interfaceC1367Nd1, i50, interfaceC1367Nd12, interfaceC1367Nd13, (C7486t52) obj2, 4)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 21);
        }
    }

    public static final C8601xY1 b(int i, int i2, int i3) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("replay cannot be negative, but was ", i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("extraBufferCapacity cannot be negative, but was ", i2).toString());
        }
        if (i <= 0 && i2 <= 0 && i3 != 1) {
            throw new IllegalArgumentException("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ".concat(AbstractC5894mj.w(i3)).toString());
        }
        int i4 = i2 + i;
        if (i4 < 0) {
            i4 = Reader.READ_DONE;
        }
        return new C8601xY1(i, i4, i3);
    }

    public static /* synthetic */ C8601xY1 c(int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = 1;
        }
        return b(i, i2, i3);
    }

    public static final int d(EnumC6735q50 enumC6735q50) {
        switch (enumC6735q50.ordinal()) {
            case 0:
                return R.string.settings_safety_triggers_kind_power_connected;
            case 1:
                return R.string.settings_safety_triggers_kind_power_disconnected;
            case 2:
                return R.string.settings_safety_triggers_kind_battery_full;
            case 3:
                return R.string.settings_safety_triggers_kind_battery_low;
            case 4:
                return R.string.settings_safety_triggers_kind_battery_critical;
            case 5:
                return R.string.settings_safety_triggers_kind_power_save_on;
            case 6:
                return R.string.settings_safety_triggers_kind_power_save_off;
            case 7:
                return R.string.settings_safety_triggers_kind_headset_in;
            case 8:
                return R.string.settings_safety_triggers_kind_headset_out;
            case 9:
                return R.string.settings_safety_triggers_kind_bt_connected;
            case 10:
                return R.string.settings_safety_triggers_kind_bt_disconnected;
            case 11:
                return R.string.settings_safety_triggers_kind_wifi_connected;
            case 12:
                return R.string.settings_safety_triggers_kind_wifi_lost;
            case TYPE_UINT32_VALUE:
                return R.string.settings_safety_triggers_kind_airplane_on;
            case TYPE_ENUM_VALUE:
                return R.string.settings_safety_triggers_kind_airplane_off;
            case 15:
                return R.string.settings_safety_triggers_kind_silent_on;
            case 16:
                return R.string.settings_safety_triggers_kind_silent_off;
            case TYPE_SINT32_VALUE:
                return R.string.settings_safety_triggers_kind_app_installed;
            case TYPE_SINT64_VALUE:
                return R.string.settings_safety_triggers_kind_app_removed;
            default:
                throw new RuntimeException();
        }
    }

    public static final void e(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static final boolean f(int i, int i2) {
        return i == i2;
    }

    public static final InterfaceC1047Kb0 g(InterfaceC7851uY1 interfaceC7851uY1, InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        return ((i == 0 || i == -3) && i2 == 1) ? interfaceC7851uY1 : new AbstractC6762qC(i, i2, interfaceC5580lT, interfaceC7851uY1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r2.equals("pro_max") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return defpackage.EnumC2336Wl2.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (r2.equals("promax") != false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC2336Wl2 h(String str) {
        String obj;
        String lowerCase = (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
        if (lowerCase != null) {
            int hashCode = lowerCase.hashCode();
            if (hashCode != -979806313) {
                if (hashCode != -309630766) {
                    if (hashCode == 874513475 && lowerCase.equals("licensed")) {
                        return EnumC2336Wl2.O;
                    }
                }
            }
        }
        return EnumC2336Wl2.N;
    }
}

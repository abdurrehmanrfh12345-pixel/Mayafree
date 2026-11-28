package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.MayaApplication;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class RU1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final RU1 P = new RU1(1, 0);
    public static final RU1 Q = new RU1(1, 1);
    public static final RU1 R = new RU1(1, 2);
    public static final RU1 S = new RU1(1, 3);
    public static final RU1 T = new RU1(1, 4);
    public static final RU1 U = new RU1(1, 5);
    public static final RU1 V = new RU1(1, 6);
    public static final RU1 W = new RU1(1, 7);
    public static final RU1 X = new RU1(1, 8);
    public static final RU1 Y = new RU1(1, 9);
    public static final RU1 Z = new RU1(1, 10);
    public static final RU1 a0 = new RU1(1, 11);
    public static final RU1 b0 = new RU1(1, 12);
    public static final RU1 c0 = new RU1(1, 13);
    public static final RU1 d0 = new RU1(1, 14);
    public static final RU1 e0 = new RU1(1, 15);
    public static final RU1 f0 = new RU1(1, 16);
    public static final RU1 g0 = new RU1(1, 17);
    public static final RU1 h0 = new RU1(1, 18);
    public static final RU1 i0 = new RU1(1, 19);
    public static final RU1 j0 = new RU1(1, 20);
    public static final RU1 k0 = new RU1(1, 21);
    public static final RU1 l0 = new RU1(1, 22);
    public static final RU1 m0 = new RU1(1, 23);
    public static final RU1 n0 = new RU1(1, 24);
    public static final RU1 o0 = new RU1(1, 25);
    public static final RU1 p0 = new RU1(1, 26);
    public static final RU1 q0 = new RU1(1, 27);
    public static final RU1 r0 = new RU1(1, 28);
    public static final RU1 s0 = new RU1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RU1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object rk1;
        Object rk12;
        Object rk13;
        Object rk14;
        switch (this.O) {
            case 0:
                return (CharSequence) ((C1727Qp1) obj).O;
            case 1:
                UU1 uu1 = IW1.g;
                try {
                    File file = W5.a;
                    W5.c("SETTINGS datastore corrupt (" + BT.class.getSimpleName() + ") — rebuilt from shadow");
                } catch (Throwable unused) {
                }
                List list = AX1.a;
                Context context = MayaApplication.N;
                Context context2 = MayaApplication.N;
                C0224Cd1 c0224Cd1 = new C0224Cd1(false);
                AbstractC7509tB1[] abstractC7509tB1Arr = (AbstractC7509tB1[]) Arrays.copyOf(new AbstractC7509tB1[0], 0);
                c0224Cd1.b();
                if (abstractC7509tB1Arr.length > 0) {
                    AbstractC7509tB1 abstractC7509tB1 = abstractC7509tB1Arr[0];
                    throw null;
                }
                if (context2 != null) {
                    try {
                        rk1 = context2.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    SharedPreferences sharedPreferences = (SharedPreferences) rk1;
                    if (sharedPreferences != null) {
                        for (String str : AX1.a) {
                            try {
                                rk14 = sharedPreferences.getString(str, null);
                            } catch (Throwable th2) {
                                rk14 = new RK1(th2);
                            }
                            if (rk14 instanceof RK1) {
                                rk14 = null;
                            }
                            String str2 = (String) rk14;
                            if (str2 != null && str2.length() != 0) {
                                c0224Cd1.e(new C7259sB1(str), str2);
                            }
                        }
                        for (String str3 : AX1.b) {
                            try {
                                rk12 = Boolean.valueOf(sharedPreferences.contains(str3));
                            } catch (Throwable th3) {
                                rk12 = new RK1(th3);
                            }
                            Object obj2 = Boolean.FALSE;
                            if (rk12 instanceof RK1) {
                                rk12 = obj2;
                            }
                            if (((Boolean) rk12).booleanValue()) {
                                try {
                                    rk13 = Long.valueOf(sharedPreferences.getLong(str3, 0L));
                                } catch (Throwable th4) {
                                    rk13 = new RK1(th4);
                                }
                                if (rk13 instanceof RK1) {
                                    rk13 = null;
                                }
                                Long l = (Long) rk13;
                                if (l != null) {
                                    c0224Cd1.e(new C7259sB1(str3), Long.valueOf(l.longValue()));
                                }
                            }
                        }
                    }
                }
                return c0224Cd1;
            case 2:
                return C0589Fq2.a;
            case 3:
                E51 e51 = (E51) obj;
                int i = e51.a;
                String str4 = i == 1 ? "month" : "months";
                StringBuilder sb = new StringBuilder("₹");
                AbstractC8195vw.x(sb, e51.b, " for ", i, " ");
                sb.append(str4);
                return sb.toString();
            case 4:
                return C0589Fq2.a;
            case 5:
                C6965r02 c6965r02 = (C6965r02) obj;
                return "- " + c6965r02.a + ": " + c6965r02.b;
            case 6:
                C6965r02 c6965r022 = (C6965r02) obj;
                return "- " + c6965r022.a + (c6965r022.f ? "" : " (off)") + ": " + c6965r022.b;
            case 7:
                return C8970z12.a((C8970z12) obj, null, null, null, null, null, null, false, 0, false, null, null, null, 0L, 31743);
            case 8:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 9:
                return ((C9160zn0) obj).b;
            case 10:
                return ((C8720y12) obj).d;
            case 11:
                return ((C8720y12) ((C1727Qp1) obj).O).d;
            case 12:
                ((Boolean) obj).booleanValue();
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(XZ2.c((String) obj) != null);
            case TYPE_ENUM_VALUE:
                return S42.a(((Number) obj).intValue());
            case 15:
                return C0589Fq2.a;
            case 16:
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                return ((EnumC7197rw1) obj).O;
            case TYPE_SINT64_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isVisibleToUser()) {
                    r3 = true;
                }
                return Boolean.valueOf(r3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((V90) obj).b;
            case 20:
                return C0589Fq2.a;
            case 21:
                C3067bR c3067bR = (C3067bR) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(c3067bR.a);
                sb2.append(" (");
                return AbstractC6454oy.g(sb2, c3067bR.b, ")");
            case 22:
                V90 v90 = (V90) obj;
                return "- " + v90.b + " (" + v90.c + ") · priority " + v90.d + " · " + SK.R(AbstractC6140ni.v(new String[]{v90.h ? "call" : null, v90.f ? "sms" : null, v90.g ? "whatsapp" : null}), "/", null, null, null, 62) + (v90.e ? " [SOS]" : "");
            case 23:
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 25:
                return (CharSequence) ((C3577dT0) obj).a().get(1);
            case 26:
                return ((W82) obj).a;
            case 27:
                Y82.a.getClass();
                return Collections.singletonList(new C1955Su1(C8502x92.G, Collections.singletonMap("who", (InterfaceC5721m12) obj)));
            case 28:
                return C0779Hm0.n((String) obj, "maya");
            default:
                W5.c((String) obj);
                return C0589Fq2.a;
        }
    }
}

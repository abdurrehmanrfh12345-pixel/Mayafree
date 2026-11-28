package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: ao, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2908ao extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C2908ao P = new C2908ao(1, 0);
    public static final C2908ao Q = new C2908ao(1, 1);
    public static final C2908ao R = new C2908ao(1, 2);
    public static final C2908ao S = new C2908ao(1, 3);
    public static final C2908ao T = new C2908ao(1, 4);
    public static final C2908ao U = new C2908ao(1, 5);
    public static final C2908ao V = new C2908ao(1, 6);
    public static final C2908ao W = new C2908ao(1, 7);
    public static final C2908ao X = new C2908ao(1, 8);
    public static final C2908ao Y = new C2908ao(1, 9);
    public static final C2908ao Z = new C2908ao(1, 10);
    public static final C2908ao a0 = new C2908ao(1, 11);
    public static final C2908ao b0 = new C2908ao(1, 12);
    public static final C2908ao c0 = new C2908ao(1, 13);
    public static final C2908ao d0 = new C2908ao(1, 14);
    public static final C2908ao e0 = new C2908ao(1, 15);
    public static final C2908ao f0 = new C2908ao(1, 16);
    public static final C2908ao g0 = new C2908ao(1, 17);
    public static final C2908ao h0 = new C2908ao(1, 18);
    public static final C2908ao i0 = new C2908ao(1, 19);
    public static final C2908ao j0 = new C2908ao(1, 20);
    public static final C2908ao k0 = new C2908ao(1, 21);
    public static final C2908ao l0 = new C2908ao(1, 22);
    public static final C2908ao m0 = new C2908ao(1, 23);
    public static final C2908ao n0 = new C2908ao(1, 24);
    public static final C2908ao o0 = new C2908ao(1, 25);
    public static final C2908ao p0 = new C2908ao(1, 26);
    public static final C2908ao q0 = new C2908ao(1, 27);
    public static final C2908ao r0 = new C2908ao(1, 28);
    public static final C2908ao s0 = new C2908ao(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2908ao(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CharSequence contentDescription;
        CS cs = null;
        boolean z = true;
        z = true;
        int i = 0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                ((C2653Zn) obj).S0();
                return c0589Fq2;
            case 1:
                return c0589Fq2;
            case 2:
                return Long.valueOf(((Number) obj).longValue());
            case 3:
                ((WD0) obj).b();
                return c0589Fq2;
            case 4:
                return c0589Fq2;
            case 5:
                return c0589Fq2;
            case 6:
                InterfaceC3431ct1 interfaceC3431ct1 = (InterfaceC3431ct1) obj;
                C3356ca2 c3356ca2 = AndroidCompositionLocals_androidKt.b;
                interfaceC3431ct1.getClass();
                if (((Context) AbstractC8716y03.b(interfaceC3431ct1, c3356ca2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC4929is.b;
                }
                InterfaceC4428gs.a.getClass();
                return C4177fs.c;
            case 7:
                return c0589Fq2;
            case 8:
                C0030Ah.N.h((String) obj);
                return c0589Fq2;
            case 9:
                return ((C8683xt) obj).b;
            case 10:
                AbstractC9081zT1.f((C6332oT1) obj, 0);
                return c0589Fq2;
            case 11:
                return ((C3577dT0) obj).a.group();
            case 12:
                C3067bR c3067bR = (C3067bR) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(c3067bR.a);
                sb.append(" (");
                return AbstractC6454oy.g(sb, c3067bR.b, ")");
            case TYPE_UINT32_VALUE:
                return AbstractC1564Pa2.p0(18, ((I31) obj).a);
            case TYPE_ENUM_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                CharSequence text = accessibilityNodeInfo.getText();
                if ((text == null || AbstractC2396Xa2.p(text)) && ((contentDescription = accessibilityNodeInfo.getContentDescription()) == null || AbstractC2396Xa2.p(contentDescription))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 15:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) obj).byteValue() & 255)}, 1));
            case 16:
                KX2.d(CA.c, null, 0, new C6504pA((KY1) obj, null), 3);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(KY2.e((String) obj) != null);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Boolean) obj).booleanValue();
                return c0589Fq2;
            case 20:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 21:
                PC pc = (PC) obj;
                boolean z2 = pc.a;
                String str = z2 ? "Maya" : "Boss";
                String str2 = pc.b;
                if (z2) {
                    List list = AbstractC2490Xy0.a;
                    str2 = AbstractC2490Xy0.c(B30.b(str2), false);
                }
                return AbstractC3830eU.j(str, ": ", AbstractC1564Pa2.p0(220, str2.replace('\n', ' ')));
            case 22:
                ((Number) obj).intValue();
                return c0589Fq2;
            case 23:
                int intValue = ((Number) obj).intValue();
                C5520lE c5520lE = C5520lE.a;
                C5520lE.i(new C3269cF(intValue, i, cs));
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int intValue2 = ((Number) obj).intValue();
                C5520lE c5520lE2 = C5520lE.a;
                C5520lE.i(new C3269cF(intValue2, z ? 1 : 0, cs));
                return c0589Fq2;
            case 25:
                int intValue3 = ((Number) obj).intValue();
                C5520lE c5520lE3 = C5520lE.a;
                C5520lE.i(new C3269cF(intValue3, 2, cs));
                return c0589Fq2;
            case 26:
                return Boolean.valueOf(AbstractC8606xZ2.a((String) obj) != null);
            case 27:
                return ((C4029fH) obj).a;
            case 28:
                return ((C5256kA1) obj).b;
            default:
                AbstractC9081zT1.f((C6332oT1) obj, 1);
                return c0589Fq2;
        }
    }
}

package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: tt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7686tt2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C7686tt2 P = new C7686tt2(1, 0);
    public static final C7686tt2 Q = new C7686tt2(1, 1);
    public static final C7686tt2 R = new C7686tt2(1, 2);
    public static final C7686tt2 S = new C7686tt2(1, 3);
    public static final C7686tt2 T = new C7686tt2(1, 4);
    public static final C7686tt2 U = new C7686tt2(1, 5);
    public static final C7686tt2 V = new C7686tt2(1, 6);
    public static final C7686tt2 W = new C7686tt2(1, 7);
    public static final C7686tt2 X = new C7686tt2(1, 8);
    public static final C7686tt2 Y = new C7686tt2(1, 9);
    public static final C7686tt2 Z = new C7686tt2(1, 10);
    public static final C7686tt2 a0 = new C7686tt2(1, 11);
    public static final C7686tt2 b0 = new C7686tt2(1, 12);
    public static final C7686tt2 c0 = new C7686tt2(1, 13);
    public static final C7686tt2 d0 = new C7686tt2(1, 14);
    public static final C7686tt2 e0 = new C7686tt2(1, 15);
    public static final C7686tt2 f0 = new C7686tt2(1, 16);
    public static final C7686tt2 g0 = new C7686tt2(1, 17);
    public static final C7686tt2 h0 = new C7686tt2(1, 18);
    public static final C7686tt2 i0 = new C7686tt2(1, 19);
    public static final C7686tt2 j0 = new C7686tt2(1, 20);
    public static final C7686tt2 k0 = new C7686tt2(1, 21);
    public static final C7686tt2 l0 = new C7686tt2(1, 22);
    public static final C7686tt2 m0 = new C7686tt2(1, 23);
    public static final C7686tt2 n0 = new C7686tt2(1, 24);
    public static final C7686tt2 o0 = new C7686tt2(1, 25);
    public static final C7686tt2 p0 = new C7686tt2(1, 26);
    public static final C7686tt2 q0 = new C7686tt2(1, 27);
    public static final C7686tt2 r0 = new C7686tt2(1, 28);
    public static final C7686tt2 s0 = new C7686tt2(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7686tt2(int i, int i2) {
        super(i);
        this.O = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0189  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        char c;
        EnumC1560Oz2 enumC1560Oz2;
        char c2;
        EnumC1560Oz2 enumC1560Oz22;
        String obj2;
        String obj3;
        CharSequence className;
        CharSequence text;
        String obj4;
        switch (this.O) {
            case 0:
                long j = ((C5716m02) obj).a;
                return new C7119rd(C5716m02.d(j), C5716m02.b(j));
            case 1:
                C7119rd c7119rd = (C7119rd) obj;
                return new C5716m02(KZ2.a(c7119rd.a, c7119rd.b));
            case 2:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 3:
                return new C2430Xj0(AbstractC2851aZ2.a(2));
            case 4:
                Object parent = ((View) obj).getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 5:
                Object tag = ((View) obj).getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC9036zI0) {
                    return (InterfaceC9036zI0) tag;
                }
                return null;
            case 6:
                Object parent2 = ((View) obj).getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            case 7:
                Object tag2 = ((View) obj).getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag2 instanceof InterfaceC3892ej1) {
                    return (InterfaceC3892ej1) tag2;
                }
                return null;
            case 8:
                Object parent3 = ((View) obj).getParent();
                if (parent3 instanceof View) {
                    return (View) parent3;
                }
                return null;
            case 9:
                Object tag3 = ((View) obj).getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag3 instanceof InterfaceC7057rN1) {
                    return (InterfaceC7057rN1) tag3;
                }
                return null;
            case 10:
                Object parent4 = ((View) obj).getParent();
                if (parent4 instanceof View) {
                    return (View) parent4;
                }
                return null;
            case 11:
                Object tag4 = ((View) obj).getTag(R.id.view_tree_view_model_store_owner);
                if (tag4 instanceof InterfaceC0713Gv2) {
                    return (InterfaceC0713Gv2) tag4;
                }
                return null;
            case 12:
                W5.c((String) obj);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                C7420sp2 c7420sp2 = (C7420sp2) obj;
                return c7420sp2.N + " (" + c7420sp2.O + ")";
            case TYPE_ENUM_VALUE:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 15:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 16:
                C7420sp2 c7420sp22 = (C7420sp2) obj;
                return "- " + c7420sp22.N + " (" + c7420sp22.O + ")";
            case TYPE_SINT32_VALUE:
                C7702tx2 c7702tx2 = (C7702tx2) obj;
                return c7702tx2.a + ":" + c7702tx2.b;
            case TYPE_SINT64_VALUE:
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str = (String) obj;
                return AbstractC2396Xa2.u(str, "\n", false) ? str : "\n".concat(str);
            case 20:
                C1664Pz2 c1664Pz2 = (C1664Pz2) obj;
                EnumC1560Oz2 enumC1560Oz23 = EnumC1560Oz2.N;
                EnumC1560Oz2 enumC1560Oz24 = c1664Pz2.a;
                if (enumC1560Oz24 != enumC1560Oz23 && (enumC1560Oz2 = c1664Pz2.b) != enumC1560Oz23) {
                    if (c1664Pz2.c <= 0) {
                        c = 3;
                    } else {
                        EnumC1560Oz2 enumC1560Oz25 = EnumC1560Oz2.Q;
                        if (enumC1560Oz24 != enumC1560Oz25 && enumC1560Oz2 != enumC1560Oz25) {
                            c = 2;
                        }
                    }
                    return Boolean.valueOf(!(c != 2));
                }
                c = 1;
                return Boolean.valueOf(!(c != 2));
            case 21:
                C1664Pz2 c1664Pz22 = (C1664Pz2) obj;
                EnumC1560Oz2 enumC1560Oz26 = EnumC1560Oz2.N;
                EnumC1560Oz2 enumC1560Oz27 = c1664Pz22.a;
                if (enumC1560Oz27 != enumC1560Oz26 && (enumC1560Oz22 = c1664Pz22.b) != enumC1560Oz26) {
                    if (c1664Pz22.c <= 0) {
                        c2 = 3;
                    } else {
                        EnumC1560Oz2 enumC1560Oz28 = EnumC1560Oz2.Q;
                        if (enumC1560Oz27 != enumC1560Oz28 && enumC1560Oz22 != enumC1560Oz28) {
                            c2 = 2;
                        }
                    }
                    return Boolean.valueOf(!(c2 == 3));
                }
                c2 = 1;
                return Boolean.valueOf(!(c2 == 3));
            case 22:
                return Boolean.valueOf(AbstractC2827aT2.h((String) obj) != null);
            case 23:
                C2392Wz2 c2392Wz2 = (C2392Wz2) obj;
                String str2 = c2392Wz2.b.N;
                String str3 = c2392Wz2.d;
                String g = AbstractC2396Xa2.p(str3) ^ true ? AbstractC1815Rl1.g(" — '", str3, "'") : "";
                String str4 = c2392Wz2.i ? "" : " (repeat)";
                StringBuilder sb = new StringBuilder("#");
                sb.append(c2392Wz2.a);
                sb.append(" [");
                sb.append(str2);
                sb.append("] ");
                return AbstractC5894mj.k(c2392Wz2.c, g, str4, sb);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC1564Pa2.s0(AbstractC1564Pa2.p0(30, (String) obj).replace('\"', '\'').replace('\n', ' ')).toString();
            case 25:
                return "#" + ((C3507dB2) obj).a;
            case 26:
                return ((VQ1) obj).a();
            case 27:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                String str5 = null;
                String lowerCase = viewIdResourceName != null ? viewIdResourceName.toLowerCase(Locale.ROOT) : null;
                if (lowerCase == null) {
                    lowerCase = "";
                }
                String j02 = AbstractC1564Pa2.j0(lowerCase, '/', lowerCase);
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                if (contentDescription != null && (obj2 = contentDescription.toString()) != null) {
                    str5 = obj2.toLowerCase(Locale.ROOT);
                }
                String str6 = str5 != null ? str5 : "";
                List list = C9014zC2.f;
                boolean z = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC1564Pa2.x(j02, (String) it.next(), false)) {
                            z = true;
                            return Boolean.valueOf(z);
                        }
                    }
                }
                List list2 = C9014zC2.g;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC1564Pa2.x(str6, (String) it2.next(), false)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 28:
                CharSequence contentDescription2 = ((AccessibilityNodeInfo) obj).getContentDescription();
                return Boolean.valueOf(AbstractC2396Xa2.o((contentDescription2 == null || (obj3 = contentDescription2.toString()) == null) ? null : AbstractC1564Pa2.s0(obj3).toString(), "Send"));
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                boolean z2 = false;
                if (!accessibilityNodeInfo2.isEditable() && (((className = accessibilityNodeInfo2.getClassName()) == null || (obj4 = className.toString()) == null || !AbstractC1564Pa2.x(obj4, "ImageView", false)) && (text = accessibilityNodeInfo2.getText()) != null && !AbstractC2396Xa2.p(text))) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
        }
    }
}

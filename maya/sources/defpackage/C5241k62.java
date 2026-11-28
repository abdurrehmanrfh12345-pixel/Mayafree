package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: k62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5241k62 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5241k62(Context context, Enum r2, Object obj, int i) {
        super(0);
        this.O = i;
        this.R = context;
        this.Q = r2;
        this.P = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0276, code lost:
    
        if (r5 >= 2) goto L140;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0168 A[SYNTHETIC] */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object rk1;
        int i;
        String obj;
        C1727Qp1 c1727Qp1;
        boolean x;
        int i2 = 1;
        switch (this.O) {
            case 0:
                ((C3737e62) this.Q).d(H30.N);
                AbstractC6966r03.a((Context) this.R);
                ((InterfaceC1367Nd1) this.P).setValue(0);
                return C0589Fq2.a;
            case 1:
                ((InterfaceC1367Nd1) this.P).setValue((V90) this.Q);
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 2:
                return new C5667lo2((String) this.Q, (List) this.R, ((S82) this.P).l);
            case 3:
                XI0 xi0 = (XI0) ((C8869yd) this.R).a;
                C8115vc c8115vc = (C8115vc) this.P;
                ((C3150bl2) this.Q).getClass();
                if (xi0 instanceof WI0) {
                    xi0.getClass();
                    try {
                        c8115vc.a(((WI0) xi0).a);
                    } catch (IllegalArgumentException unused) {
                    }
                } else if (xi0 instanceof VI0) {
                    xi0.getClass();
                }
                return C0589Fq2.a;
            case 4:
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
                EnumC8662xn2 enumC8662xn2 = (EnumC8662xn2) this.Q;
                interfaceC1367Nd1.setValue(enumC8662xn2);
                ((C0993Jn2) this.R).b.edit().putString("sensitivity", enumC8662xn2.N).apply();
                return C0589Fq2.a;
            case 5:
                AbstractC7820uQ2.b((Context) this.R, (InterfaceC1367Nd1) this.P, (EnumC5425kq2) this.Q);
                return C0589Fq2.a;
            case 6:
                Context context = (Context) this.R;
                SharedPreferences.Editor e = AbstractC8195vw.e(0, context, "maya_agentic");
                e.putString("ultra_voice", ((EnumC7174rq2) this.Q).N);
                e.apply();
                B7 b7 = B7.d;
                b7.a();
                SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                edit.putString("voice", "ultra");
                edit.apply();
                b7.a();
                ((InterfaceC0439Ef0) this.P).a();
                return C0589Fq2.a;
            case 7:
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.P;
                if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                    interfaceC1367Nd12.setValue(Boolean.TRUE);
                    KX2.d((InterfaceC7329sT) this.Q, null, 0, new C0593Fr2((C2360Wr2) this.R, interfaceC1367Nd12, null), 3);
                }
                return C0589Fq2.a;
            case 8:
                try {
                    ((Context) this.R).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) this.P)).addFlags(268435456));
                } catch (Throwable unused2) {
                }
                ((InterfaceC0439Ef0) this.Q).a();
                return C0589Fq2.a;
            case 9:
                MediaPlayer mediaPlayer = (MediaPlayer) this.R;
                try {
                    mediaPlayer.reset();
                } catch (Throwable unused3) {
                }
                try {
                    mediaPlayer.release();
                } catch (Throwable unused4) {
                }
                C8190vu2 c8190vu2 = (C8190vu2) this.Q;
                c8190vu2.f0.post(new RunnableC3154bm2(i2, (C7940uu2) this.P, c8190vu2));
                return C0589Fq2.a;
            case 10:
                L l = (L) this.Q;
                l.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC5107ja) this.R);
                AbstractC5833mT2.t(l).a.remove((C1961Sw) this.P);
                return C0589Fq2.a;
            case 11:
                Context context2 = (Context) this.R;
                C7448sw2 c7448sw2 = new C7448sw2(context2, null);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.Q;
                KX2.d(interfaceC7329sT, null, 0, c7448sw2, 3);
                if (TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(((C3233c6) this.P).b).toString(), '/'), "maya-plan://agentic")) {
                    KX2.d(interfaceC7329sT, null, 0, new C7698tw2(context2, null), 3);
                }
                return C0589Fq2.a;
            case 12:
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.P;
                if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                    ((C6207ny2) this.Q).d();
                    ((InterfaceC1367Nd1) this.R).setValue(null);
                }
                interfaceC1367Nd13.setValue(Boolean.valueOf(true ^ ((Boolean) interfaceC1367Nd13.getValue()).booleanValue()));
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                ((InterfaceC0959Jf0) this.Q).j((EnumC0392Dt1) ((InterfaceC1367Nd1) this.P).getValue(), ((C3702dy2) this.R).a);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                Context context3 = (Context) this.R;
                boolean z = RQ2.b(context3, "android.permission.RECORD_AUDIO") != 0;
                EnumC4208fz2 enumC4208fz2 = EnumC4208fz2.MIC_PERMISSION;
                Object obj2 = C0589Fq2.a;
                EnumC4208fz2 enumC4208fz22 = (EnumC4208fz2) this.Q;
                if (enumC4208fz22 == enumC4208fz2 && z) {
                    try {
                        ((C6315oP0) this.P).b("android.permission.RECORD_AUDIO");
                        rk1 = obj2;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (!(true ^ (rk1 instanceof RK1))) {
                        C3706dz2.a.d(context3, enumC4208fz22, AbstractC4040fJ2.a(context3), "card");
                    }
                } else {
                    C3706dz2.a.d(context3, enumC4208fz22, C3706dz2.a(context3, enumC4208fz22), "card");
                }
                return obj2;
            case 15:
                C9014zC2 c9014zC2 = (C9014zC2) this.Q;
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.R;
                if (c9014zC2.h(mayaAccessibilityService) == null || (((RB2) this.P) == RB2.N && c9014zC2.B(mayaAccessibilityService).isEmpty())) {
                    return Boolean.TRUE;
                }
                return null;
            case 16:
                RB2 S = ((C9014zC2) this.Q).S((MayaAccessibilityService) this.R);
                if (S == null) {
                    return null;
                }
                if (S != RB2.P || ((SG1) this.P).N > 0) {
                    return S;
                }
                return null;
            case TYPE_SINT32_VALUE:
                ((LC2) this.Q).getClass();
                C4514hC2 c4514hC2 = C4514hC2.R;
                MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) this.R;
                ArrayList i3 = mayaAccessibilityService2.i(c4514hC2);
                ArrayList arrayList = new ArrayList();
                Iterator it = i3.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (mayaAccessibilityService2.y((AccessibilityNodeInfo) next)) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next2;
                    Rect rect = (Rect) this.P;
                    if (rect == null || !TX2.b(MayaAccessibilityService.d(accessibilityNodeInfo), rect)) {
                        arrayList2.add(next2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it3.next();
                    CharSequence text = accessibilityNodeInfo2.getText();
                    if (text == null || (obj = text.toString()) == null) {
                        CharSequence contentDescription = accessibilityNodeInfo2.getContentDescription();
                        obj = contentDescription != null ? contentDescription.toString() : null;
                    }
                    if (obj == null) {
                        obj = "";
                    }
                    String obj3 = AbstractC1564Pa2.s0(obj).toString();
                    if (obj3.length() != 0) {
                        if (obj3.length() > 40) {
                            CharSequence className = accessibilityNodeInfo2.getClassName();
                            String obj4 = className != null ? className.toString() : null;
                            if (obj4 == null) {
                                obj4 = "";
                            }
                            if (!AbstractC1564Pa2.x(obj4, "Button", false)) {
                                String viewIdResourceName = accessibilityNodeInfo2.getViewIdResourceName();
                                x = AbstractC1564Pa2.x(viewIdResourceName != null ? viewIdResourceName : "", "button", false);
                                if (x) {
                                    c1727Qp1 = new C1727Qp1(obj3, accessibilityNodeInfo2);
                                    if (c1727Qp1 == null) {
                                        arrayList3.add(c1727Qp1);
                                    }
                                }
                            }
                        }
                        x = true;
                        if (x) {
                        }
                    }
                    c1727Qp1 = null;
                    if (c1727Qp1 == null) {
                    }
                }
                Set set = LW.a;
                ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    arrayList4.add((String) ((C1727Qp1) it4.next()).N);
                }
                boolean isEmpty = arrayList4.isEmpty();
                Set set2 = LW.a;
                if (!isEmpty) {
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        if (LW.a((String) it5.next())) {
                            if (!arrayList4.isEmpty()) {
                                Iterator it6 = arrayList4.iterator();
                                while (it6.hasNext()) {
                                    String str = (String) it6.next();
                                    if (!LW.b(str) && !LW.c(str)) {
                                    }
                                    if (i2 == 0) {
                                        return arrayList3;
                                    }
                                    return null;
                                }
                            }
                            i2 = 0;
                            if (i2 == 0) {
                            }
                        }
                    }
                }
                if (arrayList4.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it7 = arrayList4.iterator();
                    i = 0;
                    while (it7.hasNext()) {
                        String str2 = (String) it7.next();
                        if (LW.b(str2) || LW.c(str2)) {
                            i++;
                            if (i < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                }
                break;
            case TYPE_SINT64_VALUE:
                ((LC2) this.Q).getClass();
                return LC2.b((MayaAccessibilityService) this.R, (String) this.P);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                CJ1 cj1 = (CJ1) this.Q;
                String str3 = (String) this.R;
                synchronized (cj1.b) {
                    try {
                        cj1.e();
                        int size = cj1.c.size();
                        YK.y(cj1.c, new C3334cV0(str3, 21));
                        if (cj1.c.size() != size) {
                            cj1.f();
                        }
                        cj1.c.size();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ((InterfaceC1367Nd1) this.P).setValue(((CJ1) this.Q).c());
                return C0589Fq2.a;
            case 20:
                CJ1 cj12 = (CJ1) this.Q;
                String str4 = (String) ((InterfaceC1367Nd1) this.P).getValue();
                synchronized (cj12.b) {
                    cj12.e();
                    String obj5 = AbstractC1564Pa2.s0(str4).toString();
                    if (obj5.length() != 0) {
                        ArrayList arrayList5 = cj12.c;
                        if (!arrayList5.isEmpty()) {
                            Iterator it8 = arrayList5.iterator();
                            while (it8.hasNext()) {
                                if (AbstractC2396Xa2.o((String) it8.next(), obj5)) {
                                }
                            }
                        }
                        cj12.c.add(obj5);
                        cj12.f();
                    }
                }
                ((InterfaceC1367Nd1) this.P).setValue("");
                ((InterfaceC1367Nd1) this.R).setValue(((CJ1) this.Q).c());
                return C0589Fq2.a;
            case 21:
                String str5 = ((DJ1) this.R).a;
                CJ1 cj13 = (CJ1) this.Q;
                cj13.a(str5);
                ((InterfaceC1367Nd1) this.P).setValue(cj13.h());
                return C0589Fq2.a;
            default:
                KX2.d((InterfaceC7329sT) this.Q, null, 0, new C6019nD2((Context) this.R, (C6422oq) this.P, null), 3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5241k62(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5241k62(Object obj, Object obj2, Object obj3, int i, boolean z) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.P = obj2;
        this.R = obj3;
    }
}

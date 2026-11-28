package defpackage;

import android.app.Activity;
import android.content.ClipDescription;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: ok2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6401ok2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6401ok2(int i, Object obj, Object obj2) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x04ff  */
    /* JADX WARN: Type inference failed for: r7v15, types: [dL, bL] */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        boolean z;
        boolean z2;
        TG tg;
        CharSequence className;
        CharSequence text;
        String obj2;
        int i = 3;
        Activity activity = null;
        int i2 = 12;
        int i3 = 4;
        int i4 = 6;
        int i5 = 18;
        r13 = false;
        r13 = false;
        r13 = false;
        r13 = false;
        boolean z3 = false;
        r13 = false;
        boolean z4 = false;
        int i6 = 1;
        switch (this.O) {
            case 0:
                return new C0002Aa(7, (InterfaceC1367Nd1) this.P, (C7121rd1) this.Q);
            case 1:
                C7325sS c7325sS = (C7325sS) obj;
                C8900yk2 c8900yk2 = (C8900yk2) this.P;
                boolean z5 = c8900yk2.f instanceof C4923iq1;
                boolean z6 = !C4904il2.b(c8900yk2.l().b);
                C3419cq1 c3419cq1 = c8900yk2.k;
                boolean z7 = z6 && ((Boolean) c3419cq1.getValue()).booleanValue() && !z5;
                C7211s c7211s = new C7211s(1, i5);
                C8575xS c8575xS = (C8575xS) this.Q;
                C7325sS.b(c7325sS, c7211s, z7, new C0253Ck2(c8575xS, c8900yk2, r13 ? 1 : 0));
                C7325sS.b(c7325sS, new C7211s(2, i5), z6 && !z5, new C0253Ck2(c8575xS, c8900yk2, 1));
                if (!((Boolean) c3419cq1.getValue()).booleanValue() || (tg = c8900yk2.g) == null) {
                    z = true;
                } else {
                    ClipDescription primaryClipDescription = ((L9) tg).a.getPrimaryClipDescription();
                    z = true;
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        z2 = true;
                        C7325sS.b(c7325sS, new C7211s(i, i5), z2, new C0253Ck2(c8575xS, c8900yk2, 2));
                        C7325sS.b(c7325sS, new C7211s(i3, i5), C4904il2.c(c8900yk2.l().b) != c8900yk2.l().a.N.length() ? z : false, new C0253Ck2(c8575xS, c8900yk2, i));
                        return C0589Fq2.a;
                    }
                }
                z2 = false;
                C7325sS.b(c7325sS, new C7211s(i, i5), z2, new C0253Ck2(c8575xS, c8900yk2, 2));
                C7325sS.b(c7325sS, new C7211s(i3, i5), C4904il2.c(c8900yk2.l().b) != c8900yk2.l().a.N.length() ? z : false, new C0253Ck2(c8575xS, c8900yk2, i));
                return C0589Fq2.a;
            case 2:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                List list = (List) this.P;
                if (list != null) {
                    int size = list.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        C1727Qp1 c1727Qp1 = (C1727Qp1) list.get(i7);
                        AbstractC8443wv1.e(abstractC8443wv1, (AbstractC8693xv1) c1727Qp1.N, ((C8454wy0) c1727Qp1.O).a);
                    }
                }
                List list2 = (List) this.Q;
                if (list2 != null) {
                    int size2 = list2.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        C1727Qp1 c1727Qp12 = (C1727Qp1) list2.get(i8);
                        AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) c1727Qp12.N;
                        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) c1727Qp12.O;
                        AbstractC8443wv1.e(abstractC8443wv1, abstractC8693xv1, interfaceC0439Ef0 != null ? ((C8454wy0) interfaceC0439Ef0.a()).a : 0L);
                    }
                }
                return C0589Fq2.a;
            case 3:
                C7158rm2 c7158rm2 = (C7158rm2) obj;
                ((C8408wm2) this.P).getClass();
                List d0 = AbstractC1564Pa2.d0(c7158rm2.a, new char[]{'_'}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : d0) {
                    if (((String) obj3).length() >= 4) {
                        arrayList.add(obj3);
                    }
                }
                int i9 = 0;
                for (String str : (Set) this.Q) {
                    if (str.length() >= 4) {
                        Iterator it = arrayList.iterator();
                        int i10 = 0;
                        while (true) {
                            boolean hasNext = it.hasNext();
                            Map map = C8408wm2.b;
                            if (hasNext) {
                                String str2 = (String) it.next();
                                int i11 = (AbstractC2396Xa2.u(str2, str, false) || AbstractC2396Xa2.u(str, str2, false)) ? 6 : C3180bt0.a(str2, str) ? 5 : 0;
                                if (i11 > i10) {
                                    i10 = i11;
                                }
                            } else {
                                if (i10 == 0) {
                                    for (String str3 : c7158rm2.d) {
                                        if (str3.length() >= 4 && (AbstractC2396Xa2.u(str3, str, false) || AbstractC2396Xa2.u(str, str3, false) || C3180bt0.a(str3, str))) {
                                            i10 = 2;
                                        }
                                    }
                                }
                                i9 += i10;
                            }
                        }
                    }
                }
                return new C7908um2(i9, 0, false);
            case 4:
                KX2.d((InterfaceC7329sT) this.P, null, 4, new C1516Oo2((C1620Po2) this.Q, null), 1);
                return new C1565Pb(i4);
            case 5:
                C1620Po2 c1620Po2 = (C1620Po2) this.P;
                C6986r52 c6986r52 = c1620Po2.j;
                C1620Po2 c1620Po22 = (C1620Po2) this.Q;
                c6986r52.add(c1620Po22);
                return new C0002Aa(9, c1620Po2, c1620Po22);
            case 6:
                return new C0002Aa(10, (C1620Po2) this.P, (C1101Ko2) this.Q);
            case 7:
                C1620Po2 c1620Po23 = (C1620Po2) this.P;
                C6986r52 c6986r522 = c1620Po23.i;
                C1412No2 c1412No2 = (C1412No2) this.Q;
                c6986r522.add(c1412No2);
                return new C0002Aa(11, c1620Po23, c1412No2);
            case 8:
                InterfaceC2919aq2 interfaceC2919aq2 = (InterfaceC2919aq2) obj;
                WW ww = (WW) this.P;
                C5435kt0 c5435kt0 = (C5435kt0) ww.O;
                C2456Xp2 c2456Xp2 = (C2456Xp2) this.Q;
                synchronized (c5435kt0) {
                    try {
                        if (interfaceC2919aq2.a()) {
                            ((C3164bp0) ww.P).e(c2456Xp2, interfaceC2919aq2);
                        } else {
                            ((C3164bp0) ww.P).h(c2456Xp2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return C0589Fq2.a;
            case 9:
                return new C0002Aa(i2, (MediaPlayer[]) this.Q, (InterfaceC1367Nd1) this.P);
            case 10:
                ((Number) obj).longValue();
                C0385Dr2 c0385Dr2 = (C0385Dr2) this.P;
                float f = c0385Dr2.e;
                c0385Dr2.e = 0.0f;
                ((InterfaceC0543Ff0) this.Q).l(Float.valueOf(f));
                return C0589Fq2.a;
            case 11:
                C7940uu2 c7940uu2 = (C7940uu2) this.Q;
                C8190vu2 c8190vu2 = (C8190vu2) this.P;
                c8190vu2.post(new RunnableC3221c3(c8190vu2, c7940uu2, (SurfaceTexture) obj, 21));
                return C0589Fq2.a;
            case 12:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Context context = (Context) this.P;
                Context context2 = context;
                while (true) {
                    if (context2 instanceof Activity) {
                        activity = (Activity) context2;
                    } else if (context2 instanceof ContextWrapper) {
                        context2 = ((ContextWrapper) context2).getBaseContext();
                    }
                }
                if (activity != null && RQ2.e(activity, "android.permission.RECORD_AUDIO")) {
                    z4 = true;
                }
                if (!booleanValue && !z4) {
                    AbstractC4040fJ2.a(context);
                }
                C3706dz2.a.d(context, (EnumC4208fz2) this.Q, true, "card");
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                Map.Entry entry = (Map.Entry) obj;
                String str4 = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                String str5 = num.intValue() > 1 ? "aakhri " : "";
                String format = ((SimpleDateFormat) this.P).format(new Date(((Number) ((HashMap) this.Q).get(str4)).longValue()));
                StringBuilder sb = new StringBuilder();
                sb.append(str4);
                sb.append(" ");
                sb.append(num);
                sb.append(" baar (");
                sb.append(str5);
                return AbstractC6454oy.g(sb, format, ")");
            case TYPE_ENUM_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo.isEditable() && (((className = accessibilityNodeInfo.getClassName()) == null || (obj2 = className.toString()) == null || !AbstractC1564Pa2.x(obj2, "ImageView", false)) && (text = accessibilityNodeInfo.getText()) != null && !AbstractC2396Xa2.p(text))) {
                    ((C9014zC2) this.P).getClass();
                    if (C9014zC2.n((MayaAccessibilityService) this.Q, accessibilityNodeInfo)) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
            case 15:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float floatValue = ((Number) ((C1569Pc) this.P).d()).floatValue();
                float e = BU2.e(C5716m02.b(interfaceC2712a10.d()) * floatValue, 1.0f);
                float d = C5716m02.d(interfaceC2712a10.d());
                C4109fb c4109fb = (C4109fb) this.Q;
                C4526hF2 F = interfaceC2712a10.F();
                long C = F.C();
                F.t().o();
                try {
                    ((CP) F.O).p(0.0f, 0.0f, d, e, 1);
                    long a = OX2.a(c4109fb.a.getWidth(), c4109fb.a.getHeight());
                    long a2 = OX2.a((int) C5716m02.d(interfaceC2712a10.d()), (int) C5716m02.b(interfaceC2712a10.d()));
                    float[] c = AbstractC5467l03.c();
                    Arrays.fill(c, 0, 20, 0.0f);
                    c[0] = 1.0f;
                    c[12] = 1.0f;
                    c[6] = 1.0f;
                    c[18] = 1.0f;
                    float f2 = 1 - floatValue;
                    float f3 = 0.213f * f2;
                    float f4 = 0.715f * f2;
                    float f5 = f2 * 0.072f;
                    c[0] = f3 + floatValue;
                    c[1] = f4;
                    c[2] = f5;
                    c[5] = f3;
                    c[6] = f4 + floatValue;
                    c[7] = f5;
                    c[10] = f3;
                    c[11] = f4;
                    c[12] = f5 + floatValue;
                    ?? abstractC3043bL = new AbstractC3043bL(new ColorMatrixColorFilter(c));
                    abstractC3043bL.b = c;
                    InterfaceC2712a10.s(interfaceC2712a10, c4109fb, 0L, a, 0L, a2, 0.0f, abstractC3043bL, 0, 864);
                    AbstractC5894mj.r(F, C);
                    if (floatValue < 1.0f) {
                        InterfaceC2712a10.v0(interfaceC2712a10, ZK.b(0.9f, AbstractC6519pD2.b), HO2.a(0.0f, e), HO2.a(C5716m02.d(interfaceC2712a10.d()), e), 3.0f, 0, null, 496);
                    }
                    return C0589Fq2.a;
                } catch (Throwable th2) {
                    AbstractC5894mj.r(F, C);
                    throw th2;
                }
            case 16:
                C6273oE2 c6273oE2 = (C6273oE2) this.P;
                int i12 = c6273oE2.t;
                View view = (View) this.Q;
                if (i12 == 0) {
                    Field field = AbstractC3941ev2.a;
                    RunnableC0199Bx0 runnableC0199Bx0 = c6273oE2.u;
                    AbstractC2372Wu2.u(view, runnableC0199Bx0);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(runnableC0199Bx0);
                    AbstractC3941ev2.f(view, runnableC0199Bx0);
                }
                c6273oE2.t++;
                return new C0002Aa(13, c6273oE2, view);
            default:
                R9 r9 = (R9) obj;
                AF2 af2 = (AF2) this.P;
                if (!af2.P) {
                    BI0 f6 = r9.a.f();
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.Q;
                    af2.R = interfaceC0959Jf0;
                    if (af2.Q == null) {
                        af2.Q = f6;
                        f6.a(af2);
                    } else if (f6.d.a(EnumC6037nI0.P)) {
                        af2.O.b(new C5802mM(new C9026zF2(af2, interfaceC0959Jf0, i6), true, -2000640158));
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6401ok2(MediaPlayer[] mediaPlayerArr, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(1);
        this.O = 9;
        this.Q = mediaPlayerArr;
        this.P = interfaceC1367Nd1;
    }
}

package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: ih1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4887ih1 {
    public static final List b = TK.m("com.coloros.note", "com.nearme.note", "com.oneplus.note", "net.oneplus.note", "com.miui.notes", "com.samsung.android.app.notes", "com.vivo.notes", "com.android.notes", "com.huawei.notepad", "com.transsion.notebook", "com.google.android.keep");
    public static final List c = TK.m("new note", "add note", "create note", "new text note", "compose note", "note_add", "add_note", "new_note", "create_note", "fab_add", "add_fab", "नया नोट", "नोट जोड़", "नोट बनाएं");
    public static final List d = TK.m("add", "new", "create", "compose", "+", "नया", "जोड़ें");
    public static final List e = TK.m("search", "khoj", "find", "query", "खोज");
    public final Context a;

    public C4887ih1(Context context) {
        this.a = context;
    }

    public static void c(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", i);
            bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", i);
            accessibilityNodeInfo.performAction(131072, bundle);
            accessibilityNodeInfo.performAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN.getId());
        } catch (Throwable unused) {
        }
    }

    public static final void d(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
            sb.setLength(0);
        }
    }

    public static AccessibilityNodeInfo f(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object obj;
        Object obj2 = null;
        if (!TX2.b(mayaAccessibilityService.J(), str)) {
            return null;
        }
        ArrayList i = mayaAccessibilityService.i(C0644Ge1.e0);
        ArrayList arrayList = new ArrayList();
        Iterator it = i.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C1937Sq K = mayaAccessibilityService.K();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next2;
            String u = MayaAccessibilityService.u(accessibilityNodeInfo);
            if (u == null) {
                u = "";
            }
            String lowerCase = AbstractC3830eU.j(u, " ", MayaAccessibilityService.A(accessibilityNodeInfo)).toLowerCase(Locale.ROOT);
            List list = e;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (AbstractC1564Pa2.x(lowerCase, (String) it3.next(), false)) {
                        break;
                    }
                }
            }
            arrayList2.add(next2);
        }
        Iterator it4 = arrayList2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj = null;
                break;
            }
            obj = it4.next();
            if (((AccessibilityNodeInfo) obj).isMultiLine()) {
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo2 != null) {
            return accessibilityNodeInfo2;
        }
        Iterator it5 = arrayList2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next3 = it5.next();
            if (MayaAccessibilityService.e((AccessibilityNodeInfo) next3) != null && r2.f() >= K.f() * 0.12d) {
                obj2 = next3;
                break;
            }
        }
        return (AccessibilityNodeInfo) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MayaAccessibilityService mayaAccessibilityService, String str, CS cs) {
        C3133bh1 c3133bh1;
        int i;
        boolean b2;
        if (cs instanceof C3133bh1) {
            c3133bh1 = (C3133bh1) cs;
            int i2 = c3133bh1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3133bh1.T = i2 - Integer.MIN_VALUE;
                Object obj = c3133bh1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3133bh1.T;
                if (i != 0) {
                    LX2.c(obj);
                    C8095vX c8095vX = new C8095vX(mayaAccessibilityService, str, 1);
                    c3133bh1.T = 1;
                    obj = mayaAccessibilityService.a0(6000L, 150L, c8095vX, c3133bh1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        b2 = c3133bh1.Q;
                        LX2.c(obj);
                        return Boolean.valueOf(b2);
                    }
                    LX2.c(obj);
                }
                b2 = TX2.b(obj, Boolean.TRUE);
                if (b2) {
                    c3133bh1.Q = b2;
                    c3133bh1.T = 2;
                    if (AbstractC4040fJ2.d(400L, c3133bh1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return Boolean.valueOf(b2);
            }
        }
        c3133bh1 = new C3133bh1(this, cs);
        Object obj2 = c3133bh1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3133bh1.T;
        if (i != 0) {
        }
        b2 = TX2.b(obj2, Boolean.TRUE);
        if (b2) {
        }
        return Boolean.valueOf(b2);
    }

    public final C2419Xg1 b(String str, boolean z) {
        Object obj;
        Object obj2;
        C1727Qp1 c1727Qp1;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER"), 0);
        Iterator<T> it = queryIntentActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC2396Xa2.o(((ResolveInfo) obj).loadLabel(packageManager).toString(), str)) {
                break;
            }
        }
        ResolveInfo resolveInfo = (ResolveInfo) obj;
        if (resolveInfo == null) {
            Iterator<T> it2 = queryIntentActivities.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (AbstractC1564Pa2.x(((ResolveInfo) obj2).loadLabel(packageManager).toString(), str, true)) {
                    break;
                }
            }
            resolveInfo = (ResolveInfo) obj2;
            if (resolveInfo == null) {
                resolveInfo = (z && (c1727Qp1 = (C1727Qp1) SK.M(AbstractC8824yR2.k(str, queryIntentActivities, 0.65f, new C2893ak0(packageManager, 27)))) != null) ? (ResolveInfo) c1727Qp1.N : null;
            }
        }
        if (resolveInfo == null) {
            return null;
        }
        return new C2419Xg1(resolveInfo.activityInfo.packageName, resolveInfo.loadLabel(packageManager).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x004e -> B:11:0x0075). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0065 -> B:10:0x006d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(AccessibilityNodeInfo accessibilityNodeInfo, String str, CS cs) {
        C3383ch1 c3383ch1;
        C4887ih1 c4887ih1;
        int i;
        int i2;
        C4887ih1 c4887ih12;
        int i3;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C3383ch1 c3383ch12;
        String str2;
        if (cs instanceof C3383ch1) {
            c3383ch1 = (C3383ch1) cs;
            int i4 = c3383ch1.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3383ch1.X = i4 - Integer.MIN_VALUE;
                c4887ih1 = this;
                Object obj = c3383ch1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3383ch1.X;
                if (i != 0) {
                    LX2.c(obj);
                    i2 = 4;
                    c4887ih12 = c4887ih1;
                    i3 = 0;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    c3383ch12 = c3383ch1;
                    str2 = str;
                    if (i3 >= i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i5 = c3383ch1.U;
                    int i6 = c3383ch1.T;
                    String str3 = c3383ch1.S;
                    AccessibilityNodeInfo accessibilityNodeInfo3 = c3383ch1.R;
                    c4887ih12 = c3383ch1.Q;
                    LX2.c(obj);
                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                    int i7 = i5;
                    c3383ch12 = c3383ch1;
                    str2 = str3;
                    i2 = i6;
                    i3 = i7;
                    accessibilityNodeInfo2.refresh();
                    CharSequence text = accessibilityNodeInfo2.getText();
                    String obj2 = text == null ? text.toString() : null;
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    if (obj2.length() < str2.length() * 0.9d && TX2.b(AbstractC1564Pa2.s0(AbstractC1564Pa2.q0(60, obj2)).toString(), AbstractC1564Pa2.s0(AbstractC1564Pa2.q0(60, str2)).toString())) {
                        return Boolean.TRUE;
                    }
                    i3++;
                    if (i3 >= i2) {
                        return Boolean.FALSE;
                    }
                    if (i3 > 0) {
                        c3383ch12.Q = c4887ih12;
                        c3383ch12.R = accessibilityNodeInfo2;
                        c3383ch12.S = str2;
                        c3383ch12.T = i2;
                        c3383ch12.U = i3;
                        c3383ch12.X = 1;
                        if (AbstractC4040fJ2.d(250L, c3383ch12) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        accessibilityNodeInfo3 = accessibilityNodeInfo2;
                        int i8 = i2;
                        str3 = str2;
                        c3383ch1 = c3383ch12;
                        i5 = i3;
                        i6 = i8;
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        int i72 = i5;
                        c3383ch12 = c3383ch1;
                        str2 = str3;
                        i2 = i6;
                        i3 = i72;
                    }
                    accessibilityNodeInfo2.refresh();
                    CharSequence text2 = accessibilityNodeInfo2.getText();
                    if (text2 == null) {
                    }
                    if (obj2 == null) {
                    }
                    if (obj2.length() < str2.length() * 0.9d) {
                    }
                    i3++;
                    if (i3 >= i2) {
                    }
                }
            }
        }
        c4887ih1 = this;
        c3383ch1 = new C3383ch1(c4887ih1, cs);
        Object obj3 = c3383ch1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3383ch1.X;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0200 A[PHI: r0
      0x0200: PHI (r0v32 java.lang.Object) = (r0v30 java.lang.Object), (r0v1 java.lang.Object) binds: [B:22:0x01fd, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(MayaAccessibilityService mayaAccessibilityService, C2419Xg1 c2419Xg1, CS cs) {
        C3634dh1 c3634dh1;
        Object obj;
        int i;
        Object rk1;
        C4887ih1 c4887ih1;
        Object obj2;
        Object obj3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String obj4;
        String obj5;
        MayaAccessibilityService mayaAccessibilityService2;
        C2419Xg1 c2419Xg12;
        CharSequence text;
        MayaAccessibilityService mayaAccessibilityService3 = mayaAccessibilityService;
        C2419Xg1 c2419Xg13 = c2419Xg1;
        if (cs instanceof C3634dh1) {
            c3634dh1 = (C3634dh1) cs;
            int i2 = c3634dh1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3634dh1.V = i2 - Integer.MIN_VALUE;
                C3634dh1 c3634dh12 = c3634dh1;
                obj = c3634dh12.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3634dh12.V;
                if (i != 0) {
                    LX2.c(obj);
                    Context context = this.a;
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(c2419Xg13.a);
                    if (launchIntentForPackage == null) {
                        return null;
                    }
                    launchIntentForPackage.addFlags(268435456);
                    try {
                        context.startActivity(launchIntentForPackage);
                        rk1 = C0589Fq2.a;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (SK1.a(rk1) != null) {
                        return null;
                    }
                    c3634dh12.Q = this;
                    c3634dh12.R = mayaAccessibilityService3;
                    c3634dh12.S = c2419Xg13;
                    c3634dh12.V = 1;
                    obj = a(mayaAccessibilityService3, c2419Xg13.a, c3634dh12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4887ih1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2419Xg12 = c3634dh12.S;
                        mayaAccessibilityService2 = c3634dh12.R;
                        c4887ih1 = c3634dh12.Q;
                        LX2.c(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            W5.c("NOTES new-note tap unconfirmed — looking for the editor anyway");
                        }
                        GR0 gr0 = new GR0((Object) c4887ih1, (Object) mayaAccessibilityService2, (Object) c2419Xg12, 10);
                        c3634dh12.Q = null;
                        c3634dh12.R = null;
                        c3634dh12.S = null;
                        c3634dh12.V = 3;
                        obj = mayaAccessibilityService2.a0(5000L, 250L, gr0, c3634dh12);
                        return obj != enumC7579tT ? enumC7579tT : obj;
                    }
                    C2419Xg1 c2419Xg14 = c3634dh12.S;
                    MayaAccessibilityService mayaAccessibilityService4 = c3634dh12.R;
                    c4887ih1 = c3634dh12.Q;
                    LX2.c(obj);
                    c2419Xg13 = c2419Xg14;
                    mayaAccessibilityService3 = mayaAccessibilityService4;
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                String str = c2419Xg13.a;
                c4887ih1.getClass();
                AccessibilityNodeInfo f = f(mayaAccessibilityService3, str);
                if (f == null || ((text = f.getText()) != null && !AbstractC2396Xa2.p(text))) {
                    f = null;
                }
                if (f != null) {
                    return f;
                }
                ArrayList b2 = mayaAccessibilityService3.b();
                ArrayList arrayList = new ArrayList();
                Iterator it = b2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C2177Uy c2177Uy = ((C4831iT0) next).b;
                    if (c2177Uy.f && c2177Uy.h) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                loop1: while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    C2177Uy c2177Uy2 = ((C4831iT0) obj2).b;
                    String str2 = c2177Uy2.b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = c2177Uy2.c;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = c2177Uy2.d;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String lowerCase = AbstractC3830eU.l(str2, " ", str3, " ", str4).toLowerCase(Locale.ROOT);
                    List list = c;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            if (AbstractC1564Pa2.x(lowerCase, (String) it3.next(), false)) {
                                break loop1;
                            }
                        }
                    }
                }
                C4831iT0 c4831iT0 = (C4831iT0) obj2;
                if (c4831iT0 != null) {
                    accessibilityNodeInfo = c4831iT0.a;
                } else {
                    Iterator it4 = arrayList.iterator();
                    loop3: while (true) {
                        if (!it4.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        obj3 = it4.next();
                        C4831iT0 c4831iT02 = (C4831iT0) obj3;
                        String str5 = c4831iT02.b.b;
                        String lowerCase2 = (str5 == null || (obj5 = AbstractC1564Pa2.s0(str5).toString()) == null) ? null : obj5.toLowerCase(Locale.ROOT);
                        if (lowerCase2 == null) {
                            lowerCase2 = "";
                        }
                        String str6 = c4831iT02.b.c;
                        String lowerCase3 = (str6 == null || (obj4 = AbstractC1564Pa2.s0(str6).toString()) == null) ? null : obj4.toLowerCase(Locale.ROOT);
                        if (lowerCase3 == null) {
                            lowerCase3 = "";
                        }
                        List<String> list2 = d;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            for (String str7 : list2) {
                                if (TX2.b(str7, lowerCase2) || TX2.b(str7, lowerCase3)) {
                                    break loop3;
                                }
                            }
                        }
                    }
                    C4831iT0 c4831iT03 = (C4831iT0) obj3;
                    accessibilityNodeInfo = c4831iT03 != null ? c4831iT03.a : null;
                }
                if (accessibilityNodeInfo == null) {
                    return null;
                }
                c3634dh12.Q = c4887ih1;
                c3634dh12.R = mayaAccessibilityService3;
                c3634dh12.S = c2419Xg13;
                c3634dh12.V = 2;
                obj = mayaAccessibilityService3.U(accessibilityNodeInfo, 900L, c3634dh12);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                C2419Xg1 c2419Xg15 = c2419Xg13;
                mayaAccessibilityService2 = mayaAccessibilityService3;
                c2419Xg12 = c2419Xg15;
                if (!((Boolean) obj).booleanValue()) {
                }
                GR0 gr02 = new GR0((Object) c4887ih1, (Object) mayaAccessibilityService2, (Object) c2419Xg12, 10);
                c3634dh12.Q = null;
                c3634dh12.R = null;
                c3634dh12.S = null;
                c3634dh12.V = 3;
                obj = mayaAccessibilityService2.a0(5000L, 250L, gr02, c3634dh12);
                if (obj != enumC7579tT) {
                }
            }
        }
        c3634dh1 = new C3634dh1(this, cs);
        C3634dh1 c3634dh122 = c3634dh1;
        obj = c3634dh122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3634dh122.V;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(MayaAccessibilityService mayaAccessibilityService, C2419Xg1 c2419Xg1, String str, CS cs) {
        C3884eh1 c3884eh1;
        Object obj;
        int i;
        Object rk1;
        C4887ih1 c4887ih1;
        MayaAccessibilityService mayaAccessibilityService2;
        C2419Xg1 c2419Xg12;
        String str2;
        if (cs instanceof C3884eh1) {
            c3884eh1 = (C3884eh1) cs;
            int i2 = c3884eh1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3884eh1.W = i2 - Integer.MIN_VALUE;
                C3884eh1 c3884eh12 = c3884eh1;
                obj = c3884eh12.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3884eh12.W;
                if (i != 0) {
                    LX2.c(obj);
                    Intent addFlags = new Intent("android.intent.action.SEND").setType("text/plain").setPackage(c2419Xg1.a).putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.TITLE", str).putExtra("android.intent.extra.TEXT", str).addFlags(268435456);
                    Context context = this.a;
                    if (addFlags.resolveActivity(context.getPackageManager()) == null) {
                        return null;
                    }
                    try {
                        context.startActivity(addFlags);
                        rk1 = C0589Fq2.a;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (SK1.a(rk1) != null) {
                        return null;
                    }
                    c3884eh12.Q = this;
                    c3884eh12.R = mayaAccessibilityService;
                    c3884eh12.S = c2419Xg1;
                    c3884eh12.T = str;
                    c3884eh12.W = 1;
                    obj = a(mayaAccessibilityService, c2419Xg1.a, c3884eh12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4887ih1 = this;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    c2419Xg12 = c2419Xg1;
                    str2 = str;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str3 = c3884eh12.T;
                    C2419Xg1 c2419Xg13 = c3884eh12.S;
                    MayaAccessibilityService mayaAccessibilityService3 = c3884eh12.R;
                    C4887ih1 c4887ih12 = c3884eh12.Q;
                    LX2.c(obj);
                    str2 = str3;
                    c2419Xg12 = c2419Xg13;
                    c4887ih1 = c4887ih12;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                C6614pb1 c6614pb1 = new C6614pb1(c4887ih1, mayaAccessibilityService2, c2419Xg12, str2, 1);
                c3884eh12.Q = null;
                c3884eh12.R = null;
                c3884eh12.S = null;
                c3884eh12.T = null;
                c3884eh12.W = 2;
                obj = mayaAccessibilityService2.a0(5000L, 250L, c6614pb1, c3884eh12);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c3884eh1 = new C3884eh1(this, cs);
        C3884eh1 c3884eh122 = c3884eh1;
        obj = c3884eh122.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3884eh122.W;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x022b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(MayaAccessibilityService mayaAccessibilityService, C2419Xg1 c2419Xg1, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, CS cs) {
        C4135fh1 c4135fh1;
        C4887ih1 c4887ih1;
        EnumC7579tT enumC7579tT;
        int i;
        StringBuilder sb;
        C2419Xg1 c2419Xg12;
        Iterator it;
        String str3;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C4887ih1 c4887ih12;
        MayaAccessibilityService mayaAccessibilityService2;
        int i2;
        C2419Xg1 c2419Xg13;
        String str4;
        Object e2;
        MayaAccessibilityService mayaAccessibilityService3;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        C2419Xg1 c2419Xg14;
        String str5;
        if (cs instanceof C4135fh1) {
            c4135fh1 = (C4135fh1) cs;
            int i3 = c4135fh1.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4135fh1.Z = i3 - Integer.MIN_VALUE;
                c4887ih1 = this;
                Object obj = c4135fh1.X;
                enumC7579tT = EnumC7579tT.N;
                i = c4135fh1.Z;
                if (i != 0) {
                    LX2.c(obj);
                    CharSequence text = accessibilityNodeInfo.getText();
                    String obj2 = text != null ? text.toString() : null;
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    String obj3 = AbstractC1564Pa2.u0(obj2).toString();
                    String j = AbstractC2396Xa2.p(obj3) ? AbstractC5894mj.j(str, "\n\n") : obj3.concat("\n\n");
                    String j2 = AbstractC5894mj.j(j, str2);
                    sb = new StringBuilder(j);
                    String sb2 = sb.toString();
                    mayaAccessibilityService.getClass();
                    if (!MayaAccessibilityService.Q(accessibilityNodeInfo, sb2)) {
                        return new C2523Yg1(AbstractC5894mj.j(c2419Xg1.b, " ne likhne hi nahi diya (field ne text reject kar diya)."));
                    }
                    c2419Xg12 = c2419Xg1;
                    c(accessibilityNodeInfo, sb.length());
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb3 = new StringBuilder();
                    for (String str6 : AbstractC1564Pa2.d0(str2, new char[]{'\n'}, 0, 6)) {
                        while (true) {
                            if (str6.length() <= 160) {
                                break;
                            }
                            int P = AbstractC1564Pa2.P(str6, '.', 160, 4);
                            if (P > 80) {
                                i2 = P + 1;
                            } else {
                                int P2 = AbstractC1564Pa2.P(str6, ' ', 160, 4);
                                i2 = P2 > 0 ? P2 + 1 : 160;
                            }
                            sb3.append(AbstractC1564Pa2.p0(i2, str6));
                            d(sb3, arrayList);
                            str6 = str6.substring(i2);
                        }
                        sb3.append(str6);
                        sb3.append('\n');
                        if (sb3.length() >= 40) {
                            d(sb3, arrayList);
                        }
                    }
                    d(sb3, arrayList);
                    it = arrayList.iterator();
                    str3 = j2;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    c4887ih12 = c4887ih1;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                } else {
                    if (i == 1) {
                        str4 = (String) c4135fh1.R;
                        c2419Xg13 = (C2419Xg1) c4135fh1.Q;
                        LX2.c(obj);
                        return !((Boolean) obj).booleanValue() ? new C2627Zg1(c2419Xg13.b, str4.length(), false) : new C2523Yg1(AbstractC5894mj.j(c2419Xg13.b, " me script poori nahi likhi ja saki."));
                    }
                    if (i == 2) {
                        Iterator it2 = c4135fh1.W;
                        StringBuilder sb4 = c4135fh1.V;
                        AccessibilityNodeInfo accessibilityNodeInfo4 = c4135fh1.U;
                        str3 = (String) c4135fh1.T;
                        C2419Xg1 c2419Xg15 = (C2419Xg1) c4135fh1.S;
                        MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c4135fh1.R;
                        C4887ih1 c4887ih13 = (C4887ih1) c4135fh1.Q;
                        LX2.c(obj);
                        c2419Xg12 = c2419Xg15;
                        it = it2;
                        mayaAccessibilityService2 = mayaAccessibilityService4;
                        sb = sb4;
                        accessibilityNodeInfo2 = accessibilityNodeInfo4;
                        c4887ih12 = c4887ih13;
                    } else {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str5 = (String) c4135fh1.R;
                            c2419Xg14 = (C2419Xg1) c4135fh1.Q;
                            LX2.c(obj);
                            return !((Boolean) obj).booleanValue() ? new C2627Zg1(c2419Xg14.b, str5.length(), true) : new C2523Yg1(AbstractC5894mj.j(c2419Xg14.b, " me script likhi to gayi par poori tarah tik nahi paayi — note kholke ek baar check kar lena."));
                        }
                        accessibilityNodeInfo3 = (AccessibilityNodeInfo) c4135fh1.T;
                        String str7 = (String) c4135fh1.S;
                        C2419Xg1 c2419Xg16 = (C2419Xg1) c4135fh1.R;
                        mayaAccessibilityService3 = (MayaAccessibilityService) c4135fh1.Q;
                        LX2.c(obj);
                        str3 = str7;
                        c2419Xg14 = c2419Xg16;
                        if (!((Boolean) obj).booleanValue()) {
                            return new C2627Zg1(c2419Xg14.b, str3.length(), true);
                        }
                        W5.c("NOTES field drifted after typing — re-asserting once");
                        c4135fh1.Q = c2419Xg14;
                        c4135fh1.R = str3;
                        c4135fh1.S = null;
                        c4135fh1.T = null;
                        c4135fh1.Z = 4;
                        obj = mayaAccessibilityService3.R(accessibilityNodeInfo3, str3, c4135fh1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str5 = str3;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                }
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    String sb5 = sb.toString();
                    mayaAccessibilityService2.getClass();
                    if (!MayaAccessibilityService.Q(accessibilityNodeInfo2, sb5)) {
                        String str8 = c2419Xg12.a;
                        c4887ih12.getClass();
                        AccessibilityNodeInfo f = f(mayaAccessibilityService2, str8);
                        if (f == null || !MayaAccessibilityService.Q(f, sb.toString())) {
                            File file = W5.a;
                            AbstractC8195vw.u("NOTES incremental set refused at ", sb.length(), " chars — pasting the rest");
                            if (f != null) {
                                accessibilityNodeInfo2 = f;
                            }
                            c4135fh1.Q = c2419Xg12;
                            c4135fh1.R = str3;
                            c4135fh1.S = null;
                            c4135fh1.T = null;
                            c4135fh1.U = null;
                            c4135fh1.V = null;
                            c4135fh1.W = null;
                            c4135fh1.Z = 1;
                            Object R = mayaAccessibilityService2.R(accessibilityNodeInfo2, str3, c4135fh1);
                            if (R == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c2419Xg13 = c2419Xg12;
                            obj = R;
                            str4 = str3;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        } else {
                            accessibilityNodeInfo2 = f;
                        }
                    }
                    int length = sb.length();
                    c4887ih12.getClass();
                    c(accessibilityNodeInfo2, length);
                    c4135fh1.Q = c4887ih12;
                    c4135fh1.R = mayaAccessibilityService2;
                    c4135fh1.S = c2419Xg12;
                    c4135fh1.T = str3;
                    c4135fh1.U = accessibilityNodeInfo2;
                    c4135fh1.V = sb;
                    c4135fh1.W = it;
                    c4135fh1.Z = 2;
                    if (AbstractC4040fJ2.d(180L, c4135fh1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                c4135fh1.Q = mayaAccessibilityService2;
                c4135fh1.R = c2419Xg12;
                c4135fh1.S = str3;
                c4135fh1.T = accessibilityNodeInfo2;
                c4135fh1.U = null;
                c4135fh1.V = null;
                c4135fh1.W = null;
                c4135fh1.Z = 3;
                e2 = c4887ih12.e(accessibilityNodeInfo2, str3, c4135fh1);
                if (e2 != enumC7579tT) {
                    return enumC7579tT;
                }
                mayaAccessibilityService3 = mayaAccessibilityService2;
                accessibilityNodeInfo3 = accessibilityNodeInfo2;
                c2419Xg14 = c2419Xg12;
                obj = e2;
                if (!((Boolean) obj).booleanValue()) {
                }
            }
        }
        c4887ih1 = this;
        c4135fh1 = new C4135fh1(c4887ih1, cs);
        Object obj4 = c4135fh1.X;
        enumC7579tT = EnumC7579tT.N;
        i = c4135fh1.Z;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        c4135fh1.Q = mayaAccessibilityService2;
        c4135fh1.R = c2419Xg12;
        c4135fh1.S = str3;
        c4135fh1.T = accessibilityNodeInfo2;
        c4135fh1.U = null;
        c4135fh1.V = null;
        c4135fh1.W = null;
        c4135fh1.Z = 3;
        e2 = c4887ih12.e(accessibilityNodeInfo2, str3, c4135fh1);
        if (e2 != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, String str2, String str3, CS cs) {
        C4386gh1 c4386gh1;
        int i;
        Object a;
        C4887ih1 c4887ih1;
        String str4;
        String str5;
        String str6;
        MayaAccessibilityService mayaAccessibilityService;
        MayaAccessibilityService mayaAccessibilityService2;
        String str7;
        String str8;
        String str9;
        C2419Xg1 c2419Xg1;
        String str10;
        String str11;
        C4887ih1 c4887ih12;
        C2419Xg1 c2419Xg12;
        MayaAccessibilityService mayaAccessibilityService3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        MayaAccessibilityService mayaAccessibilityService4;
        C2419Xg1 c2419Xg13;
        C4887ih1 c4887ih13;
        String str12;
        String str13;
        String str14;
        C4887ih1 c4887ih14;
        Object rk1;
        boolean z;
        if (cs instanceof C4386gh1) {
            c4386gh1 = (C4386gh1) cs;
            int i2 = c4386gh1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4386gh1.X = i2 - Integer.MIN_VALUE;
                C4386gh1 c4386gh12 = c4386gh1;
                Object obj = c4386gh12.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4386gh12.X;
                if (i != 0) {
                    LX2.c(obj);
                    if (!WZ2.a(this.a)) {
                        return new C2523Yg1("phone abhi lock/off hai. Lock screen pe likhna matlab kahin nahi likhna, isliye maine rok diya.");
                    }
                    C3707e c3707e = C3707e.a;
                    c4386gh12.Q = this;
                    c4386gh12.R = str;
                    c4386gh12.S = str2;
                    c4386gh12.T = str3;
                    c4386gh12.X = 1;
                    a = C3707e.a.a(2500L, c4386gh12);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4887ih1 = this;
                    str4 = str;
                    obj = a;
                    str5 = str2;
                    str6 = str3;
                } else if (i == 1) {
                    str6 = (String) c4386gh12.T;
                    str5 = c4386gh12.S;
                    str4 = c4386gh12.R;
                    C4887ih1 c4887ih15 = c4386gh12.Q;
                    LX2.c(obj);
                    c4887ih1 = c4887ih15;
                } else if (i == 2) {
                    mayaAccessibilityService2 = (MayaAccessibilityService) c4386gh12.U;
                    str9 = (String) c4386gh12.T;
                    str8 = c4386gh12.S;
                    str7 = c4386gh12.R;
                    c4887ih1 = c4386gh12.Q;
                    LX2.c(obj);
                    c2419Xg1 = (C2419Xg1) obj;
                    if (c2419Xg1 != null) {
                        return new C2523Yg1(AbstractC1815Rl1.g("is phone pe koi notes app nahi mili", (str9 == null || AbstractC2396Xa2.p(str9)) ? "" : AbstractC1815Rl1.g(" ('", str9, "' naam ki bhi nahi)"), "."));
                    }
                    AbstractC3562dP1.b();
                    c4386gh12.Q = c4887ih1;
                    c4386gh12.R = str7;
                    c4386gh12.S = str8;
                    c4386gh12.T = mayaAccessibilityService2;
                    c4386gh12.U = c2419Xg1;
                    c4386gh12.X = 3;
                    Object g = c4887ih1.g(mayaAccessibilityService2, c2419Xg1, c4386gh12);
                    if (g == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str10 = str8;
                    str11 = str7;
                    c4887ih12 = c4887ih1;
                    MayaAccessibilityService mayaAccessibilityService5 = mayaAccessibilityService2;
                    c2419Xg12 = c2419Xg1;
                    obj = g;
                    mayaAccessibilityService3 = mayaAccessibilityService5;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    if (accessibilityNodeInfo != null) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2419Xg12 = (C2419Xg1) c4386gh12.U;
                        mayaAccessibilityService4 = (MayaAccessibilityService) c4386gh12.T;
                        str14 = c4386gh12.S;
                        str13 = c4386gh12.R;
                        c4887ih14 = c4386gh12.Q;
                        LX2.c(obj);
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        String str15 = str14;
                        c2419Xg13 = c2419Xg12;
                        c4887ih13 = c4887ih14;
                        str12 = str15;
                        if (accessibilityNodeInfo != null) {
                            c4386gh12.Q = null;
                            c4386gh12.R = null;
                            c4386gh12.S = null;
                            c4386gh12.T = null;
                            c4386gh12.U = null;
                            c4386gh12.X = 5;
                            obj = c4887ih13.i(mayaAccessibilityService4, c2419Xg13, accessibilityNodeInfo, str13, str12, c4386gh12);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        File file = W5.a;
                        W5.c("NOTES no editor in " + c2419Xg13.a + " — sharing the whole script instead");
                        c4887ih13.getClass();
                        Intent addFlags = new Intent("android.intent.action.SEND").setType("text/plain").setPackage(c2419Xg13.a).putExtra("android.intent.extra.SUBJECT", str13).putExtra("android.intent.extra.TITLE", str13).putExtra("android.intent.extra.TEXT", str13 + "\n\n" + str12).addFlags(268435456);
                        Context context = c4887ih13.a;
                        if (addFlags.resolveActivity(context.getPackageManager()) == null) {
                            z = false;
                        } else {
                            try {
                                context.startActivity(addFlags);
                                rk1 = C0589Fq2.a;
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            z = !(rk1 instanceof RK1);
                        }
                        String str16 = c2419Xg13.b;
                        if (z) {
                            return new C2627Zg1(str16, str12.length() + str13.length() + 2, false);
                        }
                        return new C2523Yg1(AbstractC5894mj.j(str16, " me naya note khul hi nahi paaya. Ek baar khud note app khol ke bolo, main tab likh dungi."));
                    }
                    c2419Xg12 = (C2419Xg1) c4386gh12.U;
                    mayaAccessibilityService3 = (MayaAccessibilityService) c4386gh12.T;
                    str10 = c4386gh12.S;
                    str11 = c4386gh12.R;
                    c4887ih12 = c4386gh12.Q;
                    LX2.c(obj);
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    if (accessibilityNodeInfo != null) {
                        c4386gh12.Q = c4887ih12;
                        c4386gh12.R = str11;
                        c4386gh12.S = str10;
                        c4386gh12.T = mayaAccessibilityService3;
                        c4386gh12.U = c2419Xg12;
                        c4386gh12.X = 4;
                        obj = c4887ih12.h(mayaAccessibilityService3, c2419Xg12, str11, c4386gh12);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        str14 = str10;
                        str13 = str11;
                        c4887ih14 = c4887ih12;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        String str152 = str14;
                        c2419Xg13 = c2419Xg12;
                        c4887ih13 = c4887ih14;
                        str12 = str152;
                        if (accessibilityNodeInfo != null) {
                        }
                    } else {
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        c2419Xg13 = c2419Xg12;
                        c4887ih13 = c4887ih12;
                        String str17 = str11;
                        str12 = str10;
                        str13 = str17;
                        if (accessibilityNodeInfo != null) {
                        }
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    return new C2523Yg1(C3707e.f());
                }
                LV lv = AbstractC7349sY.b;
                C4637hh1 c4637hh1 = new C4637hh1(c4887ih1, str6, null);
                c4386gh12.Q = c4887ih1;
                c4386gh12.R = str4;
                c4386gh12.S = str5;
                c4386gh12.T = str6;
                c4386gh12.U = mayaAccessibilityService;
                c4386gh12.X = 2;
                Object h = KX2.h(lv, c4637hh1, c4386gh12);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                String str18 = str6;
                mayaAccessibilityService2 = mayaAccessibilityService;
                obj = h;
                str7 = str4;
                str8 = str5;
                str9 = str18;
                c2419Xg1 = (C2419Xg1) obj;
                if (c2419Xg1 != null) {
                }
            }
        }
        c4386gh1 = new C4386gh1(this, cs);
        C4386gh1 c4386gh122 = c4386gh1;
        Object obj2 = c4386gh122.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4386gh122.X;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }
}

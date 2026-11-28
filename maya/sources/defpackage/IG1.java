package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class IG1 {
    public static volatile IG1 i;
    public static final Object j = new Object();
    public static final List k = TK.m("Start over", "Discard", "Discard reel", "Discard video");
    public final Context a;
    public final List b;
    public final C7029rG1 c;
    public final ArrayList d;
    public final E62 e;
    public final LinkedHashMap f;
    public EnumC7197rw1 g;
    public final HashSet h;

    public IG1(Context context, List list, C7029rG1 c7029rG1) {
        this.a = context;
        this.b = list;
        this.c = c7029rG1;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YK.w(AbstractC4590hV2.g((EnumC7197rw1) it.next()), arrayList);
        }
        this.d = arrayList;
        this.e = new E62(context);
        this.f = new LinkedHashMap();
        this.h = new HashSet();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0021. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(IG1 ig1, C4780iG1 c4780iG1, String str, CS cs) {
        C9029zG1 c9029zG1;
        CancellationException cancellationException;
        C4278gG1 c4278gG1;
        IG1 ig12;
        Object m;
        Object o;
        Object f;
        Object t;
        Object g;
        AbstractC4861ia2 abstractC4861ia2;
        ig1.getClass();
        try {
            if (cs instanceof C9029zG1) {
                c9029zG1 = (C9029zG1) cs;
                int i2 = c9029zG1.V;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c9029zG1.V = i2 - Integer.MIN_VALUE;
                    Object obj = c9029zG1.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    switch (c9029zG1.V) {
                        case 0:
                            LX2.c(obj);
                            if (i != ig1) {
                                return new C4359ga2("This reel job is no longer current.");
                            }
                            C4278gG1 c4278gG12 = C4278gG1.h;
                            c4278gG1 = AbstractC4088fV2.d(c4780iG1.a);
                            if (ig1.f.containsKey(c4780iG1.a)) {
                                return c4780iG1.b == 5 ? ig1.h(c4780iG1.a) : new C4108fa2(AbstractC5894mj.j(c4780iG1.a.O, ": skipped — this app's reel already has its result."));
                            }
                            try {
                                int C = AbstractC8195vw.C(c4780iG1.b);
                                if (C == 0) {
                                    c9029zG1.Q = ig1;
                                    c9029zG1.R = c4780iG1;
                                    c9029zG1.S = c4278gG1;
                                    c9029zG1.V = 1;
                                    m = ig1.m(c4278gG1, c9029zG1);
                                    if (m == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    abstractC4861ia2 = (AbstractC4861ia2) m;
                                    return abstractC4861ia2;
                                }
                                if (C == 1) {
                                    c9029zG1.Q = ig1;
                                    c9029zG1.R = c4780iG1;
                                    c9029zG1.S = c4278gG1;
                                    c9029zG1.V = 2;
                                    o = ig1.o(c4278gG1, c9029zG1);
                                    if (o == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    abstractC4861ia2 = (AbstractC4861ia2) o;
                                    return abstractC4861ia2;
                                }
                                if (C == 2) {
                                    c9029zG1.Q = ig1;
                                    c9029zG1.R = c4780iG1;
                                    c9029zG1.S = c4278gG1;
                                    c9029zG1.V = 3;
                                    f = ig1.f(c4278gG1, str, c9029zG1);
                                    if (f == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    abstractC4861ia2 = (AbstractC4861ia2) f;
                                    return abstractC4861ia2;
                                }
                                if (C == 3) {
                                    c9029zG1.Q = ig1;
                                    c9029zG1.R = c4780iG1;
                                    c9029zG1.S = c4278gG1;
                                    c9029zG1.V = 4;
                                    t = ig1.t(c4278gG1, c9029zG1);
                                    if (t == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    abstractC4861ia2 = (AbstractC4861ia2) t;
                                    return abstractC4861ia2;
                                }
                                if (C != 4) {
                                    throw new RuntimeException();
                                }
                                c9029zG1.Q = ig1;
                                c9029zG1.R = c4780iG1;
                                c9029zG1.S = c4278gG1;
                                c9029zG1.V = 5;
                                g = ig1.g(c4278gG1, c9029zG1);
                                if (g == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                abstractC4861ia2 = (AbstractC4861ia2) g;
                                return abstractC4861ia2;
                            } catch (CancellationException e) {
                                cancellationException = e;
                                ig12 = ig1;
                                CancellationException cancellationException2 = cancellationException;
                                EnumC7197rw1 enumC7197rw1 = ig12.g;
                                EnumC7197rw1 enumC7197rw12 = c4780iG1.a;
                                if (enumC7197rw1 != enumC7197rw12 || ig12.h.contains(enumC7197rw12)) {
                                    throw cancellationException2;
                                }
                                C0652Gg1 c0652Gg1 = C0652Gg1.O;
                                AG1 ag1 = new AG1(ig12, c4278gG1, null);
                                c9029zG1.Q = cancellationException2;
                                c9029zG1.R = null;
                                c9029zG1.S = null;
                                c9029zG1.V = 6;
                                if (KX2.h(c0652Gg1, ag1, c9029zG1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                throw cancellationException2;
                            }
                        case 1:
                            C4278gG1 c4278gG13 = c9029zG1.S;
                            C4780iG1 c4780iG12 = c9029zG1.R;
                            LX2.c(obj);
                            m = obj;
                            abstractC4861ia2 = (AbstractC4861ia2) m;
                            return abstractC4861ia2;
                        case 2:
                            C4278gG1 c4278gG14 = c9029zG1.S;
                            C4780iG1 c4780iG13 = c9029zG1.R;
                            LX2.c(obj);
                            o = obj;
                            abstractC4861ia2 = (AbstractC4861ia2) o;
                            return abstractC4861ia2;
                        case 3:
                            C4278gG1 c4278gG15 = c9029zG1.S;
                            C4780iG1 c4780iG14 = c9029zG1.R;
                            LX2.c(obj);
                            f = obj;
                            abstractC4861ia2 = (AbstractC4861ia2) f;
                            return abstractC4861ia2;
                        case 4:
                            C4278gG1 c4278gG16 = c9029zG1.S;
                            C4780iG1 c4780iG15 = c9029zG1.R;
                            LX2.c(obj);
                            t = obj;
                            abstractC4861ia2 = (AbstractC4861ia2) t;
                            return abstractC4861ia2;
                        case 5:
                            C4278gG1 c4278gG17 = c9029zG1.S;
                            C4780iG1 c4780iG16 = c9029zG1.R;
                            LX2.c(obj);
                            g = obj;
                            abstractC4861ia2 = (AbstractC4861ia2) g;
                            return abstractC4861ia2;
                        case 6:
                            CancellationException cancellationException3 = (CancellationException) c9029zG1.Q;
                            LX2.c(obj);
                            throw cancellationException3;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (c9029zG1.V) {
            }
        } catch (CancellationException e2) {
            cancellationException = e2;
            c4278gG1 = ig1;
            ig12 = str;
        }
        c9029zG1 = new C9029zG1(ig1, cs);
        Object obj2 = c9029zG1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
    }

    public static AccessibilityNodeInfo i(MayaAccessibilityService mayaAccessibilityService, C4278gG1 c4278gG1, String str, String str2) {
        Object obj;
        Object obj2;
        String str3 = c4278gG1.a.a.N;
        if (str.length() > 0) {
            Iterator it = mayaAccessibilityService.n(str3 + ":id/" + str).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj2)) {
                    break;
                }
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
            if (accessibilityNodeInfo != null) {
                return accessibilityNodeInfo;
            }
        }
        if (str2.length() != 0) {
            List list = C5491l62.j;
            if (!CP0.b(str2)) {
                Iterator it2 = mayaAccessibilityService.z(str2).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    C4831iT0 c4831iT0 = (C4831iT0) obj;
                    if (mayaAccessibilityService.y(c4831iT0.a)) {
                        AccessibilityNodeInfo accessibilityNodeInfo2 = c4831iT0.a;
                        CharSequence packageName = accessibilityNodeInfo2.getPackageName();
                        if (TX2.b(packageName != null ? packageName.toString() : null, str3) && n(accessibilityNodeInfo2, str2)) {
                            break;
                        }
                    }
                }
                C4831iT0 c4831iT02 = (C4831iT0) obj;
                if (c4831iT02 != null) {
                    return c4831iT02.a;
                }
                return null;
            }
        }
        return null;
    }

    public static final Intent k(IG1 ig1) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(ig1.c.c);
        intent.putExtra("android.intent.extra.STREAM", ig1.c.a);
        intent.addFlags(268435457);
        return intent;
    }

    public static boolean n(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        String obj;
        String obj2;
        CharSequence text = accessibilityNodeInfo.getText();
        String str2 = null;
        if (!AbstractC2396Xa2.o((text == null || (obj2 = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj2).toString(), str)) {
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (contentDescription != null && (obj = contentDescription.toString()) != null) {
                str2 = AbstractC1564Pa2.s0(obj).toString();
            }
            if (!AbstractC2396Xa2.o(str2, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(MayaAccessibilityService mayaAccessibilityService, C4278gG1 c4278gG1) {
        return (i(mayaAccessibilityService, c4278gG1, c4278gG1.f, "") == null && i(mayaAccessibilityService, c4278gG1, c4278gG1.d, "") == null) ? false : true;
    }

    public static String v(C4278gG1 c4278gG1) {
        return AbstractC5894mj.j(c4278gG1.a.a.O, "'s reel composer is open with the video already loaded; its screens were never measured, so read the screen (need_vision if labels are missing) and do exactly this step. Never choose another video, and press the publish button at most once.");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, C4278gG1 c4278gG1, CS cs) {
        C7279sG1 c7279sG1;
        int i2;
        if (cs instanceof C7279sG1) {
            c7279sG1 = (C7279sG1) cs;
            int i3 = c7279sG1.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7279sG1.T = i3 - Integer.MIN_VALUE;
                C7279sG1 c7279sG12 = c7279sG1;
                Object obj = c7279sG12.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7279sG12.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    C7529tG1 c7529tG1 = new C7529tG1(mayaAccessibilityService, c4278gG1.a.a.N, c4278gG1, this);
                    c7279sG12.Q = mayaAccessibilityService;
                    c7279sG12.T = 1;
                    obj = mayaAccessibilityService.a0(6000L, 400L, c7529tG1, c7279sG12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mayaAccessibilityService = c7279sG12.Q;
                    LX2.c(obj);
                }
                return obj != null ? Boolean.FALSE : obj == j ? Boolean.TRUE : Boolean.valueOf(mayaAccessibilityService.h((AccessibilityNodeInfo) obj));
            }
        }
        c7279sG1 = new C7279sG1(this, cs);
        C7279sG1 c7279sG122 = c7279sG1;
        Object obj2 = c7279sG122.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7279sG122.T;
        if (i2 != 0) {
        }
        if (obj2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MayaAccessibilityService mayaAccessibilityService, C4278gG1 c4278gG1, CS cs) {
        C7779uG1 c7779uG1;
        int i2;
        if (cs instanceof C7779uG1) {
            c7779uG1 = (C7779uG1) cs;
            int i3 = c7779uG1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7779uG1.S = i3 - Integer.MIN_VALUE;
                C7779uG1 c7779uG12 = c7779uG1;
                Object obj = c7779uG12.Q;
                Object obj2 = EnumC7579tT.N;
                i2 = c7779uG12.S;
                if (i2 == 0) {
                    if (i2 == 1) {
                        LX2.c(obj);
                        Boolean bool = (Boolean) obj;
                        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                    }
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    Boolean bool2 = (Boolean) obj;
                    return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                }
                LX2.c(obj);
                String str = c4278gG1.a.a.N;
                if (c4278gG1.a()) {
                    InterfaceC0439Ef0 c7529tG1 = new C7529tG1(mayaAccessibilityService, str, this, c4278gG1);
                    c7779uG12.S = 1;
                    obj = mayaAccessibilityService.a0(45000L, 400L, c7529tG1, c7779uG12);
                    if (obj == obj2) {
                        return obj2;
                    }
                    Boolean bool3 = (Boolean) obj;
                    return Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                }
                InterfaceC0439Ef0 gr0 = new GR0(mayaAccessibilityService, str, new Object(), 18);
                c7779uG12.S = 2;
                obj = mayaAccessibilityService.a0(45000L, 400L, gr0, c7779uG12);
                if (obj == obj2) {
                    return obj2;
                }
                Boolean bool22 = (Boolean) obj;
                return Boolean.valueOf(bool22 != null ? bool22.booleanValue() : false);
            }
        }
        c7779uG1 = new C7779uG1(this, cs);
        C7779uG1 c7779uG122 = c7779uG1;
        Object obj3 = c7779uG122.Q;
        Object obj22 = EnumC7579tT.N;
        i2 = c7779uG122.S;
        if (i2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0149 -> B:12:0x0151). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, C4278gG1 c4278gG1, CS cs) {
        C8029vG1 c8029vG1;
        IG1 ig1;
        int i2;
        IG1 ig12;
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        C8029vG1 c8029vG12;
        C4278gG1 c4278gG12;
        MayaAccessibilityService mayaAccessibilityService2;
        MayaAccessibilityService mayaAccessibilityService3;
        C4278gG1 c4278gG13;
        int i7;
        int i8;
        int i9;
        IG1 ig13;
        AccessibilityNodeInfo accessibilityNodeInfo;
        char c;
        int i10;
        int i11;
        C8029vG1 c8029vG13;
        if (cs instanceof C8029vG1) {
            c8029vG1 = (C8029vG1) cs;
            int i12 = c8029vG1.a0;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c8029vG1.a0 = i12 - Integer.MIN_VALUE;
                ig1 = this;
                Object obj = c8029vG1.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8029vG1.a0;
                if (i2 != 0) {
                    LX2.c(obj);
                    ig12 = ig1;
                    str = c4278gG1.a.a.N;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    c8029vG12 = c8029vG1;
                    c4278gG12 = c4278gG1;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    if (i4 < 6) {
                    }
                    mayaAccessibilityService2.performGlobalAction(2);
                    if (ig12.g == c4278gG12.a.a) {
                    }
                    File file = W5.a;
                    if (i6 == 0) {
                    }
                    if (i5 != 0) {
                    }
                    W5.c("SOCIAL reel backed out start_over=" + (i6 == 0) + " closed=" + (i5 != 0) + " backs=" + i3);
                    return C0589Fq2.a;
                }
                if (i2 == 1) {
                    i10 = c8029vG1.X;
                    int i13 = c8029vG1.W;
                    int i14 = c8029vG1.V;
                    int i15 = c8029vG1.U;
                    String str2 = c8029vG1.T;
                    C4278gG1 c4278gG14 = c8029vG1.S;
                    MayaAccessibilityService mayaAccessibilityService4 = c8029vG1.R;
                    IG1 ig14 = c8029vG1.Q;
                    LX2.c(obj);
                    c8029vG13 = c8029vG1;
                    c4278gG12 = c4278gG14;
                    i6 = i15;
                    ig12 = ig14;
                    mayaAccessibilityService2 = mayaAccessibilityService4;
                    str = str2;
                    i5 = i14;
                    i11 = i13;
                    c = 3;
                    int i16 = i11;
                    i4 = i10 + 1;
                    c8029vG12 = c8029vG13;
                    i3 = i16;
                    if (i4 < 6) {
                    }
                    mayaAccessibilityService2.performGlobalAction(2);
                    if (ig12.g == c4278gG12.a.a) {
                    }
                    File file2 = W5.a;
                    if (i6 == 0) {
                    }
                    if (i5 != 0) {
                    }
                    W5.c("SOCIAL reel backed out start_over=" + (i6 == 0) + " closed=" + (i5 != 0) + " backs=" + i3);
                    return C0589Fq2.a;
                }
                if (i2 == 2) {
                    i9 = c8029vG1.W;
                    i8 = c8029vG1.V;
                    i7 = c8029vG1.U;
                    c4278gG13 = c8029vG1.S;
                    mayaAccessibilityService3 = c8029vG1.R;
                    ig13 = c8029vG1.Q;
                    LX2.c(obj);
                    ig12 = ig13;
                    i5 = i8;
                    i6 = i7;
                    c4278gG12 = c4278gG13;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    i3 = i9;
                    mayaAccessibilityService2.performGlobalAction(2);
                    if (ig12.g == c4278gG12.a.a) {
                    }
                    File file22 = W5.a;
                    if (i6 == 0) {
                    }
                    if (i5 != 0) {
                    }
                    W5.c("SOCIAL reel backed out start_over=" + (i6 == 0) + " closed=" + (i5 != 0) + " backs=" + i3);
                    return C0589Fq2.a;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c8029vG1.X;
                i11 = c8029vG1.W;
                int i17 = c8029vG1.V;
                int i18 = c8029vG1.U;
                String str3 = c8029vG1.T;
                C4278gG1 c4278gG15 = c8029vG1.S;
                MayaAccessibilityService mayaAccessibilityService5 = c8029vG1.R;
                IG1 ig15 = c8029vG1.Q;
                LX2.c(obj);
                C4278gG1 c4278gG16 = c4278gG15;
                str = str3;
                i6 = i18;
                i5 = i17;
                ig12 = ig15;
                c = 3;
                MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService5;
                C8029vG1 c8029vG14 = c8029vG1;
                c4278gG12 = c4278gG16;
                mayaAccessibilityService2 = mayaAccessibilityService6;
                c8029vG13 = c8029vG14;
                int i162 = i11;
                i4 = i10 + 1;
                c8029vG12 = c8029vG13;
                i3 = i162;
                if (i4 < 6 && TX2.b(mayaAccessibilityService2.k(), str)) {
                    Iterator it = k.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            accessibilityNodeInfo = null;
                            break;
                        }
                        String str4 = (String) it.next();
                        ig12.getClass();
                        accessibilityNodeInfo = i(mayaAccessibilityService2, c4278gG12, "", str4);
                        if (accessibilityNodeInfo != null) {
                            break;
                        }
                    }
                    if (accessibilityNodeInfo == null) {
                        mayaAccessibilityService2.h(accessibilityNodeInfo);
                        c8029vG12.Q = ig12;
                        c8029vG12.R = mayaAccessibilityService2;
                        c8029vG12.S = c4278gG12;
                        c8029vG12.T = str;
                        c8029vG12.U = 1;
                        c8029vG12.V = i5;
                        c8029vG12.W = i3;
                        c8029vG12.X = i4;
                        c8029vG12.a0 = 1;
                        if (AbstractC4040fJ2.d(700L, c8029vG12) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        C4278gG1 c4278gG17 = c4278gG12;
                        C8029vG1 c8029vG15 = c8029vG12;
                        i10 = i4;
                        c8029vG13 = c8029vG15;
                        c4278gG12 = c4278gG17;
                        i6 = 1;
                        ig12 = ig12;
                        mayaAccessibilityService2 = mayaAccessibilityService2;
                        str = str;
                        i5 = i5;
                        i11 = i3;
                        c = 3;
                        int i1622 = i11;
                        i4 = i10 + 1;
                        c8029vG12 = c8029vG13;
                        i3 = i1622;
                        if (i4 < 6) {
                            Iterator it2 = k.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                }
                            }
                            if (accessibilityNodeInfo == null) {
                                ig12.getClass();
                                AccessibilityNodeInfo i19 = i(mayaAccessibilityService2, c4278gG12, "gallery_cancel_button", "Back to Home");
                                if (i19 != null) {
                                    mayaAccessibilityService2.h(i19);
                                    c8029vG12.Q = ig12;
                                    c8029vG12.R = mayaAccessibilityService2;
                                    c8029vG12.S = c4278gG12;
                                    c8029vG12.T = null;
                                    c8029vG12.U = i6;
                                    c8029vG12.V = 1;
                                    c8029vG12.W = i3;
                                    c8029vG12.a0 = 2;
                                    if (AbstractC4040fJ2.d(700L, c8029vG12) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    mayaAccessibilityService3 = mayaAccessibilityService2;
                                    i8 = 1;
                                    i9 = i3;
                                    i7 = i6;
                                    c4278gG13 = c4278gG12;
                                    ig13 = ig12;
                                    ig12 = ig13;
                                    i5 = i8;
                                    i6 = i7;
                                    c4278gG12 = c4278gG13;
                                    mayaAccessibilityService2 = mayaAccessibilityService3;
                                    i3 = i9;
                                } else {
                                    mayaAccessibilityService2.performGlobalAction(1);
                                    int i20 = i3 + 1;
                                    c8029vG12.Q = ig12;
                                    c8029vG12.R = mayaAccessibilityService2;
                                    c8029vG12.S = c4278gG12;
                                    c8029vG12.T = str;
                                    c8029vG12.U = i6;
                                    c8029vG12.V = i5;
                                    c8029vG12.W = i20;
                                    c8029vG12.X = i4;
                                    c = 3;
                                    c8029vG12.a0 = 3;
                                    if (AbstractC4040fJ2.d(700L, c8029vG12) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    mayaAccessibilityService6 = mayaAccessibilityService2;
                                    c4278gG16 = c4278gG12;
                                    c8029vG1 = c8029vG12;
                                    i10 = i4;
                                    i11 = i20;
                                    C8029vG1 c8029vG142 = c8029vG1;
                                    c4278gG12 = c4278gG16;
                                    mayaAccessibilityService2 = mayaAccessibilityService6;
                                    c8029vG13 = c8029vG142;
                                    int i16222 = i11;
                                    i4 = i10 + 1;
                                    c8029vG12 = c8029vG13;
                                    i3 = i16222;
                                    if (i4 < 6) {
                                    }
                                }
                            }
                        }
                    }
                }
                mayaAccessibilityService2.performGlobalAction(2);
                if (ig12.g == c4278gG12.a.a) {
                    ig12.g = null;
                }
                File file222 = W5.a;
                W5.c("SOCIAL reel backed out start_over=" + (i6 == 0) + " closed=" + (i5 != 0) + " backs=" + i3);
                return C0589Fq2.a;
            }
        }
        ig1 = this;
        c8029vG1 = new C8029vG1(ig1, cs);
        Object obj2 = c8029vG1.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8029vG1.a0;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0240 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x01ce -> B:17:0x02c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x02bd -> B:16:0x02c0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(C4278gG1 c4278gG1, CS cs) {
        C8279wG1 c8279wG1;
        String str;
        Object a;
        IG1 ig1;
        C5491l62 c5491l62;
        MayaAccessibilityService mayaAccessibilityService;
        C4278gG1 c4278gG12;
        IG1 ig12;
        int i2;
        MayaAccessibilityService mayaAccessibilityService2;
        C5491l62 c5491l622;
        long j2;
        int i3;
        IG1 ig13;
        long j3;
        C5491l62 c5491l623;
        C4278gG1 c4278gG13;
        int i4;
        EnumC6780qG1 enumC6780qG1;
        String name;
        C5491l62 c5491l624;
        C4278gG1 c4278gG14 = c4278gG1;
        Context context = this.a;
        if (cs instanceof C8279wG1) {
            c8279wG1 = (C8279wG1) cs;
            int i5 = c8279wG1.Z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c8279wG1.Z = i5 - Integer.MIN_VALUE;
                Object obj = c8279wG1.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i6 = 4;
                switch (c8279wG1.Z) {
                    case 0:
                        LX2.c(obj);
                        C5491l62 c5491l625 = c4278gG14.a;
                        str = c5491l625.a.N;
                        File file = W5.a;
                        IB0.l("SOCIAL reel start ", c5491l625.a(), " mime=", this.c.c);
                        try {
                            context.getPackageManager().getPackageInfo(str, 0);
                            if (!WZ2.a(context)) {
                                return new C6741q62(c5491l625, "Phone lock hai — pehle unlock karo.");
                            }
                            C3707e c3707e = C3707e.a;
                            c8279wG1.Q = this;
                            c8279wG1.R = c4278gG14;
                            c8279wG1.S = c5491l625;
                            c8279wG1.T = str;
                            c8279wG1.Z = 1;
                            a = C3707e.a.a(2500L, c8279wG1);
                            if (a == enumC7579tT) {
                                return enumC7579tT;
                            }
                            ig1 = this;
                            c5491l62 = c5491l625;
                            obj = a;
                            mayaAccessibilityService = (MayaAccessibilityService) obj;
                            if (mayaAccessibilityService != null) {
                                C3707e c3707e2 = C3707e.a;
                                return new C6741q62(c5491l62, C3707e.e(ig1.a));
                            }
                            c4278gG12 = c4278gG14;
                            ig12 = ig1;
                            i2 = 1;
                            if (i2 >= i6) {
                                mayaAccessibilityService.performGlobalAction(2);
                                c8279wG1.Q = ig12;
                                c8279wG1.R = c4278gG12;
                                c8279wG1.S = c5491l62;
                                c8279wG1.T = str;
                                c8279wG1.U = mayaAccessibilityService;
                                c8279wG1.V = i2;
                                c8279wG1.Z = 2;
                                if (AbstractC4040fJ2.d(900L, c8279wG1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c5491l622 = c5491l62;
                                mayaAccessibilityService2 = mayaAccessibilityService;
                                j2 = System.currentTimeMillis();
                                c8279wG1.Q = ig12;
                                c8279wG1.R = c4278gG12;
                                c8279wG1.S = c5491l622;
                                c8279wG1.T = str;
                                c8279wG1.U = mayaAccessibilityService2;
                                c8279wG1.V = i2;
                                c8279wG1.W = j2;
                                c8279wG1.Z = 3;
                                obj = ig12.j(mayaAccessibilityService2, c4278gG12, c8279wG1);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                enumC6780qG1 = (EnumC6780qG1) obj;
                                File file2 = W5.a;
                                String name2 = c4278gG12.a.a.name();
                                Locale locale = Locale.ROOT;
                                StringBuilder o = AbstractC8195vw.o("SOCIAL reel intent ", name2.toLowerCase(locale), " how=", (enumC6780qG1 != null || (name = enumC6780qG1.name()) == null) ? "failed" : name.toLowerCase(locale), " try=");
                                o.append(i2);
                                W5.c(o.toString());
                                if (enumC6780qG1 == null) {
                                    c8279wG1.Q = ig12;
                                    c8279wG1.R = c4278gG12;
                                    c8279wG1.S = c5491l622;
                                    c8279wG1.T = str;
                                    c8279wG1.U = mayaAccessibilityService2;
                                    c8279wG1.V = i2;
                                    i3 = 4;
                                    c8279wG1.Z = 4;
                                    if (AbstractC4040fJ2.d(i2 * 2000, c8279wG1) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    mayaAccessibilityService = mayaAccessibilityService2;
                                    c5491l62 = c5491l622;
                                    i4 = 1;
                                    i2 += i4;
                                    i6 = i3;
                                    if (i2 >= i6) {
                                        if (TX2.b(mayaAccessibilityService.k(), str)) {
                                            c8279wG1.Q = c5491l62;
                                            c8279wG1.R = null;
                                            c8279wG1.S = null;
                                            c8279wG1.T = null;
                                            c8279wG1.U = null;
                                            c8279wG1.Z = 9;
                                            if (ig12.d(mayaAccessibilityService, c4278gG12, c8279wG1) == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            c5491l624 = c5491l62;
                                            c5491l62 = c5491l624;
                                        }
                                        return new AbstractC7990v62(c5491l62);
                                    }
                                } else {
                                    i3 = 4;
                                    if (enumC6780qG1 == EnumC6780qG1.P) {
                                        c8279wG1.Q = ig12;
                                        c8279wG1.R = c4278gG12;
                                        c8279wG1.S = c5491l622;
                                        c8279wG1.T = str;
                                        c8279wG1.U = mayaAccessibilityService2;
                                        c8279wG1.V = i2;
                                        c8279wG1.W = j2;
                                        c8279wG1.Z = 5;
                                        obj = ig12.b(mayaAccessibilityService2, c4278gG12, c8279wG1);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        if (!((Boolean) obj).booleanValue()) {
                                            File file3 = W5.a;
                                            W5.c("SOCIAL reel chooser row missing try=" + i2);
                                            mayaAccessibilityService2.performGlobalAction(1);
                                            c8279wG1.Q = ig12;
                                            c8279wG1.R = c4278gG12;
                                            c8279wG1.S = c5491l622;
                                            c8279wG1.T = str;
                                            c8279wG1.U = mayaAccessibilityService2;
                                            c8279wG1.V = i2;
                                            c8279wG1.Z = 6;
                                            if (AbstractC4040fJ2.d(700L, c8279wG1) == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            mayaAccessibilityService = mayaAccessibilityService2;
                                            c5491l62 = c5491l622;
                                            i4 = 1;
                                            i2 += i4;
                                            i6 = i3;
                                            if (i2 >= i6) {
                                            }
                                        }
                                    }
                                    c8279wG1.Q = ig12;
                                    c8279wG1.R = c4278gG12;
                                    c8279wG1.S = c5491l622;
                                    c8279wG1.T = str;
                                    c8279wG1.U = mayaAccessibilityService2;
                                    c8279wG1.V = i2;
                                    c8279wG1.W = j2;
                                    c8279wG1.Z = 7;
                                    obj = ig12.c(mayaAccessibilityService2, c4278gG12, c8279wG1);
                                    if (obj != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    ig13 = ig12;
                                    long j4 = j2;
                                    c5491l623 = c5491l622;
                                    c4278gG13 = c4278gG12;
                                    j3 = j4;
                                    if (!((Boolean) obj).booleanValue()) {
                                        EnumC7197rw1 enumC7197rw1 = c4278gG13.a.a;
                                        ig13.g = enumC7197rw1;
                                        File file4 = W5.a;
                                        W5.c("SOCIAL reel loaded " + enumC7197rw1.name().toLowerCase(Locale.ROOT) + " ms=" + (System.currentTimeMillis() - j3));
                                        return null;
                                    }
                                    File file5 = W5.a;
                                    AbstractC8452wx2.k(AbstractC5894mj.q("SOCIAL reel editor miss ", i2, c4278gG13.a.a.name().toLowerCase(Locale.ROOT), " try=", " front="), TX2.b(mayaAccessibilityService2.k(), str));
                                    c8279wG1.Q = ig13;
                                    c8279wG1.R = c4278gG13;
                                    c8279wG1.S = c5491l623;
                                    c8279wG1.T = str;
                                    c8279wG1.U = mayaAccessibilityService2;
                                    c8279wG1.V = i2;
                                    c8279wG1.Z = 8;
                                    if (AbstractC4040fJ2.d(i2 * 2000, c8279wG1) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    mayaAccessibilityService = mayaAccessibilityService2;
                                    c5491l62 = c5491l623;
                                    c4278gG12 = c4278gG13;
                                    ig12 = ig13;
                                    i4 = 1;
                                    i2 += i4;
                                    i6 = i3;
                                    if (i2 >= i6) {
                                    }
                                }
                            }
                        } catch (Exception unused) {
                            return new AbstractC7990v62(c5491l625);
                        }
                        break;
                    case 1:
                        String str2 = c8279wG1.T;
                        c5491l62 = c8279wG1.S;
                        C4278gG1 c4278gG15 = c8279wG1.R;
                        ig1 = (IG1) c8279wG1.Q;
                        LX2.c(obj);
                        str = str2;
                        c4278gG14 = c4278gG15;
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        i2 = c8279wG1.V;
                        mayaAccessibilityService2 = c8279wG1.U;
                        str = c8279wG1.T;
                        c5491l622 = c8279wG1.S;
                        c4278gG12 = c8279wG1.R;
                        ig12 = (IG1) c8279wG1.Q;
                        LX2.c(obj);
                        j2 = System.currentTimeMillis();
                        c8279wG1.Q = ig12;
                        c8279wG1.R = c4278gG12;
                        c8279wG1.S = c5491l622;
                        c8279wG1.T = str;
                        c8279wG1.U = mayaAccessibilityService2;
                        c8279wG1.V = i2;
                        c8279wG1.W = j2;
                        c8279wG1.Z = 3;
                        obj = ig12.j(mayaAccessibilityService2, c4278gG12, c8279wG1);
                        if (obj == enumC7579tT) {
                        }
                        enumC6780qG1 = (EnumC6780qG1) obj;
                        File file22 = W5.a;
                        String name22 = c4278gG12.a.a.name();
                        Locale locale2 = Locale.ROOT;
                        if (enumC6780qG1 != null) {
                            break;
                        }
                        StringBuilder o2 = AbstractC8195vw.o("SOCIAL reel intent ", name22.toLowerCase(locale2), " how=", (enumC6780qG1 != null || (name = enumC6780qG1.name()) == null) ? "failed" : name.toLowerCase(locale2), " try=");
                        o2.append(i2);
                        W5.c(o2.toString());
                        if (enumC6780qG1 == null) {
                        }
                        break;
                    case 3:
                        long j5 = c8279wG1.W;
                        i2 = c8279wG1.V;
                        mayaAccessibilityService2 = c8279wG1.U;
                        String str3 = c8279wG1.T;
                        C5491l62 c5491l626 = c8279wG1.S;
                        C4278gG1 c4278gG16 = c8279wG1.R;
                        IG1 ig14 = (IG1) c8279wG1.Q;
                        LX2.c(obj);
                        str = str3;
                        c5491l622 = c5491l626;
                        c4278gG12 = c4278gG16;
                        ig12 = ig14;
                        j2 = j5;
                        enumC6780qG1 = (EnumC6780qG1) obj;
                        File file222 = W5.a;
                        String name222 = c4278gG12.a.a.name();
                        Locale locale22 = Locale.ROOT;
                        StringBuilder o22 = AbstractC8195vw.o("SOCIAL reel intent ", name222.toLowerCase(locale22), " how=", (enumC6780qG1 != null || (name = enumC6780qG1.name()) == null) ? "failed" : name.toLowerCase(locale22), " try=");
                        o22.append(i2);
                        W5.c(o22.toString());
                        if (enumC6780qG1 == null) {
                        }
                        break;
                    case 4:
                    case 6:
                        i2 = c8279wG1.V;
                        mayaAccessibilityService2 = c8279wG1.U;
                        str = c8279wG1.T;
                        c5491l622 = c8279wG1.S;
                        c4278gG12 = c8279wG1.R;
                        ig12 = (IG1) c8279wG1.Q;
                        LX2.c(obj);
                        i3 = 4;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        c5491l62 = c5491l622;
                        i4 = 1;
                        i2 += i4;
                        i6 = i3;
                        if (i2 >= i6) {
                        }
                        break;
                    case 5:
                        long j6 = c8279wG1.W;
                        i2 = c8279wG1.V;
                        mayaAccessibilityService2 = c8279wG1.U;
                        String str4 = c8279wG1.T;
                        C5491l62 c5491l627 = c8279wG1.S;
                        C4278gG1 c4278gG17 = c8279wG1.R;
                        IG1 ig15 = (IG1) c8279wG1.Q;
                        LX2.c(obj);
                        i3 = 4;
                        str = str4;
                        c5491l622 = c5491l627;
                        c4278gG12 = c4278gG17;
                        ig12 = ig15;
                        j2 = j6;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        c8279wG1.Q = ig12;
                        c8279wG1.R = c4278gG12;
                        c8279wG1.S = c5491l622;
                        c8279wG1.T = str;
                        c8279wG1.U = mayaAccessibilityService2;
                        c8279wG1.V = i2;
                        c8279wG1.W = j2;
                        c8279wG1.Z = 7;
                        obj = ig12.c(mayaAccessibilityService2, c4278gG12, c8279wG1);
                        if (obj != enumC7579tT) {
                        }
                        break;
                    case 7:
                        long j7 = c8279wG1.W;
                        i2 = c8279wG1.V;
                        mayaAccessibilityService2 = c8279wG1.U;
                        str = c8279wG1.T;
                        C5491l62 c5491l628 = c8279wG1.S;
                        C4278gG1 c4278gG18 = c8279wG1.R;
                        IG1 ig16 = (IG1) c8279wG1.Q;
                        LX2.c(obj);
                        i3 = 4;
                        ig13 = ig16;
                        j3 = j7;
                        c5491l623 = c5491l628;
                        c4278gG13 = c4278gG18;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 8:
                        i2 = c8279wG1.V;
                        mayaAccessibilityService2 = c8279wG1.U;
                        str = c8279wG1.T;
                        c5491l623 = c8279wG1.S;
                        c4278gG13 = c8279wG1.R;
                        ig13 = (IG1) c8279wG1.Q;
                        LX2.c(obj);
                        i3 = 4;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        c5491l62 = c5491l623;
                        c4278gG12 = c4278gG13;
                        ig12 = ig13;
                        i4 = 1;
                        i2 += i4;
                        i6 = i3;
                        if (i2 >= i6) {
                        }
                        break;
                    case 9:
                        c5491l624 = (C5491l62) c8279wG1.Q;
                        LX2.c(obj);
                        c5491l62 = c5491l624;
                        return new AbstractC7990v62(c5491l62);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c8279wG1 = new C8279wG1(this, cs);
        Object obj2 = c8279wG1.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i62 = 4;
        switch (c8279wG1.Z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0156 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(C4278gG1 c4278gG1, String str, CS cs) {
        C8529xG1 c8529xG1;
        int i2;
        IG1 ig1;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo i3;
        C4278gG1 c4278gG12;
        String str2;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo r;
        boolean z;
        if (cs instanceof C8529xG1) {
            c8529xG1 = (C8529xG1) cs;
            int i4 = c8529xG1.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8529xG1.X = i4 - Integer.MIN_VALUE;
                Object obj = c8529xG1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8529xG1.X;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return new C4108fa2("No caption to write.");
                    }
                    if (!c4278gG1.a()) {
                        return new C4359ga2(v(c4278gG1));
                    }
                    C3707e c3707e = C3707e.a;
                    c8529xG1.Q = this;
                    c8529xG1.R = c4278gG1;
                    c8529xG1.S = str;
                    c8529xG1.X = 1;
                    obj = C3707e.a.a(2500L, c8529xG1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ig1 = this;
                } else if (i2 == 1) {
                    str = (String) c8529xG1.S;
                    c4278gG1 = (C4278gG1) c8529xG1.R;
                    ig1 = (IG1) c8529xG1.Q;
                    LX2.c(obj);
                } else {
                    if (i2 == 2) {
                        LX2.c(obj);
                    }
                    if (i2 == 3) {
                        AccessibilityNodeInfo accessibilityNodeInfo = c8529xG1.T;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c8529xG1.S;
                        String str3 = (String) c8529xG1.R;
                        c4278gG12 = (C4278gG1) c8529xG1.Q;
                        LX2.c(obj);
                        i3 = accessibilityNodeInfo;
                        str2 = str3;
                        r = mayaAccessibilityService2.r();
                        if (r != null) {
                            CharSequence packageName = r.getPackageName();
                            if (!TX2.b(packageName != null ? packageName.toString() : null, c4278gG12.a.a.N)) {
                                r = null;
                            }
                            if (r != null) {
                                i3 = r;
                            }
                        }
                        c8529xG1.Q = str2;
                        c8529xG1.R = null;
                        c8529xG1.S = null;
                        c8529xG1.T = null;
                        c8529xG1.X = 4;
                        obj = mayaAccessibilityService2.R(i3, str2, c8529xG1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        File file = W5.a;
                        W5.c("SOCIAL reel caption typed=" + booleanValue + " chars=" + str2.length());
                        c8529xG1.Q = null;
                        c8529xG1.U = booleanValue;
                        c8529xG1.X = 5;
                        if (AbstractC4040fJ2.d(700L, c8529xG1) == enumC7579tT) {
                        }
                    } else {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z = c8529xG1.U;
                            LX2.c(obj);
                            return !z ? new C4108fa2("The caption is typed in.") : new C4359ga2("Typing the caption did not stick. Tap the caption field and type the caption exactly. Do NOT press Share.");
                        }
                        str2 = (String) c8529xG1.Q;
                        LX2.c(obj);
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        File file2 = W5.a;
                        W5.c("SOCIAL reel caption typed=" + booleanValue2 + " chars=" + str2.length());
                        c8529xG1.Q = null;
                        c8529xG1.U = booleanValue2;
                        c8529xG1.X = 5;
                        if (AbstractC4040fJ2.d(700L, c8529xG1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = booleanValue2;
                        if (!z) {
                        }
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    C3707e c3707e2 = C3707e.a;
                    String e = C3707e.e(ig1.a);
                    c8529xG1.Q = null;
                    c8529xG1.R = null;
                    c8529xG1.S = null;
                    c8529xG1.X = 2;
                    obj = ig1.l(null, c4278gG1, e, c8529xG1);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                String str4 = c4278gG1.d;
                ig1.getClass();
                i3 = i(mayaAccessibilityService, c4278gG1, str4, c4278gG1.e);
                if (i3 == null) {
                    return new C4359ga2("The caption field was not found by id or label. Tap the caption field and type the caption exactly. Do NOT press Share.");
                }
                mayaAccessibilityService.h(i3);
                c8529xG1.Q = c4278gG1;
                c8529xG1.R = str;
                c8529xG1.S = mayaAccessibilityService;
                c8529xG1.T = i3;
                c8529xG1.X = 3;
                if (AbstractC4040fJ2.d(700L, c8529xG1) == enumC7579tT) {
                    return enumC7579tT;
                }
                c4278gG12 = c4278gG1;
                str2 = str;
                mayaAccessibilityService2 = mayaAccessibilityService;
                r = mayaAccessibilityService2.r();
                if (r != null) {
                }
                c8529xG1.Q = str2;
                c8529xG1.R = null;
                c8529xG1.S = null;
                c8529xG1.T = null;
                c8529xG1.X = 4;
                obj = mayaAccessibilityService2.R(i3, str2, c8529xG1);
                if (obj == enumC7579tT) {
                }
                boolean booleanValue22 = ((Boolean) obj).booleanValue();
                File file22 = W5.a;
                W5.c("SOCIAL reel caption typed=" + booleanValue22 + " chars=" + str2.length());
                c8529xG1.Q = null;
                c8529xG1.U = booleanValue22;
                c8529xG1.X = 5;
                if (AbstractC4040fJ2.d(700L, c8529xG1) == enumC7579tT) {
                }
            }
        }
        c8529xG1 = new C8529xG1(this, cs);
        Object obj2 = c8529xG1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8529xG1.X;
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(C4278gG1 c4278gG1, CS cs) {
        C8779yG1 c8779yG1;
        int i2;
        IG1 ig1;
        MayaAccessibilityService mayaAccessibilityService;
        IG1 ig12;
        AbstractC7990v62 abstractC7990v62;
        if (cs instanceof C8779yG1) {
            c8779yG1 = (C8779yG1) cs;
            int i3 = c8779yG1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8779yG1.U = i3 - Integer.MIN_VALUE;
                Object obj = c8779yG1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8779yG1.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c8779yG1.Q = this;
                    c8779yG1.R = c4278gG1;
                    c8779yG1.U = 1;
                    obj = C3707e.a.a(2500L, c8779yG1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ig1 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4278gG1 = c8779yG1.R;
                        ig12 = c8779yG1.Q;
                        LX2.c(obj);
                        abstractC7990v62 = (AbstractC7990v62) obj;
                        ig1 = ig12;
                        ig1.q(c4278gG1, abstractC7990v62);
                        return ig1.h(c4278gG1.a.a);
                    }
                    c4278gG1 = c8779yG1.R;
                    ig1 = c8779yG1.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    abstractC7990v62 = new AbstractC7990v62(c4278gG1.a);
                    ig1.q(c4278gG1, abstractC7990v62);
                    return ig1.h(c4278gG1.a.a);
                }
                ig1.h.add(c4278gG1.a.a);
                c8779yG1.Q = ig1;
                c8779yG1.R = c4278gG1;
                c8779yG1.U = 2;
                obj = ig1.e.c(mayaAccessibilityService, c4278gG1.a, true, c8779yG1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                ig12 = ig1;
                abstractC7990v62 = (AbstractC7990v62) obj;
                ig1 = ig12;
                ig1.q(c4278gG1, abstractC7990v62);
                return ig1.h(c4278gG1.a.a);
            }
        }
        c8779yG1 = new C8779yG1(this, cs);
        Object obj2 = c8779yG1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8779yG1.U;
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    public final AbstractC4861ia2 h(EnumC7197rw1 enumC7197rw1) {
        String j2;
        LinkedHashMap linkedHashMap = this.f;
        AbstractC7990v62 abstractC7990v62 = (AbstractC7990v62) linkedHashMap.get(enumC7197rw1);
        List list = this.b;
        if (enumC7197rw1 != SK.S(list)) {
            if (abstractC7990v62 == null || (j2 = AbstractC3587dV2.b(abstractC7990v62)) == null) {
                j2 = AbstractC5894mj.j(enumC7197rw1.O, ": done.");
            }
            return new C4108fa2(j2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC7990v62 abstractC7990v622 = (AbstractC7990v62) linkedHashMap.get((EnumC7197rw1) it.next());
            if (abstractC7990v622 != null) {
                arrayList.add(abstractC7990v622);
            }
        }
        String R = SK.R(arrayList, " ", null, null, XD1.X, 30);
        Collection values = linkedHashMap.values();
        boolean z = false;
        if (!values.isEmpty()) {
            Iterator it2 = values.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbstractC7990v62 abstractC7990v623 = (AbstractC7990v62) it2.next();
                abstractC7990v623.getClass();
                if (abstractC7990v623 instanceof C7490t62) {
                    z = true;
                    break;
                }
            }
        }
        r();
        return new C4610ha2(z, AbstractC3830eU.k("Video '", this.c.b, "' — ", R));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum j(MayaAccessibilityService mayaAccessibilityService, C4278gG1 c4278gG1, CS cs) {
        BG1 bg1;
        EnumC7579tT enumC7579tT;
        int i2;
        Intent className;
        MayaAccessibilityService mayaAccessibilityService2;
        IG1 ig1;
        String str;
        PackageManager packageManager;
        boolean booleanValue;
        Object h;
        Intent intent;
        boolean z;
        MayaAccessibilityService mayaAccessibilityService3;
        IG1 ig12;
        C4027fG1 c4027fG1;
        if (cs instanceof BG1) {
            bg1 = (BG1) cs;
            int i3 = bg1.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bg1.Y = i3 - Integer.MIN_VALUE;
                Object obj = bg1.W;
                enumC7579tT = EnumC7579tT.N;
                i2 = bg1.Y;
                if (i2 != 0) {
                    LX2.c(obj);
                    String str2 = c4278gG1.a.a.N;
                    PackageManager packageManager2 = this.a.getPackageManager();
                    Intent k2 = k(this);
                    String str3 = c4278gG1.a.c;
                    if (str3 == null) {
                        str3 = "";
                    }
                    className = k2.setClassName(str2, str3);
                    LV lv = AbstractC7349sY.b;
                    CG1 cg1 = new CG1(packageManager2, className, null);
                    bg1.Q = this;
                    bg1.R = mayaAccessibilityService;
                    bg1.S = str2;
                    bg1.T = packageManager2;
                    bg1.U = className;
                    bg1.Y = 1;
                    Object h2 = KX2.h(lv, cg1, bg1);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    ig1 = this;
                    str = str2;
                    obj = h2;
                    packageManager = packageManager2;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = bg1.V;
                        intent = (Intent) bg1.T;
                        str = bg1.S;
                        mayaAccessibilityService3 = bg1.R;
                        ig12 = bg1.Q;
                        LX2.c(obj);
                        List list = (List) obj;
                        C4278gG1 c4278gG12 = C4278gG1.h;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            C4027fG1 c4027fG12 = (C4027fG1) obj2;
                            String str4 = c4027fG12.a;
                            Locale locale = Locale.ROOT;
                            String lowerCase = str4.toLowerCase(locale);
                            String str5 = c4027fG12.b;
                            String lowerCase2 = AbstractC1564Pa2.s0(str5).toString().toLowerCase(locale);
                            if (lowerCase2.equals("reel") || lowerCase2.equals("reels") || AbstractC1564Pa2.x(lowerCase, "reelshare", false) || AbstractC1564Pa2.x(lowerCase, "fbshorts", false) || AbstractC1564Pa2.x(lowerCase, "sharetoreel", false)) {
                                String lowerCase3 = c4027fG12.a.toLowerCase(locale);
                                String lowerCase4 = str5.toLowerCase(locale);
                                List<String> list2 = C4278gG1.j;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    for (String str6 : list2) {
                                        if (!AbstractC1564Pa2.x(lowerCase3, str6, false) && !AbstractC1564Pa2.x(lowerCase4, str6, false)) {
                                        }
                                    }
                                }
                                arrayList.add(obj2);
                            }
                        }
                        c4027fG1 = (C4027fG1) SK.i0(arrayList);
                        File file = W5.a;
                        int size = list.size();
                        boolean z2 = c4027fG1 != null;
                        StringBuilder sb = new StringBuilder("SOCIAL reel targets known=");
                        sb.append(z);
                        sb.append(" n=");
                        sb.append(size);
                        sb.append(" picked=");
                        AbstractC8452wx2.k(sb, z2);
                        if (c4027fG1 == null && ig12.u(mayaAccessibilityService3, k(ig12).setClassName(str, c4027fG1.a))) {
                            return EnumC6780qG1.O;
                        }
                        if (ig12.u(mayaAccessibilityService3, intent)) {
                            return null;
                        }
                        return EnumC6780qG1.P;
                    }
                    className = bg1.U;
                    PackageManager packageManager3 = (PackageManager) bg1.T;
                    String str7 = bg1.S;
                    mayaAccessibilityService2 = bg1.R;
                    ig1 = bg1.Q;
                    LX2.c(obj);
                    packageManager = packageManager3;
                    str = str7;
                }
                booleanValue = ((Boolean) obj).booleanValue();
                if (!booleanValue && ig1.u(mayaAccessibilityService2, className)) {
                    return EnumC6780qG1.N;
                }
                Intent intent2 = k(ig1).setPackage(str);
                LV lv2 = AbstractC7349sY.b;
                DG1 dg1 = new DG1(packageManager, intent2, null);
                bg1.Q = ig1;
                bg1.R = mayaAccessibilityService2;
                bg1.S = str;
                bg1.T = intent2;
                bg1.U = null;
                bg1.V = booleanValue;
                bg1.Y = 2;
                h = KX2.h(lv2, dg1, bg1);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                intent = intent2;
                z = booleanValue;
                obj = h;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                ig12 = ig1;
                List list3 = (List) obj;
                C4278gG1 c4278gG122 = C4278gG1.h;
                ArrayList arrayList2 = new ArrayList();
                while (r10.hasNext()) {
                }
                c4027fG1 = (C4027fG1) SK.i0(arrayList2);
                File file2 = W5.a;
                int size2 = list3.size();
                if (c4027fG1 != null) {
                }
                StringBuilder sb2 = new StringBuilder("SOCIAL reel targets known=");
                sb2.append(z);
                sb2.append(" n=");
                sb2.append(size2);
                sb2.append(" picked=");
                AbstractC8452wx2.k(sb2, z2);
                if (c4027fG1 == null) {
                }
                if (ig12.u(mayaAccessibilityService3, intent)) {
                }
            }
        }
        bg1 = new BG1(this, cs);
        Object obj3 = bg1.W;
        enumC7579tT = EnumC7579tT.N;
        i2 = bg1.Y;
        if (i2 != 0) {
        }
        booleanValue = ((Boolean) obj3).booleanValue();
        if (!booleanValue) {
        }
        Intent intent22 = k(ig1).setPackage(str);
        LV lv22 = AbstractC7349sY.b;
        DG1 dg12 = new DG1(packageManager, intent22, null);
        bg1.Q = ig1;
        bg1.R = mayaAccessibilityService2;
        bg1.S = str;
        bg1.T = intent22;
        bg1.U = null;
        bg1.V = booleanValue;
        bg1.Y = 2;
        h = KX2.h(lv22, dg12, bg1);
        if (h != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(MayaAccessibilityService mayaAccessibilityService, C4278gG1 c4278gG1, String str, CS cs) {
        EG1 eg1;
        int i2;
        IG1 ig1;
        if (cs instanceof EG1) {
            eg1 = (EG1) cs;
            int i3 = eg1.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eg1.V = i3 - Integer.MIN_VALUE;
                Object obj = eg1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = eg1.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (mayaAccessibilityService != null) {
                        eg1.Q = this;
                        eg1.R = c4278gG1;
                        eg1.S = str;
                        eg1.V = 1;
                        if (d(mayaAccessibilityService, c4278gG1, eg1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    ig1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = eg1.S;
                    c4278gG1 = eg1.R;
                    ig1 = eg1.Q;
                    LX2.c(obj);
                }
                return ig1.s(c4278gG1, new C7240s62(c4278gG1.a, str));
            }
        }
        eg1 = new EG1(this, cs);
        Object obj2 = eg1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = eg1.V;
        if (i2 != 0) {
        }
        return ig1.s(c4278gG1, new C7240s62(c4278gG1.a, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C4278gG1 c4278gG1, CS cs) {
        FG1 fg1;
        int i2;
        IG1 ig1;
        if (cs instanceof FG1) {
            fg1 = (FG1) cs;
            int i3 = fg1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fg1.U = i3 - Integer.MIN_VALUE;
                Object obj = fg1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = fg1.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    fg1.Q = this;
                    fg1.R = c4278gG1;
                    fg1.U = 1;
                    obj = e(c4278gG1, fg1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ig1 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4278gG1 = fg1.R;
                    ig1 = fg1.Q;
                    LX2.c(obj);
                }
                AbstractC7990v62 abstractC7990v62 = (AbstractC7990v62) obj;
                return abstractC7990v62 != null ? new C4108fa2(AbstractC5894mj.j(c4278gG1.a.a.O, "'s reel screen is open with the video already loaded. Do not choose a video.")) : ig1.s(c4278gG1, abstractC7990v62);
            }
        }
        fg1 = new FG1(this, cs);
        Object obj2 = fg1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = fg1.U;
        if (i2 != 0) {
        }
        AbstractC7990v62 abstractC7990v622 = (AbstractC7990v62) obj2;
        if (abstractC7990v622 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00bf -> B:21:0x0130). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f6 -> B:12:0x00fd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(C4278gG1 c4278gG1, CS cs) {
        GG1 gg1;
        int i2;
        C4278gG1 c4278gG12;
        Object a;
        IG1 ig1;
        MayaAccessibilityService mayaAccessibilityService;
        IG1 ig12;
        SG1 obj;
        MayaAccessibilityService mayaAccessibilityService2;
        int i3;
        if (cs instanceof GG1) {
            gg1 = (GG1) cs;
            int i4 = gg1.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                gg1.Y = i4 - Integer.MIN_VALUE;
                Object obj2 = gg1.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = gg1.Y;
                int i5 = 2;
                if (i2 != 0) {
                    LX2.c(obj2);
                    if (!c4278gG1.a()) {
                        return new C4359ga2(v(c4278gG1));
                    }
                    C3707e c3707e = C3707e.a;
                    gg1.Q = this;
                    c4278gG12 = c4278gG1;
                    gg1.R = c4278gG12;
                    gg1.Y = 1;
                    a = C3707e.a.a(2500L, gg1);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ig1 = this;
                } else if (i2 == 1) {
                    C4278gG1 c4278gG13 = gg1.R;
                    ig1 = gg1.Q;
                    LX2.c(obj2);
                    a = obj2;
                    c4278gG12 = c4278gG13;
                } else {
                    if (i2 == 2) {
                        LX2.c(obj2);
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = gg1.V;
                    i5 = gg1.U;
                    SG1 sg1 = gg1.T;
                    mayaAccessibilityService2 = gg1.S;
                    C4278gG1 c4278gG14 = gg1.R;
                    IG1 ig13 = gg1.Q;
                    LX2.c(obj2);
                    SG1 sg12 = sg1;
                    Boolean bool = (Boolean) obj2;
                    boolean booleanValue = bool == null ? bool.booleanValue() : false;
                    File file = W5.a;
                    W5.c("SOCIAL reel next press=" + sg12.N + " shown=" + booleanValue);
                    if (!booleanValue) {
                        return new C4108fa2("Pressed Next; the 'New reel' screen with the caption field is showing.");
                    }
                    c4278gG12 = c4278gG14;
                    ig12 = ig13;
                    SG1 sg13 = sg12;
                    i3++;
                    obj = sg13;
                    if (i3 < i5) {
                        String str = c4278gG12.b;
                        ig12.getClass();
                        AccessibilityNodeInfo i6 = i(mayaAccessibilityService2, c4278gG12, str, c4278gG12.c);
                        sg13 = obj;
                        if (i6 != null) {
                            obj.N++;
                            mayaAccessibilityService2.h(i6);
                            GR0 gr0 = new GR0((Object) ig12, (Object) mayaAccessibilityService2, (Object) c4278gG12, 19);
                            gg1.Q = ig12;
                            gg1.R = c4278gG12;
                            gg1.S = mayaAccessibilityService2;
                            gg1.T = obj;
                            gg1.U = i5;
                            gg1.V = i3;
                            gg1.Y = 3;
                            IG1 ig14 = ig12;
                            Object a0 = mayaAccessibilityService2.a0(15000L, 400L, gr0, gg1);
                            if (a0 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            ig13 = ig14;
                            c4278gG14 = c4278gG12;
                            obj2 = a0;
                            sg12 = obj;
                            Boolean bool2 = (Boolean) obj2;
                            if (bool2 == null) {
                            }
                            File file2 = W5.a;
                            W5.c("SOCIAL reel next press=" + sg12.N + " shown=" + booleanValue);
                            if (!booleanValue) {
                            }
                        }
                        i3++;
                        obj = sg13;
                        if (i3 < i5) {
                            return new C4359ga2(obj.N == 0 ? "The 'Next' button was not found by id or label. Look at the screen and get to the 'New reel' screen (caption field + Share)." : "Pressed 'Next' but the 'New reel' screen did not show. Look at the screen (need_vision), answer whatever is in the way, and get to the screen with the caption field. Do NOT press Share.");
                        }
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    C3707e c3707e2 = C3707e.a;
                    String e = C3707e.e(ig1.a);
                    gg1.Q = null;
                    gg1.R = null;
                    gg1.Y = 2;
                    obj2 = ig1.l(null, c4278gG12, e, gg1);
                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                }
                ig1.getClass();
                if (p(mayaAccessibilityService, c4278gG12)) {
                    return new C4108fa2("The 'New reel' screen is already showing.");
                }
                ig12 = ig1;
                obj = new Object();
                mayaAccessibilityService2 = mayaAccessibilityService;
                i3 = 0;
                if (i3 < i5) {
                }
            }
        }
        gg1 = new GG1(this, cs);
        Object obj22 = gg1.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = gg1.Y;
        int i52 = 2;
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0041, code lost:
    
        if (r5 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(C4278gG1 c4278gG1, AbstractC7990v62 abstractC7990v62) {
        String str;
        this.f.put(c4278gG1.a.a, abstractC7990v62);
        EnumC7197rw1 enumC7197rw1 = this.g;
        EnumC7197rw1 enumC7197rw12 = c4278gG1.a.a;
        if (enumC7197rw1 == enumC7197rw12) {
            this.g = null;
        }
        File file = W5.a;
        String lowerCase = enumC7197rw12.name().toLowerCase(Locale.ROOT);
        String simpleName = abstractC7990v62.getClass().getSimpleName();
        C7490t62 c7490t62 = abstractC7990v62 instanceof C7490t62 ? (C7490t62) abstractC7990v62 : null;
        if (c7490t62 != null) {
            str = " verified=" + c7490t62.b;
        }
        str = "";
        W5.c("SOCIAL reel outcome " + lowerCase + "=" + simpleName + str);
    }

    public final void r() {
        ConcurrentHashMap concurrentHashMap = AbstractC5110ja2.a;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C4780iG1) it.next()).c);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            AbstractC5110ja2.a.remove(AbstractC5110ja2.b((String) it2.next()));
        }
        if (i == this) {
            i = null;
        }
    }

    public final AbstractC4861ia2 s(C4278gG1 c4278gG1, AbstractC7990v62 abstractC7990v62) {
        q(c4278gG1, abstractC7990v62);
        C5491l62 c5491l62 = c4278gG1.a;
        return c5491l62.a == SK.S(this.b) ? h(c5491l62.a) : new C4108fa2(AbstractC5894mj.j(AbstractC3587dV2.b(abstractC7990v62), " Moving on to the next app."));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(C4278gG1 c4278gG1, CS cs) {
        HG1 hg1;
        int i2;
        IG1 ig1;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo i3;
        Object rk1;
        boolean booleanValue;
        C4278gG1 c4278gG12;
        boolean z;
        IG1 ig12;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z2;
        IG1 ig13;
        if (cs instanceof HG1) {
            hg1 = (HG1) cs;
            int i4 = hg1.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                hg1.W = i4 - Integer.MIN_VALUE;
                Object obj = hg1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = hg1.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (!c4278gG1.a()) {
                        this.h.add(c4278gG1.a.a);
                        return new C4359ga2(v(c4278gG1));
                    }
                    C3707e c3707e = C3707e.a;
                    hg1.Q = this;
                    hg1.R = c4278gG1;
                    hg1.W = 1;
                    obj = C3707e.a.a(2500L, hg1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ig1 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        if (i2 != 3) {
                            if (i2 == 4) {
                                LX2.c(obj);
                            }
                            if (i2 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c4278gG1 = hg1.R;
                            ig13 = hg1.Q;
                            LX2.c(obj);
                            AbstractC7990v62 abstractC7990v62 = (AbstractC7990v62) obj;
                            ig13.q(c4278gG1, abstractC7990v62);
                            return new C4108fa2(AbstractC5894mj.s("Share was pressed once. Never press it again. ", AbstractC3587dV2.b(abstractC7990v62)));
                        }
                        z = hg1.T;
                        mayaAccessibilityService2 = hg1.S;
                        c4278gG12 = hg1.R;
                        ig12 = hg1.Q;
                        LX2.c(obj);
                        String str = c4278gG12.f;
                        ig12.getClass();
                        i3 = i(mayaAccessibilityService2, c4278gG12, str, c4278gG12.g);
                        mayaAccessibilityService = mayaAccessibilityService2;
                        ig1 = ig12;
                        booleanValue = z;
                        c4278gG1 = c4278gG12;
                        File file = W5.a;
                        boolean z3 = i3 != null;
                        boolean p = p(mayaAccessibilityService, c4278gG1);
                        StringBuilder sb = new StringBuilder("SOCIAL reel share found=");
                        sb.append(z3);
                        sb.append(" ime=");
                        sb.append(booleanValue);
                        sb.append(" last_screen=");
                        AbstractC8452wx2.k(sb, p);
                        if (i3 != null) {
                            hg1.Q = null;
                            hg1.R = null;
                            hg1.S = null;
                            hg1.W = 4;
                            obj = ig1.l(mayaAccessibilityService, c4278gG1, "Share button screen pe mila nahi, isliye reel band karke wapas aa gayi.", hg1);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        HashSet hashSet = ig1.h;
                        C5491l62 c5491l62 = c4278gG1.a;
                        hashSet.add(c5491l62.a);
                        W5.c("SOCIAL publish " + c5491l62.a());
                        mayaAccessibilityService.h(i3);
                        hg1.Q = ig1;
                        hg1.R = c4278gG1;
                        hg1.S = null;
                        hg1.W = 5;
                        obj = ig1.e.c(mayaAccessibilityService, c5491l62, true, hg1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ig13 = ig1;
                        AbstractC7990v62 abstractC7990v622 = (AbstractC7990v62) obj;
                        ig13.q(c4278gG1, abstractC7990v622);
                        return new C4108fa2(AbstractC5894mj.s("Share was pressed once. Never press it again. ", AbstractC3587dV2.b(abstractC7990v622)));
                    }
                    c4278gG1 = hg1.R;
                    ig1 = hg1.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    C3707e c3707e2 = C3707e.a;
                    String e = C3707e.e(ig1.a);
                    hg1.Q = null;
                    hg1.R = null;
                    hg1.W = 2;
                    obj = ig1.l(null, c4278gG1, e, hg1);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                String str2 = c4278gG1.f;
                ig1.getClass();
                i3 = i(mayaAccessibilityService, c4278gG1, str2, c4278gG1.g);
                try {
                    List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
                    if (!windows.isEmpty()) {
                        Iterator<T> it = windows.iterator();
                        while (it.hasNext()) {
                            if (((AccessibilityWindowInfo) it.next()).getType() == 2) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    rk1 = Boolean.valueOf(z2);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                booleanValue = ((Boolean) rk1).booleanValue();
                if (i3 == null && booleanValue) {
                    mayaAccessibilityService.performGlobalAction(1);
                    hg1.Q = ig1;
                    hg1.R = c4278gG1;
                    hg1.S = mayaAccessibilityService;
                    hg1.T = booleanValue;
                    hg1.W = 3;
                    if (AbstractC4040fJ2.d(700L, hg1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4278gG12 = c4278gG1;
                    z = booleanValue;
                    ig12 = ig1;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    String str3 = c4278gG12.f;
                    ig12.getClass();
                    i3 = i(mayaAccessibilityService2, c4278gG12, str3, c4278gG12.g);
                    mayaAccessibilityService = mayaAccessibilityService2;
                    ig1 = ig12;
                    booleanValue = z;
                    c4278gG1 = c4278gG12;
                }
                File file2 = W5.a;
                if (i3 != null) {
                }
                boolean p2 = p(mayaAccessibilityService, c4278gG1);
                StringBuilder sb2 = new StringBuilder("SOCIAL reel share found=");
                sb2.append(z3);
                sb2.append(" ime=");
                sb2.append(booleanValue);
                sb2.append(" last_screen=");
                AbstractC8452wx2.k(sb2, p2);
                if (i3 != null) {
                }
            }
        }
        hg1 = new HG1(this, cs);
        Object obj3 = hg1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = hg1.W;
        if (i2 != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj3;
        if (mayaAccessibilityService != null) {
        }
    }

    public final boolean u(MayaAccessibilityService mayaAccessibilityService, Intent intent) {
        Object rk1;
        try {
            try {
                mayaAccessibilityService.startActivity(intent);
                rk1 = C0589Fq2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (SK1.a(rk1) != null) {
                this.a.startActivity(intent);
            }
            return true;
        } catch (Exception e) {
            File file = W5.a;
            W5.c("SOCIAL reel intent refused: ".concat(e.getClass().getSimpleName()));
            return false;
        }
    }
}

package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Pf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1581Pf {
    public static final C1581Pf a = new Object();
    public static final List b = TK.m(new C0022Af("com.google.android.apps.bard", "Gemini", TK.m("Send message", "Send", "Submit")), new C0022Af("com.openai.chatgpt", "ChatGPT", TK.m("Send prompt", "Send message", "Send")));
    public static final AtomicInteger c = new AtomicInteger();

    public static C0022Af b(Context context) {
        Object obj;
        Object rk1;
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            try {
                rk1 = Boolean.valueOf(context.getPackageManager().getLaunchIntentForPackage(((C0022Af) obj).a) != null);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (((Boolean) rk1).booleanValue()) {
                break;
            }
        }
        return (C0022Af) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CS cs, Context context, String str, byte[] bArr) {
        C0958Jf c0958Jf;
        int i;
        String g;
        C1581Pf c1581Pf;
        C0022Af c0022Af;
        Uri uri;
        Context context2;
        String str2;
        C0022Af c0022Af2;
        C1581Pf c1581Pf2;
        C1727Qp1 c1727Qp1;
        String str3;
        C1581Pf c1581Pf3;
        C0022Af c0022Af3;
        C0022Af c0022Af4;
        AbstractC5632lg abstractC5632lg;
        Context context3 = context;
        if (cs instanceof C0958Jf) {
            c0958Jf = (C0958Jf) cs;
            int i2 = c0958Jf.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0958Jf.W = i2 - Integer.MIN_VALUE;
                Object obj = c0958Jf.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0958Jf.W;
                if (i != 0) {
                    LX2.c(obj);
                    C0022Af b2 = b(context);
                    if (b2 == null) {
                        return C0230Cf.a;
                    }
                    g = AbstractC1815Rl1.g("Edit this photo: ", AbstractC1564Pa2.s0(str).toString(), ". Keep the same person, face, pose and framing; change only what is asked.");
                    LV lv = AbstractC7349sY.b;
                    C1166Lf c1166Lf = new C1166Lf(context3, bArr, null);
                    c0958Jf.Q = this;
                    c0958Jf.R = context3;
                    c0958Jf.S = b2;
                    c0958Jf.T = g;
                    c0958Jf.W = 1;
                    Object h = KX2.h(lv, c1166Lf, c0958Jf);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1581Pf = this;
                    c0022Af = b2;
                    obj = h;
                } else if (i == 1) {
                    String str4 = c0958Jf.T;
                    C0022Af c0022Af5 = c0958Jf.S;
                    Context context4 = (Context) c0958Jf.R;
                    c1581Pf = (C1581Pf) c0958Jf.Q;
                    LX2.c(obj);
                    g = str4;
                    context3 = context4;
                    c0022Af = c0022Af5;
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            c0022Af4 = (C0022Af) c0958Jf.Q;
                            LX2.c(obj);
                            return new C0126Bf(c0022Af4.b);
                        }
                        if (i != 4) {
                            if (i == 5) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0022Af3 = c0958Jf.S;
                        str3 = (String) c0958Jf.R;
                        c1581Pf3 = (C1581Pf) c0958Jf.Q;
                        LX2.c(obj);
                        abstractC5632lg = (AbstractC5632lg) obj;
                        if (abstractC5632lg instanceof C4631hg ? true : abstractC5632lg instanceof C5382kg) {
                            return new C0542Ff(c0022Af3.b);
                        }
                        c0958Jf.Q = null;
                        c0958Jf.R = null;
                        c0958Jf.S = null;
                        c0958Jf.W = 5;
                        obj = c1581Pf3.d(c0022Af3, str3, c0958Jf);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    str2 = c0958Jf.T;
                    c0022Af2 = c0958Jf.S;
                    context2 = (Context) c0958Jf.R;
                    C1581Pf c1581Pf4 = (C1581Pf) c0958Jf.Q;
                    LX2.c(obj);
                    c1581Pf2 = c1581Pf4;
                    c1727Qp1 = (C1727Qp1) obj;
                    if (c1727Qp1 != null) {
                        C0438Ef c0438Ef = new C0438Ef(c0022Af2.b, "no_target");
                        W5.c("IMAGE edit app: no share target for an image");
                        return c0438Ef;
                    }
                    C0022Af c0022Af6 = (C0022Af) c1727Qp1.N;
                    Intent intent = (Intent) c1727Qp1.O;
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    if (MayaAccessibilityService.U == null) {
                        C6382og c6382og = C6382og.a;
                        String str5 = c0022Af6.a;
                        c0958Jf.Q = c0022Af6;
                        c0958Jf.R = null;
                        c0958Jf.S = null;
                        c0958Jf.T = null;
                        c0958Jf.W = 3;
                        if (c6382og.c(context2, str5, intent, "edit", c0958Jf) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0022Af4 = c0022Af6;
                        return new C0126Bf(c0022Af4.b);
                    }
                    C6382og c6382og2 = C6382og.a;
                    String str6 = c0022Af6.a;
                    c0958Jf.Q = c1581Pf2;
                    c0958Jf.R = str2;
                    c0958Jf.S = c0022Af6;
                    c0958Jf.T = null;
                    c0958Jf.W = 4;
                    obj = c6382og2.c(context2, str6, intent, "edit", c0958Jf);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str2;
                    c1581Pf3 = c1581Pf2;
                    c0022Af3 = c0022Af6;
                    abstractC5632lg = (AbstractC5632lg) obj;
                    if (abstractC5632lg instanceof C4631hg ? true : abstractC5632lg instanceof C5382kg) {
                    }
                }
                uri = (Uri) obj;
                if (uri != null) {
                    return new C0438Ef(c0022Af.b, "no_file");
                }
                LV lv2 = AbstractC7349sY.b;
                C1062Kf c1062Kf = new C1062Kf(context3, uri, g, null);
                c0958Jf.Q = c1581Pf;
                c0958Jf.R = context3;
                c0958Jf.S = c0022Af;
                c0958Jf.T = g;
                c0958Jf.W = 2;
                obj = KX2.h(lv2, c1062Kf, c0958Jf);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                context2 = context3;
                str2 = g;
                c0022Af2 = c0022Af;
                c1581Pf2 = c1581Pf;
                c1727Qp1 = (C1727Qp1) obj;
                if (c1727Qp1 != null) {
                }
            }
        }
        c0958Jf = new C0958Jf(this, cs);
        Object obj2 = c0958Jf.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0958Jf.W;
        if (i != 0) {
        }
        uri = (Uri) obj2;
        if (uri != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs, Context context, String str) {
        C1269Mf c1269Mf;
        int i;
        C1581Pf c1581Pf;
        C0022Af c0022Af;
        C0022Af c0022Af2;
        AbstractC5632lg abstractC5632lg;
        if (cs instanceof C1269Mf) {
            c1269Mf = (C1269Mf) cs;
            int i2 = c1269Mf.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1269Mf.V = i2 - Integer.MIN_VALUE;
                Object obj = c1269Mf.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1269Mf.V;
                if (i != 0) {
                    LX2.c(obj);
                    C0022Af b2 = b(context);
                    if (b2 == null) {
                        return C0230Cf.a;
                    }
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    if (MayaAccessibilityService.U == null) {
                        C6382og c6382og = C6382og.a;
                        String str2 = b2.a;
                        c1269Mf.Q = b2;
                        c1269Mf.V = 1;
                        if (c6382og.b(context, str2, "image", c1269Mf) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0022Af2 = b2;
                        return new C0126Bf(c0022Af2.b);
                    }
                    C6382og c6382og2 = C6382og.a;
                    String str3 = b2.a;
                    c1269Mf.Q = this;
                    c1269Mf.R = str;
                    c1269Mf.S = b2;
                    c1269Mf.V = 2;
                    Object b3 = c6382og2.b(context, str3, "image", c1269Mf);
                    if (b3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1581Pf = this;
                    c0022Af = b2;
                    obj = b3;
                    abstractC5632lg = (AbstractC5632lg) obj;
                    if (abstractC5632lg instanceof C4631hg ? true : abstractC5632lg instanceof C5382kg) {
                    }
                } else {
                    if (i == 1) {
                        c0022Af2 = (C0022Af) c1269Mf.Q;
                        LX2.c(obj);
                        return new C0126Bf(c0022Af2.b);
                    }
                    if (i == 2) {
                        c0022Af = c1269Mf.S;
                        str = c1269Mf.R;
                        c1581Pf = (C1581Pf) c1269Mf.Q;
                        LX2.c(obj);
                        abstractC5632lg = (AbstractC5632lg) obj;
                        if (abstractC5632lg instanceof C4631hg ? true : abstractC5632lg instanceof C5382kg) {
                            return new C0542Ff(c0022Af.b);
                        }
                        c1581Pf.getClass();
                        String s = AbstractC5894mj.s("Create an image: ", AbstractC1564Pa2.s0(str).toString());
                        c1269Mf.Q = null;
                        c1269Mf.R = null;
                        c1269Mf.S = null;
                        c1269Mf.V = 3;
                        obj = c1581Pf.d(c0022Af, s, c1269Mf);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                    }
                }
                return obj;
            }
        }
        c1269Mf = new C1269Mf(this, cs);
        Object obj2 = c1269Mf.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1269Mf.V;
        if (i != 0) {
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0150 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(C0022Af c0022Af, String str, CS cs) {
        C1373Nf c1373Nf;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        int i2;
        int i3;
        Object obj;
        String str2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C0022Af c0022Af2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str3;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo r;
        MayaAccessibilityService mayaAccessibilityService3;
        C0022Af c0022Af3;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        C0022Af c0022Af4 = c0022Af;
        if (cs instanceof C1373Nf) {
            c1373Nf = (C1373Nf) cs;
            int i4 = c1373Nf.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1373Nf.W = i4 - Integer.MIN_VALUE;
                Object obj2 = c1373Nf.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1373Nf.W;
                if (i != 0) {
                    LX2.c(obj2);
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                    mayaAccessibilityService = MayaAccessibilityService.U;
                    if (mayaAccessibilityService == null) {
                        return new C0126Bf(c0022Af4.b);
                    }
                    C1477Of c1477Of = new C1477Of(mayaAccessibilityService, 0);
                    c1373Nf.Q = c0022Af4;
                    c1373Nf.R = str;
                    c1373Nf.S = mayaAccessibilityService;
                    c1373Nf.W = 1;
                    i2 = 2;
                    i3 = 3;
                    Object a0 = mayaAccessibilityService.a0(8000L, 250L, c1477Of, c1373Nf);
                    if (a0 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = a0;
                    str2 = str;
                } else if (i == 1) {
                    MayaAccessibilityService mayaAccessibilityService5 = c1373Nf.S;
                    str2 = (String) c1373Nf.R;
                    C0022Af c0022Af5 = c1373Nf.Q;
                    LX2.c(obj2);
                    i2 = 2;
                    i3 = 3;
                    mayaAccessibilityService = mayaAccessibilityService5;
                    c0022Af4 = c0022Af5;
                    obj = obj2;
                } else if (i == 2) {
                    accessibilityNodeInfo2 = c1373Nf.T;
                    mayaAccessibilityService2 = c1373Nf.S;
                    str3 = (String) c1373Nf.R;
                    c0022Af2 = c1373Nf.Q;
                    LX2.c(obj2);
                    i3 = 3;
                    r = mayaAccessibilityService2.r();
                    if (r == null) {
                        r = accessibilityNodeInfo2;
                    }
                    c1373Nf.Q = c0022Af2;
                    c1373Nf.R = str3;
                    c1373Nf.S = mayaAccessibilityService2;
                    c1373Nf.T = accessibilityNodeInfo2;
                    c1373Nf.W = i3;
                    obj2 = mayaAccessibilityService2.R(r, str3, c1373Nf);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (!((Boolean) obj2).booleanValue()) {
                    }
                    c1373Nf.Q = c0022Af2;
                    c1373Nf.R = mayaAccessibilityService2;
                    c1373Nf.S = null;
                    c1373Nf.T = null;
                    c1373Nf.W = 4;
                    if (AbstractC4040fJ2.d(400L, c1373Nf) == enumC7579tT) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mayaAccessibilityService3 = (MayaAccessibilityService) c1373Nf.R;
                            c0022Af3 = c1373Nf.Q;
                            LX2.c(obj2);
                            accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj2;
                            if (accessibilityNodeInfo3 != null && mayaAccessibilityService3.h(accessibilityNodeInfo3)) {
                            }
                            return new C0646Gf(c0022Af3.b);
                        }
                        mayaAccessibilityService3 = (MayaAccessibilityService) c1373Nf.R;
                        C0022Af c0022Af6 = c1373Nf.Q;
                        LX2.c(obj2);
                        c0022Af3 = c0022Af6;
                        D1 d1 = new D1(5, c0022Af3, mayaAccessibilityService3);
                        c1373Nf.Q = c0022Af3;
                        c1373Nf.R = mayaAccessibilityService3;
                        c1373Nf.W = 5;
                        MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.U;
                        obj2 = mayaAccessibilityService3.a0(3000L, 250L, d1, c1373Nf);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj2;
                        return accessibilityNodeInfo3 != null ? new C0646Gf(c0022Af3.b) : new C0750Hf(c0022Af3.b);
                    }
                    accessibilityNodeInfo2 = c1373Nf.T;
                    mayaAccessibilityService2 = c1373Nf.S;
                    str3 = (String) c1373Nf.R;
                    c0022Af2 = c1373Nf.Q;
                    LX2.c(obj2);
                    if (!((Boolean) obj2).booleanValue()) {
                        AccessibilityNodeInfo r2 = mayaAccessibilityService2.r();
                        if (r2 != null) {
                            accessibilityNodeInfo2 = r2;
                        }
                        if (!MayaAccessibilityService.Q(accessibilityNodeInfo2, str3)) {
                            return new C0334Df(c0022Af2.b);
                        }
                    }
                    c1373Nf.Q = c0022Af2;
                    c1373Nf.R = mayaAccessibilityService2;
                    c1373Nf.S = null;
                    c1373Nf.T = null;
                    c1373Nf.W = 4;
                    if (AbstractC4040fJ2.d(400L, c1373Nf) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    c0022Af3 = c0022Af2;
                    D1 d12 = new D1(5, c0022Af3, mayaAccessibilityService3);
                    c1373Nf.Q = c0022Af3;
                    c1373Nf.R = mayaAccessibilityService3;
                    c1373Nf.W = 5;
                    MayaAccessibilityService mayaAccessibilityService62 = MayaAccessibilityService.U;
                    obj2 = mayaAccessibilityService3.a0(3000L, 250L, d12, c1373Nf);
                    if (obj2 == enumC7579tT) {
                    }
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj2;
                    if (accessibilityNodeInfo3 != null) {
                    }
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo != null) {
                    return new C0334Df(c0022Af4.b);
                }
                mayaAccessibilityService.h(accessibilityNodeInfo);
                c1373Nf.Q = c0022Af4;
                c1373Nf.R = str2;
                c1373Nf.S = mayaAccessibilityService;
                c1373Nf.T = accessibilityNodeInfo;
                c1373Nf.W = i2;
                if (AbstractC4040fJ2.d(400L, c1373Nf) == enumC7579tT) {
                    return enumC7579tT;
                }
                c0022Af2 = c0022Af4;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                str3 = str2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                r = mayaAccessibilityService2.r();
                if (r == null) {
                }
                c1373Nf.Q = c0022Af2;
                c1373Nf.R = str3;
                c1373Nf.S = mayaAccessibilityService2;
                c1373Nf.T = accessibilityNodeInfo2;
                c1373Nf.W = i3;
                obj2 = mayaAccessibilityService2.R(r, str3, c1373Nf);
                if (obj2 == enumC7579tT) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                c1373Nf.Q = c0022Af2;
                c1373Nf.R = mayaAccessibilityService2;
                c1373Nf.S = null;
                c1373Nf.T = null;
                c1373Nf.W = 4;
                if (AbstractC4040fJ2.d(400L, c1373Nf) == enumC7579tT) {
                }
            }
        }
        c1373Nf = new C1373Nf(this, cs);
        Object obj22 = c1373Nf.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1373Nf.W;
        if (i != 0) {
        }
        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo != null) {
        }
    }
}

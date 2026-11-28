package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class E62 {
    public final Context a;

    public E62(Context context) {
        this.a = context;
    }

    public static /* synthetic */ Object e(E62 e62, Uri uri, C5491l62 c5491l62, String str, DS ds, int i) {
        if ((i & 4) != 0) {
            str = "";
        }
        return e62.d(uri, c5491l62, str, (i & 8) != 0, ds);
    }

    public static String g(C5491l62 c5491l62) {
        String a;
        String str;
        String str2;
        int i = c5491l62.b;
        EnumC7197rw1 enumC7197rw1 = c5491l62.a;
        if (i == 3) {
            a = c5491l62.a();
            str = enumC7197rw1.O;
            str2 = " app shows its feed, profile or reels, OR a posting / uploading / processing / finishing-up indicator (that counts as shared). Answer NO only if the reel editor or the 'New reel' / description screen is sitting idle waiting for the user to press something, or a question with choices is shown.";
        } else {
            a = c5491l62.a();
            str = enumC7197rw1.O;
            str2 = " app shows its feed/stories, OR a sharing / posting / processing / uploading indicator (that counts as shared). Answer NO only if the story editor is sitting idle waiting for the user to press something, or a question with choices is shown.";
        }
        return AT0.i("The ", a, " has been shared or is being shared: the ", str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AccessibilityNodeInfo h(MayaAccessibilityService mayaAccessibilityService, C5491l62 c5491l62, List list) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object obj;
        Iterator it = list.iterator();
        do {
            accessibilityNodeInfo = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            List list2 = C5491l62.j;
            if (!CP0.b(str)) {
                c5491l62.getClass();
                EnumC7197rw1 enumC7197rw1 = EnumC7197rw1.Q;
                EnumC7197rw1 enumC7197rw12 = c5491l62.a;
                if (enumC7197rw12 == enumC7197rw1) {
                    Iterator it2 = mayaAccessibilityService.n(enumC7197rw12.N + ":id/" + str).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (mayaAccessibilityService.y((AccessibilityNodeInfo) next)) {
                            accessibilityNodeInfo = next;
                            break;
                        }
                    }
                    accessibilityNodeInfo = accessibilityNodeInfo;
                } else {
                    Iterator it3 = mayaAccessibilityService.z(str).iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        C4831iT0 c4831iT0 = (C4831iT0) obj;
                        if (MayaAccessibilityService.A(c4831iT0.a).equalsIgnoreCase(AbstractC1564Pa2.s0(str).toString())) {
                            List list3 = C5491l62.j;
                            if (!CP0.b(MayaAccessibilityService.A(c4831iT0.a))) {
                                break;
                            }
                        }
                    }
                    C4831iT0 c4831iT02 = (C4831iT0) obj;
                    if (c4831iT02 != null) {
                        accessibilityNodeInfo = c4831iT02.a;
                    }
                }
            }
        } while (accessibilityNodeInfo == null);
        return accessibilityNodeInfo;
    }

    public static boolean i(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object obj;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Iterator it = mayaAccessibilityService.z(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C4831iT0 c4831iT0 = (C4831iT0) obj;
            if (MayaAccessibilityService.A(c4831iT0.a).equalsIgnoreCase(str)) {
                List list = C5491l62.j;
                if (!CP0.b(MayaAccessibilityService.A(c4831iT0.a))) {
                    break;
                }
            }
        }
        C4831iT0 c4831iT02 = (C4831iT0) obj;
        if (c4831iT02 == null || (accessibilityNodeInfo = c4831iT02.a) == null) {
            return false;
        }
        return mayaAccessibilityService.h(accessibilityNodeInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MayaAccessibilityService mayaAccessibilityService, C5491l62 c5491l62, CS cs) {
        C8240w62 c8240w62;
        int i;
        if (cs instanceof C8240w62) {
            c8240w62 = (C8240w62) cs;
            int i2 = c8240w62.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8240w62.S = i2 - Integer.MIN_VALUE;
                Object obj = c8240w62.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8240w62.S;
                if (i != 0) {
                    LX2.c(obj);
                    C8490x62 c8490x62 = new C8490x62(this, mayaAccessibilityService, c5491l62, null);
                    c8240w62.S = 1;
                    obj = AbstractC6067nP2.e(45000L, c8490x62, c8240w62);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Boolean bool = (Boolean) obj;
                return Boolean.valueOf(bool == null ? bool.booleanValue() : false);
            }
        }
        c8240w62 = new C8240w62(this, cs);
        Object obj2 = c8240w62.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8240w62.S;
        if (i != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        return Boolean.valueOf(bool2 == null ? bool2.booleanValue() : false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, C5491l62 c5491l62, CS cs) {
        C8990z62 c8990z62;
        int i;
        E62 e62;
        MayaAccessibilityService mayaAccessibilityService2;
        Iterator it;
        C5491l62 c5491l622;
        if (cs instanceof C8990z62) {
            c8990z62 = (C8990z62) cs;
            int i2 = c8990z62.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8990z62.W = i2 - Integer.MIN_VALUE;
                Object obj = c8990z62.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8990z62.W;
                if (i != 0) {
                    LX2.c(obj);
                    Iterator it2 = c5491l62.f.iterator();
                    e62 = this;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    it = it2;
                    c5491l622 = c5491l62;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = c8990z62.T;
                    C5491l62 c5491l623 = c8990z62.S;
                    MayaAccessibilityService mayaAccessibilityService3 = c8990z62.R;
                    e62 = c8990z62.Q;
                    LX2.c(obj);
                    c5491l622 = c5491l623;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                }
                while (it.hasNext()) {
                    String str = (String) it.next();
                    List singletonList = Collections.singletonList(str);
                    e62.getClass();
                    AccessibilityNodeInfo h = h(mayaAccessibilityService2, c5491l622, singletonList);
                    if (h != null) {
                        mayaAccessibilityService2.h(h);
                        File file = W5.a;
                        IB0.l("SOCIAL cleared '", str, "' on ", c5491l622.a());
                        c8990z62.Q = e62;
                        c8990z62.R = mayaAccessibilityService2;
                        c8990z62.S = c5491l622;
                        c8990z62.T = it;
                        c8990z62.W = 1;
                        if (AbstractC4040fJ2.d(700L, c8990z62) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
                return C0589Fq2.a;
            }
        }
        c8990z62 = new C8990z62(this, cs);
        Object obj2 = c8990z62.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8990z62.W;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return C0589Fq2.a;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0024. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x031b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0144 A[Catch: all -> 0x0152, LOOP:1: B:24:0x013e->B:26:0x0144, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0152, blocks: (B:23:0x0133, B:24:0x013e, B:26:0x0144), top: B:22:0x0133 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0178 A[LOOP:2: B:32:0x0172->B:34:0x0178, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021f  */
    /* JADX WARN: Type inference failed for: r1v15, types: [RK1] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v46, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:146:0x055d -> B:12:0x0564). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object c(com.getmaya.android.automation.MayaAccessibilityService r27, defpackage.C5491l62 r28, boolean r29, defpackage.CS r30) {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.E62.c(com.getmaya.android.automation.MayaAccessibilityService, l62, boolean, CS):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:53|54|55|56|57|(1:59)|60|61|(1:63)(3:64|65|(3:67|68|(2:70|71)(2:72|(1:74)(3:75|31|(3:39|23|(2:25|26)(4:27|(1:29)|14|(2:16|17)(2:18|(1:20)(1:12))))(2:35|(1:37)(4:38|22|23|(0)(0))))))(6:76|(1:78)|41|42|43|(3:83|68|(0)(0))(0)))) */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x022c, code lost:
    
        r9 = defpackage.W5.a;
        defpackage.IB0.l("SOCIAL intent failed ", r13.a(), ": ", r0.getMessage());
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0028. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a2 A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:57:0x018a, B:59:0x01a2, B:60:0x01ab), top: B:56:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00d7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0226 -> B:41:0x0229). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x022c -> B:42:0x022a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Uri uri, C5491l62 c5491l62, String str, boolean z, CS cs) {
        B62 b62;
        String str2;
        Object a;
        E62 e62;
        C5491l62 c5491l622;
        boolean z2;
        Uri uri2;
        MayaAccessibilityService mayaAccessibilityService;
        Uri uri3;
        E62 e622;
        String str3;
        C5491l62 c5491l623;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        int i3;
        String str4;
        boolean z5;
        MayaAccessibilityService mayaAccessibilityService3;
        E62 e623;
        int i4;
        Object a2;
        E62 e624;
        C5491l62 c5491l624;
        C5491l62 c5491l625;
        AccessibilityNodeInfo accessibilityNodeInfo;
        if (cs instanceof B62) {
            b62 = (B62) cs;
            int i5 = b62.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                b62.a0 = i5 - Integer.MIN_VALUE;
                Object obj = b62.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i6 = 2;
                int i7 = 0;
                int i8 = 1;
                switch (b62.a0) {
                    case 0:
                        LX2.c(obj);
                        File file = W5.a;
                        YK1.d("SOCIAL start ", c5491l62.a());
                        try {
                            this.a.getPackageManager().getPackageInfo(c5491l62.a.N, 0);
                            if (!WZ2.a(this.a)) {
                                return new C6741q62(c5491l62, "Phone lock hai — pehle unlock karo.");
                            }
                            C3707e c3707e = C3707e.a;
                            b62.Q = this;
                            b62.R = uri;
                            b62.S = c5491l62;
                            str2 = str;
                            b62.T = str2;
                            b62.V = z;
                            b62.a0 = 1;
                            a = C3707e.a.a(2500L, b62);
                            if (a == enumC7579tT) {
                                return enumC7579tT;
                            }
                            e62 = this;
                            c5491l622 = c5491l62;
                            z2 = z;
                            uri2 = uri;
                            obj = a;
                            mayaAccessibilityService = (MayaAccessibilityService) obj;
                            if (mayaAccessibilityService != null) {
                                C3707e c3707e2 = C3707e.a;
                                return new C6741q62(c5491l622, C3707e.e(e62.a));
                            }
                            if (c5491l622.c == null) {
                                return new C7240s62(c5491l622, "Is Instagram version me feed post ka koi seedha rasta nahi hai.");
                            }
                            uri3 = uri2;
                            e622 = e62;
                            str3 = str2;
                            c5491l623 = c5491l622;
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            z3 = z2;
                            i = 1;
                            if (i < 4) {
                                String str5 = c5491l623.a.N;
                                b62.Q = e622;
                                b62.R = uri3;
                                b62.S = c5491l623;
                                b62.T = str3;
                                b62.U = mayaAccessibilityService2;
                                b62.V = z3;
                                b62.W = i7;
                                b62.X = i;
                                b62.a0 = i6;
                                e622.getClass();
                                C3707e c3707e3 = C3707e.a;
                                MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.U;
                                if (mayaAccessibilityService5 != null) {
                                    mayaAccessibilityService5.performGlobalAction(i6);
                                }
                                MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService2;
                                Object d = AbstractC4040fJ2.d(900L, b62);
                                if (d != enumC7579tT) {
                                    d = C0589Fq2.a;
                                }
                                if (d == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                mayaAccessibilityService2 = mayaAccessibilityService6;
                                i2 = i7;
                                z4 = z3;
                                i4 = i;
                                e622.getClass();
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("image/*");
                                intent.putExtra("android.intent.extra.STREAM", uri3);
                                if (((AbstractC2396Xa2.p(str3) ? 1 : 0) ^ i8) != 0) {
                                    intent.putExtra("android.intent.extra.TEXT", str3);
                                }
                                intent.setClassName(c5491l623.a.N, c5491l623.c);
                                intent.addFlags(i8);
                                intent.addFlags(268435456);
                                e622.a.startActivity(intent);
                                b62.Q = e622;
                                b62.R = uri3;
                                b62.S = c5491l623;
                                b62.T = str3;
                                b62.U = mayaAccessibilityService2;
                                b62.V = z4;
                                b62.W = i2;
                                b62.X = i4;
                                b62.a0 = 3;
                                a2 = e622.a(mayaAccessibilityService2, c5491l623, b62);
                                if (a2 != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                obj = a2;
                                i3 = i4;
                                if (((Boolean) obj).booleanValue()) {
                                    File file2 = W5.a;
                                    W5.c("SOCIAL composer miss " + c5491l623.a() + " try=" + i3);
                                    b62.Q = e622;
                                    b62.R = uri3;
                                    b62.S = c5491l623;
                                    b62.T = str3;
                                    b62.U = mayaAccessibilityService2;
                                    b62.V = z4;
                                    b62.W = i2;
                                    b62.X = i3;
                                    b62.a0 = 4;
                                    if (AbstractC4040fJ2.d(i3 * 2000, b62) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    i4 = i3;
                                    i = i4 + 1;
                                    z3 = z4;
                                    i6 = 2;
                                    i8 = 1;
                                    i7 = i2;
                                    if (i < 4) {
                                        str4 = str3;
                                        if (i7 != 0) {
                                        }
                                    }
                                } else {
                                    z3 = z4;
                                    i7 = i8;
                                    str4 = str3;
                                    if (i7 != 0) {
                                        return new AbstractC7990v62(c5491l623);
                                    }
                                    b62.Q = e622;
                                    b62.R = c5491l623;
                                    b62.S = str4;
                                    b62.T = mayaAccessibilityService2;
                                    b62.U = null;
                                    b62.V = z3;
                                    b62.a0 = 5;
                                    if (e622.b(mayaAccessibilityService2, c5491l623, b62) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    z5 = z3;
                                    mayaAccessibilityService3 = mayaAccessibilityService2;
                                    e623 = e622;
                                    if ((!AbstractC2396Xa2.p(str4)) || c5491l623.h) {
                                        e624 = e623;
                                        c5491l624 = c5491l623;
                                        if (c5491l624.d != 2) {
                                            return new C7240s62(c5491l624, "Photo lag gayi hai, bas aakhri button screen pe daba do.");
                                        }
                                        b62.Q = e624;
                                        b62.R = c5491l624;
                                        b62.S = mayaAccessibilityService3;
                                        b62.T = null;
                                        b62.V = z5;
                                        b62.a0 = 7;
                                        e624.getClass();
                                        obj = AbstractC6067nP2.e(6000L, new C8740y62(e624, mayaAccessibilityService3, c5491l624, null), b62);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                                        if (accessibilityNodeInfo != null) {
                                            return new C7240s62(c5491l624, "Share button screen pe mila nahi.");
                                        }
                                        File file3 = W5.a;
                                        W5.c("SOCIAL publish " + c5491l624.a());
                                        mayaAccessibilityService3.h(accessibilityNodeInfo);
                                        b62.Q = null;
                                        b62.R = null;
                                        b62.S = null;
                                        b62.a0 = 8;
                                        obj = e624.c(mayaAccessibilityService3, c5491l624, z5, b62);
                                        return obj == enumC7579tT ? enumC7579tT : obj;
                                    }
                                    b62.Q = e623;
                                    b62.R = c5491l623;
                                    b62.S = mayaAccessibilityService3;
                                    b62.T = null;
                                    b62.V = z5;
                                    b62.a0 = 6;
                                    if (e623.j(mayaAccessibilityService3, c5491l623, str4, b62) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5491l625 = c5491l623;
                                    c5491l624 = c5491l625;
                                    e624 = e623;
                                    if (c5491l624.d != 2) {
                                    }
                                }
                            }
                        } catch (Exception unused) {
                            return new AbstractC7990v62(c5491l62);
                        }
                        break;
                    case 1:
                        z2 = b62.V;
                        str2 = (String) b62.T;
                        c5491l622 = (C5491l62) b62.S;
                        uri2 = (Uri) b62.R;
                        e62 = b62.Q;
                        LX2.c(obj);
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        i = b62.X;
                        i2 = b62.W;
                        z4 = b62.V;
                        mayaAccessibilityService2 = b62.U;
                        str3 = (String) b62.T;
                        c5491l623 = (C5491l62) b62.S;
                        uri3 = (Uri) b62.R;
                        e622 = b62.Q;
                        LX2.c(obj);
                        i4 = i;
                        e622.getClass();
                        Intent intent2 = new Intent("android.intent.action.SEND");
                        intent2.setType("image/*");
                        intent2.putExtra("android.intent.extra.STREAM", uri3);
                        if (((AbstractC2396Xa2.p(str3) ? 1 : 0) ^ i8) != 0) {
                        }
                        intent2.setClassName(c5491l623.a.N, c5491l623.c);
                        intent2.addFlags(i8);
                        intent2.addFlags(268435456);
                        e622.a.startActivity(intent2);
                        b62.Q = e622;
                        b62.R = uri3;
                        b62.S = c5491l623;
                        b62.T = str3;
                        b62.U = mayaAccessibilityService2;
                        b62.V = z4;
                        b62.W = i2;
                        b62.X = i4;
                        b62.a0 = 3;
                        a2 = e622.a(mayaAccessibilityService2, c5491l623, b62);
                        if (a2 != enumC7579tT) {
                        }
                        break;
                    case 3:
                        i3 = b62.X;
                        i2 = b62.W;
                        z4 = b62.V;
                        mayaAccessibilityService2 = b62.U;
                        str3 = (String) b62.T;
                        c5491l623 = (C5491l62) b62.S;
                        uri3 = (Uri) b62.R;
                        e622 = b62.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 4:
                        i3 = b62.X;
                        i2 = b62.W;
                        z4 = b62.V;
                        mayaAccessibilityService2 = b62.U;
                        str3 = (String) b62.T;
                        c5491l623 = (C5491l62) b62.S;
                        uri3 = (Uri) b62.R;
                        e622 = b62.Q;
                        LX2.c(obj);
                        i4 = i3;
                        i = i4 + 1;
                        z3 = z4;
                        i6 = 2;
                        i8 = 1;
                        i7 = i2;
                        if (i < 4) {
                        }
                        break;
                    case 5:
                        z5 = b62.V;
                        mayaAccessibilityService3 = (MayaAccessibilityService) b62.T;
                        str4 = (String) b62.S;
                        C5491l62 c5491l626 = (C5491l62) b62.R;
                        E62 e625 = b62.Q;
                        LX2.c(obj);
                        c5491l623 = c5491l626;
                        e623 = e625;
                        if (!AbstractC2396Xa2.p(str4)) {
                            break;
                        }
                        e624 = e623;
                        c5491l624 = c5491l623;
                        if (c5491l624.d != 2) {
                        }
                        break;
                    case 6:
                        z5 = b62.V;
                        mayaAccessibilityService3 = (MayaAccessibilityService) b62.S;
                        c5491l625 = (C5491l62) b62.R;
                        e623 = b62.Q;
                        LX2.c(obj);
                        c5491l624 = c5491l625;
                        e624 = e623;
                        if (c5491l624.d != 2) {
                        }
                        break;
                    case 7:
                        z5 = b62.V;
                        mayaAccessibilityService3 = (MayaAccessibilityService) b62.S;
                        c5491l624 = (C5491l62) b62.R;
                        e624 = b62.Q;
                        LX2.c(obj);
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                        }
                        break;
                    case 8:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        b62 = new B62(this, cs);
        Object obj2 = b62.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i62 = 2;
        int i72 = 0;
        int i82 = 1;
        switch (b62.a0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0086 -> B:10:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Uri uri, ArrayList arrayList, String str, CS cs) {
        C62 c62;
        int i;
        E62 e62;
        Uri uri2;
        Collection collection;
        String str2;
        Iterator it;
        if (cs instanceof C62) {
            c62 = (C62) cs;
            int i2 = c62.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c62.Y = i2 - Integer.MIN_VALUE;
                Object obj = c62.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c62.Y;
                if (i != 0) {
                    LX2.c(obj);
                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    e62 = this;
                    uri2 = uri;
                    collection = arrayList2;
                    str2 = str;
                    it = it2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    collection = c62.V;
                    Iterator it3 = c62.U;
                    Collection collection2 = c62.T;
                    String str3 = c62.S;
                    Uri uri3 = c62.R;
                    E62 e622 = c62.Q;
                    LX2.c(obj);
                    Iterator it4 = it3;
                    uri2 = uri3;
                    Object e = obj;
                    collection.add((AbstractC7990v62) e);
                    collection = collection2;
                    it = it4;
                    str2 = str3;
                    e62 = e622;
                    if (it.hasNext()) {
                        C5491l62 c5491l62 = (C5491l62) it.next();
                        c62.Q = e62;
                        c62.R = uri2;
                        c62.S = str2;
                        Collection collection3 = collection;
                        c62.T = collection3;
                        c62.U = it;
                        c62.V = collection3;
                        c62.Y = 1;
                        e = e(e62, uri2, c5491l62, str2, c62, 8);
                        if (e == enumC7579tT) {
                            return enumC7579tT;
                        }
                        e622 = e62;
                        str3 = str2;
                        it4 = it;
                        collection2 = collection;
                        collection.add((AbstractC7990v62) e);
                        collection = collection2;
                        it = it4;
                        str2 = str3;
                        e62 = e622;
                        if (it.hasNext()) {
                            return (List) collection;
                        }
                    }
                }
            }
        }
        c62 = new C62(this, cs);
        Object obj2 = c62.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c62.Y;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(MayaAccessibilityService mayaAccessibilityService, C5491l62 c5491l62, String str, CS cs) {
        D62 d62;
        int i;
        AccessibilityNodeInfo r;
        if (cs instanceof D62) {
            d62 = (D62) cs;
            int i2 = d62.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d62.U = i2 - Integer.MIN_VALUE;
                Object obj = d62.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = d62.U;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    AccessibilityNodeInfo h = h(mayaAccessibilityService, c5491l62, c5491l62.g);
                    if (h == null) {
                        return c0589Fq2;
                    }
                    mayaAccessibilityService.h(h);
                    d62.Q = mayaAccessibilityService;
                    d62.R = str;
                    d62.U = 1;
                    if (AbstractC4040fJ2.d(700L, d62) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        d62.U = 3;
                        return AbstractC4040fJ2.d(700L, d62) != enumC7579tT ? enumC7579tT : c0589Fq2;
                    }
                    str = d62.R;
                    mayaAccessibilityService = d62.Q;
                    LX2.c(obj);
                }
                r = mayaAccessibilityService.r();
                if (r != null) {
                    return c0589Fq2;
                }
                d62.Q = null;
                d62.R = null;
                d62.U = 2;
                if (mayaAccessibilityService.R(r, str, d62) == enumC7579tT) {
                    return enumC7579tT;
                }
                d62.U = 3;
                if (AbstractC4040fJ2.d(700L, d62) != enumC7579tT) {
                }
            }
        }
        d62 = new D62(this, cs);
        Object obj2 = d62.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = d62.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        r = mayaAccessibilityService.r();
        if (r != null) {
        }
    }
}

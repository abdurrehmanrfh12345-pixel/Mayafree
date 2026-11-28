package com.getmaya.android.automation;

import android.app.Notification;
import android.app.Person;
import android.app.RemoteInput;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import defpackage.AbstractC0515Ey0;
import defpackage.AbstractC1564Pa2;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC6140ni;
import defpackage.AbstractC7291sJ1;
import defpackage.AbstractC7835uU1;
import defpackage.C0556Fi1;
import defpackage.C0938Ja;
import defpackage.C0966Jh;
import defpackage.C0974Jj;
import defpackage.C1310Mp0;
import defpackage.C1369Ne;
import defpackage.C1493Oj;
import defpackage.C1727Qp1;
import defpackage.C3534dI1;
import defpackage.C3886ei;
import defpackage.C4528hG0;
import defpackage.C5118jc2;
import defpackage.C6534pH1;
import defpackage.C7041rJ1;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC1167Lf0;
import defpackage.K31;
import defpackage.KX2;
import defpackage.MC2;
import defpackage.NC2;
import defpackage.RK1;
import defpackage.SK;
import defpackage.TK;
import defpackage.TX2;
import defpackage.YK;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/automation/MayaNotificationListener;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "Mp0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MayaNotificationListener extends NotificationListenerService {
    public static volatile InterfaceC0543Ff0 N;
    public static volatile InterfaceC1167Lf0 O;
    public static volatile InterfaceC0543Ff0 P;
    public static volatile C1727Qp1 R;
    public static volatile MayaNotificationListener Y;
    public static volatile boolean Z;
    public static volatile long a0;
    public static final Set Q = AbstractC7835uU1.h("com.whatsapp", "com.whatsapp.w4b", "org.telegram.messenger", "com.google.android.apps.messaging", "com.android.mms", "com.google.android.dialer", "com.android.dialer", "com.samsung.android.dialer", "com.instagram.android", "org.thoughtcrime.securesms");
    public static final List S = TK.m("incoming call", "ongoing call", "call in progress", "calling", "missed call", "dialing", "unknown", "private number", "no caller id", "tap to return to call", "voice call", "video call");
    public static final C3886ei T = new C3886ei();
    public static final C3886ei U = new C3886ei();
    public static final C3886ei V = new C3886ei();
    public static final LinkedHashMap W = new LinkedHashMap();
    public static final LinkedHashMap X = new LinkedHashMap();
    public static final Set b0 = AbstractC7835uU1.h("new message", "new messages", "message", "messages", "checking for new messages", "you may have new messages", "sending message", "waiting for messages", "waiting for message", "naya message", "naye message");

    public final C1369Ne a(StatusBarNotification statusBarNotification, String str, String str2, String str3) {
        Object rk1;
        Notification notification = statusBarNotification.getNotification();
        try {
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            rk1 = Boolean.valueOf(getCurrentRanking().getRanking(statusBarNotification.getKey(), ranking) && ranking.getImportance() < 3);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return new C1369Ne(statusBarNotification.getPackageName(), str, str2, str3, statusBarNotification.getPostTime(), statusBarNotification.isOngoing(), (notification.flags & 512) != 0, ((Boolean) rk1).booleanValue(), notification.category);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:111|(3:113|(1:(2:172|173)(4:115|(3:117|(1:(2:119|(2:122|123)(1:121))(2:169|170))|(2:125|(1:128)(1:127)))|171|(0)(0)))|(8:130|(1:132)(1:168)|133|(1:167)|139|(3:141|(1:143)|144)(1:(1:(1:166)(1:165))(1:161))|145|303))|174|33e|(4:182|(4:186|(3:318|(1:320)(1:353)|(3:322|(3:342|(3:344|(1:346)(1:351)|(1:350))|352)|(4:329|(1:331)(1:341)|332|(2:334|(1:(2:337|(1:339)))))))|188|(11:190|(1:192)|193|194|195|(3:306|(1:308)(1:314)|(2:310|311))|197|198|(1:200)|201|468))|354|(0))|355|(0)|193|194|195|(0)|197|198|(0)|201|468) */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x04af, code lost:
    
        if (r6.c == r0.longValue()) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0455, code lost:
    
        if (r16 > 0) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0442, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0458, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x041d, code lost:
    
        if (r4.equalsIgnoreCase(r3) == false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03dd, code lost:
    
        r3 = r3.getName();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0232 A[LOOP:3: B:114:0x020f->B:127:0x0232, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0235 A[EDGE_INSN: B:128:0x0235->B:129:0x0235 BREAK  A[LOOP:3: B:114:0x020f->B:127:0x0232], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0469 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04b8 A[Catch: all -> 0x0490, TryCatch #7 {all -> 0x0490, blocks: (B:204:0x0469, B:205:0x0471, B:207:0x0477, B:209:0x0486, B:216:0x049b, B:222:0x04b8, B:224:0x04bc, B:285:0x04c3, B:297:0x04a5), top: B:203:0x0469 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0437 A[Catch: all -> 0x0442, TryCatch #2 {all -> 0x0442, blocks: (B:195:0x042d, B:306:0x0437, B:308:0x043f, B:310:0x0447), top: B:194:0x042d }] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ei, java.util.AbstractList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(StatusBarNotification statusBarNotification, boolean z) {
        boolean z2;
        boolean z3;
        Object rk1;
        ?? r7;
        Object obj;
        Bundle bundle;
        boolean z4;
        Object obj2;
        boolean z5;
        String obj3;
        Parcelable[] parcelableArray;
        boolean z6;
        String str;
        CharSequence name;
        Notification.Action action;
        String str2;
        C7041rJ1 c7041rJ1;
        boolean z7;
        boolean z8;
        boolean z9;
        Object obj4;
        Bundle bundle2 = statusBarNotification.getNotification().extras;
        CharSequence charSequence = bundle2.getCharSequence("android.title");
        String obj5 = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence2 = bundle2.getCharSequence("android.text");
        String obj6 = charSequence2 != null ? charSequence2.toString() : null;
        if (TX2.b(statusBarNotification.getNotification().category, "call")) {
            Iterator it = TK.m(obj5, obj6).iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    obj4 = null;
                    break;
                }
                obj4 = it.next();
                String str3 = (String) obj4;
                if (str3 != null && !AbstractC2396Xa2.p(str3)) {
                    String lowerCase = AbstractC1564Pa2.s0(str3).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        List<String> list = S;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            for (String str4 : list) {
                                if (!lowerCase.equals(str4) && !AbstractC1564Pa2.x(lowerCase, str4, false)) {
                                }
                            }
                            break loop0;
                        }
                        break;
                    }
                    continue;
                }
            }
            String str5 = (String) obj4;
            if (str5 != null) {
                R = new C1727Qp1(AbstractC1564Pa2.s0(str5).toString(), Long.valueOf(statusBarNotification.getPostTime()));
            }
        }
        if (obj5 != null && !AbstractC2396Xa2.p(obj5) && obj6 != null && !AbstractC2396Xa2.p(obj6) && !statusBarNotification.isOngoing()) {
            String packageName = statusBarNotification.getPackageName();
            try {
                PackageManager packageManager = getPackageManager();
                packageName = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
            } catch (Exception unused) {
            }
            String str6 = packageName;
            C3886ei c3886ei = U;
            synchronized (c3886ei) {
                try {
                    if (!c3886ei.isEmpty()) {
                        Iterator it2 = c3886ei.iterator();
                        while (it2.hasNext()) {
                            C0966Jh c0966Jh = (C0966Jh) it2.next();
                            if (TX2.b(c0966Jh.b, obj5) && TX2.b(c0966Jh.c, obj6)) {
                                z9 = false;
                                break;
                            }
                        }
                    }
                    U.h(new C0966Jh(str6, statusBarNotification.getPostTime(), obj5, obj6));
                    while (true) {
                        C3886ei c3886ei2 = U;
                        if (c3886ei2.P <= 60) {
                            break;
                        } else {
                            c3886ei2.o();
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z9 && z) {
                InterfaceC1167Lf0 interfaceC1167Lf0 = O;
                if (interfaceC1167Lf0 != null) {
                    try {
                        interfaceC1167Lf0.q(statusBarNotification.getPackageName(), str6, obj5, obj6);
                    } catch (Throwable unused2) {
                    }
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = P;
                if (interfaceC0543Ff0 != null) {
                    try {
                        interfaceC0543Ff0.l(a(statusBarNotification, str6, obj5, obj6));
                    } catch (Throwable unused3) {
                    }
                    if (z9 && Q.contains(statusBarNotification.getPackageName())) {
                        try {
                            C3534dI1.X.v(getApplicationContext()).n(str6, obj5, obj6);
                        } catch (Exception unused4) {
                        }
                    }
                }
            }
            if (z9) {
                C3534dI1.X.v(getApplicationContext()).n(str6, obj5, obj6);
            }
        }
        if ((!TX2.b(statusBarNotification.getPackageName(), "com.whatsapp") && !TX2.b(statusBarNotification.getPackageName(), "com.whatsapp.w4b")) || obj5 == null || AbstractC2396Xa2.p(obj5) || obj6 == null || AbstractC2396Xa2.p(obj6) || obj5.equalsIgnoreCase("WhatsApp") || obj5.equalsIgnoreCase("WhatsApp Business")) {
            return;
        }
        String lowerCase2 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(obj6).toString(), '.', 8230).toLowerCase(Locale.ROOT);
        if ((lowerCase2.length() == 0 || b0.contains(lowerCase2)) ? true : Pattern.compile("^\\d+\\s+(new\\s+)?messages?\\b").matcher(lowerCase2).find()) {
            a0 = Math.max(a0, statusBarNotification.getPostTime());
            return;
        }
        boolean b = TX2.b(statusBarNotification.getPackageName(), "com.whatsapp.w4b");
        Notification.Action[] actionArr = statusBarNotification.getNotification().actions;
        if (actionArr != null) {
            int length = actionArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    action = null;
                    break;
                }
                action = actionArr[i];
                RemoteInput[] remoteInputs = action.getRemoteInputs();
                if (remoteInputs != null) {
                    int length2 = remoteInputs.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z8 = false;
                            break;
                        } else {
                            if (remoteInputs[i2].getAllowFreeFormInput()) {
                                z8 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    if (z8) {
                        z7 = true;
                        if (!z7) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                z7 = false;
                if (!z7) {
                }
            }
            if (action != null) {
                C6534pH1 c6534pH1 = AbstractC7291sJ1.a;
                CharSequence charSequence3 = bundle2.getCharSequence("android.conversationTitle");
                String obj7 = charSequence3 != null ? charSequence3.toString() : null;
                boolean z10 = bundle2.getBoolean("android.isGroupConversation", false);
                long postTime = statusBarNotification.getPostTime();
                String obj8 = AbstractC1564Pa2.s0(obj5).toString();
                C6534pH1 c6534pH12 = AbstractC7291sJ1.a;
                String obj9 = AbstractC1564Pa2.s0(c6534pH12.g(obj8, "")).toString();
                if (obj7 == null || (str2 = AbstractC1564Pa2.s0(c6534pH12.g(AbstractC1564Pa2.s0(obj7).toString(), "")).toString()) == null || str2.length() <= 0) {
                    str2 = null;
                }
                if (AbstractC1564Pa2.x(obj8, " @ ", false)) {
                    if (str2 == null) {
                        str2 = AbstractC1564Pa2.s0(c6534pH12.g(AbstractC1564Pa2.s0(AbstractC1564Pa2.k0(obj8, " @ ")).toString(), "")).toString();
                    }
                    c7041rJ1 = new C7041rJ1(obj8, str2, true, postTime);
                } else {
                    c7041rJ1 = (str2 == null || (!z10 && AbstractC7291sJ1.a(str2).equals(AbstractC7291sJ1.a(obj9)))) ? (z10 || AbstractC1564Pa2.x(obj8, ": ", false)) ? new C7041rJ1(obj8, obj8, true, postTime) : new C7041rJ1(obj8, obj9, false, postTime) : new C7041rJ1(obj8, str2, true, postTime);
                }
                LinkedHashMap linkedHashMap = X;
                synchronized (linkedHashMap) {
                    linkedHashMap.put(AbstractC1564Pa2.s0(obj5).toString(), new K31(action, c7041rJ1));
                    while (true) {
                        LinkedHashMap linkedHashMap2 = X;
                        if (linkedHashMap2.size() <= 60) {
                            break;
                        } else {
                            linkedHashMap2.remove(SK.J(linkedHashMap2.keySet()));
                        }
                    }
                }
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        String obj10 = AbstractC1564Pa2.s0(obj6).toString();
        C3886ei c3886ei3 = V;
        synchronized (c3886ei3) {
            YK.y(c3886ei3, new C0938Ja(8, currentTimeMillis));
            String L = C1310Mp0.L(obj10);
            if (!c3886ei3.isEmpty()) {
                Iterator it3 = c3886ei3.iterator();
                while (it3.hasNext()) {
                    C1727Qp1 c1727Qp1 = (C1727Qp1) it3.next();
                    if (AbstractC2396Xa2.o(obj10, (String) c1727Qp1.N) || AbstractC2396Xa2.o(L, (String) c1727Qp1.N)) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
        }
        if (!z2) {
            String obj11 = AbstractC1564Pa2.s0(obj6).toString();
            if (!AbstractC2396Xa2.u(obj11, "You:", true) && !AbstractC2396Xa2.u(obj11, "Aap:", true)) {
                Parcelable[] parcelableArray2 = bundle2.getParcelableArray("android.messages");
                if (parcelableArray2 != null) {
                    Object C = AbstractC6140ni.C(parcelableArray2);
                    Bundle bundle3 = C instanceof Bundle ? (Bundle) C : null;
                    if (bundle3 != null) {
                        CharSequence charSequence4 = bundle3.getCharSequence("sender");
                        if (charSequence4 == null || (str = charSequence4.toString()) == null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Parcelable parcelable = bundle3.getParcelable("sender_person");
                                Person c = AbstractC0515Ey0.x(parcelable) ? AbstractC0515Ey0.c(parcelable) : null;
                                if (c != null && name != null) {
                                    str = name.toString();
                                }
                            }
                            str = null;
                        }
                        if (str != null && !AbstractC2396Xa2.p(str)) {
                            CharSequence charSequence5 = bundle2.getCharSequence("android.selfDisplayName");
                            String obj12 = charSequence5 != null ? charSequence5.toString() : null;
                            if (!str.equalsIgnoreCase("You")) {
                                if (!str.equalsIgnoreCase("Aap")) {
                                    if (obj12 != null) {
                                        if (!AbstractC2396Xa2.p(obj12)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                z6 = false;
                if (!z6) {
                    z3 = false;
                    if (z3) {
                        obj6 = C1310Mp0.L(obj6);
                    }
                    String str7 = obj6;
                    parcelableArray = bundle2.getParcelableArray("android.messages");
                    if (parcelableArray != null) {
                        Object C2 = AbstractC6140ni.C(parcelableArray);
                        Bundle bundle4 = C2 instanceof Bundle ? (Bundle) C2 : null;
                        if (bundle4 != null) {
                            long j = bundle4.getLong("time", 0L);
                            rk1 = Long.valueOf(j);
                        }
                    }
                    rk1 = null;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    Long l = (Long) rk1;
                    r7 = T;
                    synchronized (r7) {
                        try {
                            ListIterator listIterator = r7.listIterator(r7.d());
                            while (true) {
                                if (!listIterator.hasPrevious()) {
                                    obj = null;
                                    break;
                                }
                                obj = listIterator.previous();
                                MC2 mc2 = (MC2) obj;
                                if (TX2.b(mc2.a, obj5) && TX2.b(mc2.b, str7)) {
                                    break;
                                }
                            }
                            MC2 mc22 = (MC2) obj;
                            try {
                                if (mc22 != null) {
                                    if (l != null) {
                                        bundle = bundle2;
                                    } else {
                                        bundle = bundle2;
                                    }
                                    z4 = true;
                                    if (z4) {
                                        obj2 = r7;
                                        MC2 mc23 = new MC2(obj5, str7, l != null ? l.longValue() : statusBarNotification.getPostTime(), b, z3, z2);
                                        T.h(mc23);
                                        while (true) {
                                            C3886ei c3886ei4 = T;
                                            if (c3886ei4.P <= 60) {
                                                break;
                                            } else {
                                                c3886ei4.o();
                                            }
                                        }
                                        if (!z) {
                                            C1310Mp0.e(mc23);
                                        }
                                        mc22 = mc23;
                                    } else {
                                        obj2 = r7;
                                        if (!z || mc22 == null || !C1310Mp0.g(mc22, System.currentTimeMillis())) {
                                            mc22 = null;
                                        }
                                    }
                                    if (z) {
                                        return;
                                    }
                                    List list2 = NC2.a;
                                    if (str7 != null && (obj3 = AbstractC1564Pa2.s0(str7).toString()) != null && obj3.length() != 0) {
                                        List list3 = NC2.a;
                                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                            Iterator it4 = list3.iterator();
                                            while (it4.hasNext()) {
                                                if (((C6534pH1) it4.next()).a(obj3)) {
                                                    z5 = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (z5 || mc22 == null) {
                                        return;
                                    }
                                    if (!(!mc22.e)) {
                                        mc22 = null;
                                    }
                                    if (mc22 != null) {
                                        try {
                                            InterfaceC0543Ff0 interfaceC0543Ff02 = N;
                                            if (interfaceC0543Ff02 != null) {
                                                interfaceC0543Ff02.l(mc22);
                                            }
                                        } catch (Throwable unused5) {
                                        }
                                        try {
                                            C0556Fi1 f = C1310Mp0.f(bundle);
                                            if (f != null) {
                                                C5118jc2 c5118jc2 = C5118jc2.a;
                                                C5118jc2.b(getApplicationContext(), mc22.a, mc22.b, f);
                                            }
                                        } catch (Throwable unused6) {
                                        }
                                        try {
                                            C1493Oj c1493Oj = C1493Oj.a;
                                            KX2.d(C1493Oj.b, null, 0, new C0974Jj(getApplicationContext().getApplicationContext(), mc22, null), 3);
                                            return;
                                        } catch (Throwable unused7) {
                                            return;
                                        }
                                    }
                                    return;
                                }
                                bundle = bundle2;
                                if (z4) {
                                }
                                if (z) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                            z4 = false;
                        } catch (Throwable th3) {
                            th = th3;
                            bundle2 = r7;
                        }
                    }
                }
            }
            z6 = true;
            if (!z6) {
            }
        }
        z3 = true;
        if (z3) {
        }
        String str72 = obj6;
        parcelableArray = bundle2.getParcelableArray("android.messages");
        if (parcelableArray != null) {
        }
        rk1 = null;
        if (rk1 instanceof RK1) {
        }
        Long l2 = (Long) rk1;
        r7 = T;
        synchronized (r7) {
        }
    }

    public final void c() {
        StatusBarNotification[] statusBarNotificationArr;
        try {
            statusBarNotificationArr = getActiveNotifications();
        } catch (Exception e) {
            e.getMessage();
            statusBarNotificationArr = null;
        }
        if (statusBarNotificationArr == null) {
            return;
        }
        Iterator it = AbstractC6140ni.F(statusBarNotificationArr, new C4528hG0(12)).iterator();
        while (it.hasNext()) {
            try {
                b((StatusBarNotification) it.next(), false);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final void onDestroy() {
        Z = false;
        if (Y == this) {
            Y = null;
        }
        super.onDestroy();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        Y = this;
        Z = true;
        c();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() {
        Z = false;
        if (Y == this) {
            Y = null;
        }
        try {
            NotificationListenerService.requestRebind(new ComponentName(this, (Class<?>) MayaNotificationListener.class));
        } catch (Throwable unused) {
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        if (statusBarNotification == null) {
            return;
        }
        try {
            b(statusBarNotification, true);
        } catch (Throwable th) {
            statusBarNotification.getPackageName();
            th.getMessage();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        if (statusBarNotification == null) {
            return;
        }
        try {
            Notification notification = statusBarNotification.getNotification();
            if (TX2.b(notification != null ? notification.category : null, "call")) {
                R = null;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}

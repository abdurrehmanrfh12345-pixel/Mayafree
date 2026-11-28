package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: Qd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1680Qd2 {
    public final Context a;
    public final HX1 b;
    public final boolean c;
    public final String d;
    public final long e = SystemClock.elapsedRealtime();
    public EnumC3372ce2 f;
    public EnumC3372ce2 g;
    public EnumC3372ce2 h;
    public EnumC3372ce2 i;
    public String j;
    public String k;
    public boolean l;
    public boolean m;

    public C1680Qd2(Context context, HX1 hx1, boolean z, String str) {
        this.a = context;
        this.b = hx1;
        this.c = z;
        this.d = str;
        EnumC3372ce2 enumC3372ce2 = EnumC3372ce2.P;
        this.f = enumC3372ce2;
        this.g = enumC3372ce2;
        this.h = enumC3372ce2;
        this.i = enumC3372ce2;
        this.j = "none";
        this.k = "none";
    }

    public static final int b(C1680Qd2 c1680Qd2, AccessibilityNodeInfo accessibilityNodeInfo) {
        List list = JX1.a;
        CharSequence text = accessibilityNodeInfo.getText();
        String obj = text != null ? text.toString() : null;
        HX1 hx1 = c1680Qd2.b;
        int d = JX1.d(obj, hx1);
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        List m = TK.m(Integer.valueOf(d), Integer.valueOf(JX1.d(contentDescription != null ? contentDescription.toString() : null, hx1)));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m) {
            if (((Number) obj2).intValue() >= 0) {
                arrayList.add(obj2);
            }
        }
        Integer num = (Integer) SK.Z(arrayList);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a2 -> B:12:0x00a5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum a(long j, CS cs) {
        C0953Jd2 c0953Jd2;
        int i;
        long elapsedRealtime;
        C1680Qd2 c1680Qd2;
        EnumC3372ce2 enumC3372ce2;
        if (cs instanceof C0953Jd2) {
            c0953Jd2 = (C0953Jd2) cs;
            int i2 = c0953Jd2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0953Jd2.U = i2 - Integer.MIN_VALUE;
                Object obj = c0953Jd2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0953Jd2.U;
                if (i != 0) {
                    LX2.c(obj);
                    elapsedRealtime = j + SystemClock.elapsedRealtime();
                    c0953Jd2.Q = this;
                    c0953Jd2.R = elapsedRealtime;
                    c0953Jd2.U = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C4626he2(this.a, this.b, null), c0953Jd2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1680Qd2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            elapsedRealtime = c0953Jd2.R;
                            c1680Qd2 = c0953Jd2.Q;
                            LX2.c(obj);
                            Context context = c1680Qd2.a;
                            c0953Jd2.Q = c1680Qd2;
                            c0953Jd2.R = elapsedRealtime;
                            c0953Jd2.U = 3;
                            obj = KX2.h(AbstractC7349sY.b, new C4626he2(context, c1680Qd2.b, null), c0953Jd2);
                            if (obj == enumC7579tT) {
                            }
                            enumC3372ce2 = (EnumC3372ce2) obj;
                            if (enumC3372ce2.a(c1680Qd2.c)) {
                            }
                            if (enumC3372ce2 != EnumC3372ce2.P) {
                            }
                            return enumC3372ce2;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        elapsedRealtime = c0953Jd2.R;
                        c1680Qd2 = c0953Jd2.Q;
                        LX2.c(obj);
                        enumC3372ce2 = (EnumC3372ce2) obj;
                        if (!enumC3372ce2.a(c1680Qd2.c) || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                            if (enumC3372ce2 != EnumC3372ce2.P) {
                                c1680Qd2.h = enumC3372ce2;
                            }
                            return enumC3372ce2;
                        }
                        c0953Jd2.Q = c1680Qd2;
                        c0953Jd2.R = elapsedRealtime;
                        c0953Jd2.U = 2;
                        if (AbstractC4040fJ2.d(200L, c0953Jd2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        Context context2 = c1680Qd2.a;
                        c0953Jd2.Q = c1680Qd2;
                        c0953Jd2.R = elapsedRealtime;
                        c0953Jd2.U = 3;
                        obj = KX2.h(AbstractC7349sY.b, new C4626he2(context2, c1680Qd2.b, null), c0953Jd2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        enumC3372ce2 = (EnumC3372ce2) obj;
                        if (enumC3372ce2.a(c1680Qd2.c)) {
                        }
                        if (enumC3372ce2 != EnumC3372ce2.P) {
                        }
                        return enumC3372ce2;
                    }
                    elapsedRealtime = c0953Jd2.R;
                    c1680Qd2 = c0953Jd2.Q;
                    LX2.c(obj);
                }
                enumC3372ce2 = (EnumC3372ce2) obj;
                if (enumC3372ce2.a(c1680Qd2.c)) {
                }
                if (enumC3372ce2 != EnumC3372ce2.P) {
                }
                return enumC3372ce2;
            }
        }
        c0953Jd2 = new C0953Jd2(this, cs);
        Object obj2 = c0953Jd2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0953Jd2.U;
        if (i != 0) {
        }
        enumC3372ce2 = (EnumC3372ce2) obj2;
        if (enumC3372ce2.a(c1680Qd2.c)) {
        }
        if (enumC3372ce2 != EnumC3372ce2.P) {
        }
        return enumC3372ce2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0095 -> B:11:0x0098). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MayaAccessibilityService mayaAccessibilityService, boolean z, String str, int i, AbstractC2871ae2 abstractC2871ae2, CS cs) {
        C1057Kd2 c1057Kd2;
        int i2;
        int i3;
        MayaAccessibilityService mayaAccessibilityService2;
        int i4;
        if (cs instanceof C1057Kd2) {
            c1057Kd2 = (C1057Kd2) cs;
            int i5 = c1057Kd2.W;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c1057Kd2.W = i5 - Integer.MIN_VALUE;
                Object obj = c1057Kd2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1057Kd2.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (!(abstractC2871ae2 instanceof C2096Ud2) && (!(abstractC2871ae2 instanceof C1992Td2) || ((C1992Td2) abstractC2871ae2).a)) {
                        return abstractC2871ae2;
                    }
                    AbstractC3562dP1.b();
                    if (z) {
                        C1888Sd2 c1888Sd2 = C1888Sd2.a;
                        c1057Kd2.Q = abstractC2871ae2;
                        c1057Kd2.W = 1;
                        return C1888Sd2.a(mayaAccessibilityService, c1057Kd2) == enumC7579tT ? enumC7579tT : abstractC2871ae2;
                    }
                    if (str == null || TX2.b(mayaAccessibilityService.k(), str)) {
                        return abstractC2871ae2;
                    }
                    i3 = i + 1;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    i4 = 0;
                    if (i4 < i3) {
                    }
                } else {
                    if (i2 == 1) {
                        AbstractC2871ae2 abstractC2871ae22 = (AbstractC2871ae2) c1057Kd2.Q;
                        LX2.c(obj);
                        return abstractC2871ae22;
                    }
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = c1057Kd2.T;
                    int i6 = c1057Kd2.S;
                    AbstractC2871ae2 abstractC2871ae23 = c1057Kd2.R;
                    MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) c1057Kd2.Q;
                    LX2.c(obj);
                    abstractC2871ae2 = abstractC2871ae23;
                    i3 = i6;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    i4++;
                    if (i4 < i3) {
                        mayaAccessibilityService2.performGlobalAction(1);
                        c1057Kd2.Q = mayaAccessibilityService2;
                        c1057Kd2.R = abstractC2871ae2;
                        c1057Kd2.S = i3;
                        c1057Kd2.T = i4;
                        c1057Kd2.W = 2;
                        if (AbstractC4040fJ2.d(250L, c1057Kd2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i4++;
                        if (i4 < i3) {
                            return abstractC2871ae2;
                        }
                    }
                }
            }
        }
        c1057Kd2 = new C1057Kd2(this, cs);
        Object obj2 = c1057Kd2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1057Kd2.W;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0330 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0355 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x04e3 A[PHI: r3
      0x04e3: PHI (r3v69 java.lang.Object) = (r3v68 java.lang.Object), (r3v1 java.lang.Object) binds: [B:20:0x04e0, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x032a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0256 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x020c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x04e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x018b -> B:202:0x018e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, C3623de2 c3623de2, boolean z, CS cs) {
        C1161Ld2 c1161Ld2;
        int i;
        String k;
        long elapsedRealtime;
        String str;
        C1680Qd2 c1680Qd2;
        C1680Qd2 c1680Qd22;
        C1680Qd2 c1680Qd23;
        String str2;
        C1680Qd2 c1680Qd24;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z2;
        String str3;
        String str4;
        Object e;
        MayaAccessibilityService mayaAccessibilityService3;
        int i2;
        String str5;
        Iterator it;
        Object obj;
        C0849Id2 c0849Id2;
        C0849Id2 c0849Id22;
        MayaAccessibilityService mayaAccessibilityService4;
        String str6;
        C1680Qd2 c1680Qd25;
        String str7;
        C1680Qd2 c1680Qd26;
        C0849Id2 c0849Id23;
        Enum a;
        int i3;
        String str8;
        C1680Qd2 c1680Qd27;
        String str9;
        C1680Qd2 c1680Qd28;
        Enum g;
        C1161Ld2 c1161Ld22;
        boolean z3;
        C1680Qd2 c1680Qd29;
        C0849Id2 c0849Id24;
        Iterator it2;
        C0849Id2 c0849Id25;
        EnumC3372ce2 enumC3372ce2;
        boolean z4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C1680Qd2 c1680Qd210;
        EnumC3372ce2 enumC3372ce22;
        boolean z5;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        boolean z6;
        C1680Qd2 c1680Qd211;
        String str10;
        MayaAccessibilityService mayaAccessibilityService5;
        int i4;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        String str11;
        MayaAccessibilityService mayaAccessibilityService6;
        MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService;
        boolean z7 = z;
        if (cs instanceof C1161Ld2) {
            c1161Ld2 = (C1161Ld2) cs;
            int i5 = c1161Ld2.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c1161Ld2.a0 = i5 - Integer.MIN_VALUE;
                Object obj2 = c1161Ld2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1161Ld2.a0;
                EnumC3372ce2 enumC3372ce23 = EnumC3372ce2.P;
                String str12 = "row";
                switch (i) {
                    case 0:
                        LX2.c(obj2);
                        AbstractC3562dP1.b();
                        k = mayaAccessibilityService.k();
                        String L = mayaAccessibilityService.L();
                        boolean performGlobalAction = z7 ? mayaAccessibilityService7.performGlobalAction(5) : C1888Sd2.d(mayaAccessibilityService, c3623de2);
                        this.m = performGlobalAction;
                        if (!performGlobalAction) {
                            return null;
                        }
                        if (z7) {
                            c1161Ld2.Q = this;
                            c1161Ld2.R = mayaAccessibilityService7;
                            c1161Ld2.S = k;
                            c1161Ld2.V = z7;
                            c1161Ld2.a0 = 1;
                            if (AbstractC4040fJ2.d(700L, c1161Ld2) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c1680Qd22 = this;
                            c1680Qd23 = c1680Qd22;
                            str2 = "row";
                            long j = !z7 ? 1600L : 3200L;
                            c1161Ld2.Q = c1680Qd23;
                            c1161Ld2.R = mayaAccessibilityService7;
                            c1161Ld2.S = k;
                            c1161Ld2.V = z7;
                            c1161Ld2.X = 0;
                            c1161Ld2.a0 = 4;
                            e = c1680Qd23.e(mayaAccessibilityService7, z7, j, false, c1161Ld2);
                            if (e != enumC7579tT) {
                                return enumC7579tT;
                            }
                            mayaAccessibilityService3 = mayaAccessibilityService7;
                            i2 = 0;
                            str5 = k;
                            obj2 = e;
                            List list = (List) obj2;
                            c1680Qd23.getClass();
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj = null;
                                } else {
                                    obj = it.next();
                                    AccessibilityNodeInfo accessibilityNodeInfo4 = ((C0849Id2) obj).b;
                                    if (accessibilityNodeInfo4 != null) {
                                        List list2 = AbstractC3873ee2.a;
                                        EnumC3372ce2 enumC3372ce24 = c1680Qd23.h;
                                        C1888Sd2 c1888Sd2 = C1888Sd2.a;
                                        EnumC3372ce2 f = C1888Sd2.f(accessibilityNodeInfo4);
                                        if (enumC3372ce24 != enumC3372ce23 && f != enumC3372ce23 && enumC3372ce24 != f) {
                                        }
                                    }
                                }
                            }
                            c0849Id2 = (C0849Id2) obj;
                            if (c0849Id2 != null) {
                                if (!list.isEmpty()) {
                                    Iterator it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        if (((C0849Id2) it3.next()).b != null) {
                                            c0849Id22 = null;
                                        }
                                    }
                                }
                                if (z7) {
                                    c0849Id22 = (C0849Id2) SK.M(list);
                                } else {
                                    Iterator it4 = list.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            c0849Id23 = it4.next();
                                            if (((C0849Id2) c0849Id23).c != null) {
                                            }
                                        } else {
                                            c0849Id23 = 0;
                                        }
                                    }
                                    c0849Id22 = c0849Id23;
                                }
                            } else {
                                c0849Id22 = c0849Id2;
                            }
                            if (c0849Id22 != null) {
                                return null;
                            }
                            if (c0849Id22.b != null || z7) {
                                str12 = str2;
                                mayaAccessibilityService4 = mayaAccessibilityService3;
                                C1680Qd2 c1680Qd212 = c1680Qd23;
                                str6 = str5;
                                c1680Qd25 = c1680Qd212;
                                c1161Ld2.Q = c1680Qd25;
                                c1161Ld2.R = mayaAccessibilityService4;
                                c1161Ld2.S = str6;
                                c1161Ld2.T = c0849Id22;
                                c1161Ld2.U = c1680Qd25;
                                c1161Ld2.V = z7;
                                c1161Ld2.X = i2;
                                c1161Ld2.a0 = 9;
                                g = c1680Qd25.g(c1161Ld2);
                                if (g != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c1161Ld22 = c1161Ld2;
                                z3 = z7;
                                c1680Qd29 = c1680Qd25;
                                c0849Id24 = c0849Id22;
                                obj2 = g;
                                c1680Qd25.g = (EnumC3372ce2) obj2;
                                enumC3372ce2 = c1680Qd29.g;
                                z4 = c1680Qd29.c;
                                if (!enumC3372ce2.a(z4)) {
                                    List list3 = AbstractC3873ee2.a;
                                    AbstractC2871ae2 c2096Ud2 = c1680Qd29.l ? new C2096Ud2(c1680Qd29.j) : new C1992Td2(false);
                                    c1161Ld22.Q = null;
                                    c1161Ld22.R = null;
                                    c1161Ld22.S = null;
                                    c1161Ld22.T = null;
                                    c1161Ld22.U = null;
                                    c1161Ld22.a0 = 10;
                                    obj2 = c1680Qd29.c(mayaAccessibilityService4, z3, str6, i2, c2096Ud2, c1161Ld22);
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                                if (c1680Qd29.l) {
                                    List list4 = AbstractC3873ee2.a;
                                    EnumC3372ce2 enumC3372ce25 = c1680Qd29.f;
                                    EnumC3372ce2 enumC3372ce26 = c1680Qd29.g;
                                    if (enumC3372ce25 != enumC3372ce23 && enumC3372ce26 == enumC3372ce23) {
                                        return new C2616Zd2(enumC3372ce23);
                                    }
                                }
                                AccessibilityNodeInfo accessibilityNodeInfo5 = c0849Id24.b;
                                if (accessibilityNodeInfo5 == null) {
                                    accessibilityNodeInfo = c0849Id24.c;
                                    if (accessibilityNodeInfo == null) {
                                        accessibilityNodeInfo = c0849Id24.a;
                                    }
                                } else {
                                    accessibilityNodeInfo = accessibilityNodeInfo5;
                                }
                                C1888Sd2 c1888Sd22 = C1888Sd2.a;
                                EnumC3372ce2 f2 = C1888Sd2.f(accessibilityNodeInfo5);
                                c1680Qd29.i = f2;
                                List list5 = AbstractC3873ee2.a;
                                EnumC3372ce2 enumC3372ce27 = c1680Qd29.h;
                                if (enumC3372ce27 != enumC3372ce23 && f2 != enumC3372ce23 && enumC3372ce27 != f2) {
                                    return null;
                                }
                                if (enumC3372ce27 == enumC3372ce23 && f2.a(z4)) {
                                    if (z3) {
                                        c1161Ld22.Q = null;
                                        c1161Ld22.R = null;
                                        c1161Ld22.S = null;
                                        c1161Ld22.T = null;
                                        c1161Ld22.U = null;
                                        c1161Ld22.a0 = 11;
                                        if (C1888Sd2.a(mayaAccessibilityService4, c1161Ld22) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                    }
                                    return new C1992Td2(true);
                                }
                                if (!mayaAccessibilityService4.h(accessibilityNodeInfo)) {
                                    c1680Qd29.k = TX2.b(c1680Qd29.k, str12) ? "row+refused" : "refused";
                                    return null;
                                }
                                c1680Qd29.k = TX2.b(c1680Qd29.k, str12) ? "row+switch" : "switch";
                                c1680Qd29.l = true;
                                c1161Ld22.Q = c1680Qd29;
                                c1161Ld22.R = mayaAccessibilityService4;
                                c1161Ld22.S = str6;
                                c1161Ld22.T = c0849Id24;
                                c1161Ld22.U = f2;
                                c1161Ld22.V = z3;
                                c1161Ld22.X = i2;
                                c1161Ld22.a0 = 12;
                                if (c1680Qd29.i(c0849Id24, c1161Ld22) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c1680Qd210 = c1680Qd29;
                                enumC3372ce22 = f2;
                                z5 = z3;
                                c1161Ld2 = c1161Ld22;
                                accessibilityNodeInfo2 = c0849Id24.b;
                                if (accessibilityNodeInfo2 != null && (accessibilityNodeInfo3 = c0849Id24.c) != null && !accessibilityNodeInfo3.equals(accessibilityNodeInfo2)) {
                                    List list6 = AbstractC3873ee2.a;
                                    EnumC3372ce2 enumC3372ce28 = c1680Qd210.i;
                                    EnumC3372ce2 enumC3372ce29 = c1680Qd210.g;
                                    if (enumC3372ce22 != enumC3372ce23 && enumC3372ce28 == enumC3372ce22 && !enumC3372ce29.a(c1680Qd210.c)) {
                                        c1680Qd210.k = AbstractC5894mj.j(c1680Qd210.k, "+row");
                                        if (mayaAccessibilityService4.h(accessibilityNodeInfo3)) {
                                            c1161Ld2.Q = c1680Qd210;
                                            c1161Ld2.R = mayaAccessibilityService4;
                                            c1161Ld2.S = str6;
                                            c1161Ld2.T = null;
                                            c1161Ld2.U = null;
                                            c1161Ld2.V = z5;
                                            c1161Ld2.X = i2;
                                            c1161Ld2.a0 = 13;
                                            if (c1680Qd210.i(c0849Id24, c1161Ld2) == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            str11 = str6;
                                            mayaAccessibilityService6 = mayaAccessibilityService4;
                                            i4 = i2;
                                            z6 = z5;
                                            str10 = str11;
                                            mayaAccessibilityService5 = mayaAccessibilityService6;
                                            c1680Qd211 = c1680Qd210;
                                            List list7 = AbstractC3873ee2.a;
                                            boolean z8 = c1680Qd211.c;
                                            EnumC3372ce2 enumC3372ce210 = c1680Qd211.g;
                                            EnumC3372ce2 enumC3372ce211 = c1680Qd211.i;
                                            AbstractC2871ae2 c2096Ud22 = !enumC3372ce210.a(z8) ? new C2096Ud2(c1680Qd211.j) : (enumC3372ce210 == enumC3372ce23 && enumC3372ce211.a(z8)) ? C2512Yd2.c : (enumC3372ce210 == enumC3372ce23 && enumC3372ce211 == enumC3372ce23) ? C2512Yd2.b : new C2616Zd2(enumC3372ce211);
                                            c1161Ld2.Q = null;
                                            c1161Ld2.R = null;
                                            c1161Ld2.S = null;
                                            c1161Ld2.T = null;
                                            c1161Ld2.U = null;
                                            c1161Ld2.a0 = 14;
                                            obj2 = c1680Qd211.c(mayaAccessibilityService5, z6, str10, i4, c2096Ud22, c1161Ld2);
                                            return obj2 != enumC7579tT ? enumC7579tT : obj2;
                                        }
                                    }
                                }
                                z6 = z5;
                                c1680Qd211 = c1680Qd210;
                                str10 = str6;
                                mayaAccessibilityService5 = mayaAccessibilityService4;
                                i4 = i2;
                                List list72 = AbstractC3873ee2.a;
                                boolean z82 = c1680Qd211.c;
                                EnumC3372ce2 enumC3372ce2102 = c1680Qd211.g;
                                EnumC3372ce2 enumC3372ce2112 = c1680Qd211.i;
                                AbstractC2871ae2 c2096Ud222 = !enumC3372ce2102.a(z82) ? new C2096Ud2(c1680Qd211.j) : (enumC3372ce2102 == enumC3372ce23 && enumC3372ce2112.a(z82)) ? C2512Yd2.c : (enumC3372ce2102 == enumC3372ce23 && enumC3372ce2112 == enumC3372ce23) ? C2512Yd2.b : new C2616Zd2(enumC3372ce2112);
                                c1161Ld2.Q = null;
                                c1161Ld2.R = null;
                                c1161Ld2.S = null;
                                c1161Ld2.T = null;
                                c1161Ld2.U = null;
                                c1161Ld2.a0 = 14;
                                obj2 = c1680Qd211.c(mayaAccessibilityService5, z6, str10, i4, c2096Ud222, c1161Ld2);
                                if (obj2 != enumC7579tT) {
                                }
                            } else {
                                str12 = str2;
                                c1680Qd23.k = str12;
                                if (!mayaAccessibilityService3.h(c0849Id22.c)) {
                                    c1680Qd23.k = "refused";
                                    return null;
                                }
                                c1680Qd23.l = true;
                                c1161Ld2.Q = c1680Qd23;
                                c1161Ld2.R = mayaAccessibilityService3;
                                c1161Ld2.S = str5;
                                c1161Ld2.V = z7;
                                c1161Ld2.X = i2;
                                c1161Ld2.a0 = 5;
                                if (AbstractC4040fJ2.d(900L, c1161Ld2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str7 = str5;
                                c1680Qd26 = c1680Qd23;
                                c1161Ld2.Q = c1680Qd26;
                                c1161Ld2.R = mayaAccessibilityService3;
                                c1161Ld2.S = str7;
                                c1161Ld2.T = c1680Qd26;
                                c1161Ld2.V = z7;
                                c1161Ld2.X = i2;
                                c1161Ld2.a0 = 6;
                                a = c1680Qd26.a(1200L, c1161Ld2);
                                if (a != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i3 = i2;
                                str8 = str7;
                                c1680Qd27 = c1680Qd26;
                                obj2 = a;
                                c1680Qd26.g = (EnumC3372ce2) obj2;
                                if (!c1680Qd27.g.a(c1680Qd27.c)) {
                                    C2096Ud2 c2096Ud23 = new C2096Ud2(c1680Qd27.j);
                                    c1161Ld2.Q = null;
                                    c1161Ld2.R = null;
                                    c1161Ld2.S = null;
                                    c1161Ld2.T = null;
                                    c1161Ld2.a0 = 7;
                                    obj2 = c1680Qd27.c(mayaAccessibilityService3, z7, str8, i3, c2096Ud23, c1161Ld2);
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                                c1161Ld2.Q = c1680Qd27;
                                c1161Ld2.R = mayaAccessibilityService3;
                                c1161Ld2.S = str8;
                                c1161Ld2.T = null;
                                c1161Ld2.V = z7;
                                c1161Ld2.X = 1;
                                c1161Ld2.a0 = 8;
                                obj2 = c1680Qd27.e(mayaAccessibilityService3, z7, 2500L, true, c1161Ld2);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str9 = str8;
                                c1680Qd28 = c1680Qd27;
                                i2 = 1;
                                it2 = ((List) obj2).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        c0849Id25 = 0;
                                    } else {
                                        c0849Id25 = it2.next();
                                        AccessibilityNodeInfo accessibilityNodeInfo6 = ((C0849Id2) c0849Id25).b;
                                        if (accessibilityNodeInfo6 != null) {
                                            List list8 = AbstractC3873ee2.a;
                                            EnumC3372ce2 enumC3372ce212 = c1680Qd28.h;
                                            C1888Sd2 c1888Sd23 = C1888Sd2.a;
                                            EnumC3372ce2 f3 = C1888Sd2.f(accessibilityNodeInfo6);
                                            if (enumC3372ce212 != enumC3372ce23 && f3 != enumC3372ce23 && enumC3372ce212 != f3) {
                                            }
                                        }
                                    }
                                }
                                c0849Id22 = c0849Id25;
                                if (c0849Id22 != null) {
                                    return null;
                                }
                                str6 = str9;
                                mayaAccessibilityService4 = mayaAccessibilityService3;
                                c1680Qd25 = c1680Qd28;
                                c1161Ld2.Q = c1680Qd25;
                                c1161Ld2.R = mayaAccessibilityService4;
                                c1161Ld2.S = str6;
                                c1161Ld2.T = c0849Id22;
                                c1161Ld2.U = c1680Qd25;
                                c1161Ld2.V = z7;
                                c1161Ld2.X = i2;
                                c1161Ld2.a0 = 9;
                                g = c1680Qd25.g(c1161Ld2);
                                if (g != enumC7579tT) {
                                }
                            }
                        } else {
                            elapsedRealtime = SystemClock.elapsedRealtime() + 2500;
                            str = L;
                            c1680Qd2 = this;
                            if (SystemClock.elapsedRealtime() >= elapsedRealtime && TX2.b(mayaAccessibilityService7.k(), k) && mayaAccessibilityService7.L().equals(str)) {
                                c1161Ld2.Q = c1680Qd2;
                                c1161Ld2.R = mayaAccessibilityService7;
                                c1161Ld2.S = k;
                                c1161Ld2.T = str;
                                c1161Ld2.V = z7;
                                c1161Ld2.W = elapsedRealtime;
                                c1161Ld2.a0 = 2;
                                str4 = str12;
                                if (AbstractC4040fJ2.d(150L, c1161Ld2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str12 = str4;
                                if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                                }
                                str2 = str12;
                                c1161Ld2.Q = c1680Qd2;
                                c1161Ld2.R = mayaAccessibilityService7;
                                c1161Ld2.S = k;
                                c1161Ld2.T = null;
                                c1161Ld2.V = z7;
                                c1161Ld2.a0 = 3;
                                if (AbstractC4040fJ2.d(350L, c1161Ld2) == enumC7579tT) {
                                }
                            } else {
                                str2 = str12;
                                c1161Ld2.Q = c1680Qd2;
                                c1161Ld2.R = mayaAccessibilityService7;
                                c1161Ld2.S = k;
                                c1161Ld2.T = null;
                                c1161Ld2.V = z7;
                                c1161Ld2.a0 = 3;
                                if (AbstractC4040fJ2.d(350L, c1161Ld2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c1680Qd24 = c1680Qd2;
                                mayaAccessibilityService2 = mayaAccessibilityService7;
                                z2 = z7;
                                str3 = k;
                                k = str3;
                                c1680Qd23 = c1680Qd24;
                                z7 = z2;
                                mayaAccessibilityService7 = mayaAccessibilityService2;
                                long j2 = !z7 ? 1600L : 3200L;
                                c1161Ld2.Q = c1680Qd23;
                                c1161Ld2.R = mayaAccessibilityService7;
                                c1161Ld2.S = k;
                                c1161Ld2.V = z7;
                                c1161Ld2.X = 0;
                                c1161Ld2.a0 = 4;
                                e = c1680Qd23.e(mayaAccessibilityService7, z7, j2, false, c1161Ld2);
                                if (e != enumC7579tT) {
                                }
                            }
                        }
                        break;
                    case 1:
                        boolean z9 = c1161Ld2.V;
                        String str13 = c1161Ld2.S;
                        MayaAccessibilityService mayaAccessibilityService8 = c1161Ld2.R;
                        c1680Qd22 = c1161Ld2.Q;
                        LX2.c(obj2);
                        k = str13;
                        z7 = z9;
                        mayaAccessibilityService7 = mayaAccessibilityService8;
                        c1680Qd23 = c1680Qd22;
                        str2 = "row";
                        long j22 = !z7 ? 1600L : 3200L;
                        c1161Ld2.Q = c1680Qd23;
                        c1161Ld2.R = mayaAccessibilityService7;
                        c1161Ld2.S = k;
                        c1161Ld2.V = z7;
                        c1161Ld2.X = 0;
                        c1161Ld2.a0 = 4;
                        e = c1680Qd23.e(mayaAccessibilityService7, z7, j22, false, c1161Ld2);
                        if (e != enumC7579tT) {
                        }
                        break;
                    case 2:
                        long j3 = c1161Ld2.W;
                        boolean z10 = c1161Ld2.V;
                        str = (String) c1161Ld2.T;
                        String str14 = c1161Ld2.S;
                        MayaAccessibilityService mayaAccessibilityService9 = c1161Ld2.R;
                        C1680Qd2 c1680Qd213 = c1161Ld2.Q;
                        LX2.c(obj2);
                        k = str14;
                        z7 = z10;
                        c1680Qd2 = c1680Qd213;
                        mayaAccessibilityService7 = mayaAccessibilityService9;
                        elapsedRealtime = j3;
                        str4 = "row";
                        str12 = str4;
                        if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        }
                        str2 = str12;
                        c1161Ld2.Q = c1680Qd2;
                        c1161Ld2.R = mayaAccessibilityService7;
                        c1161Ld2.S = k;
                        c1161Ld2.T = null;
                        c1161Ld2.V = z7;
                        c1161Ld2.a0 = 3;
                        if (AbstractC4040fJ2.d(350L, c1161Ld2) == enumC7579tT) {
                        }
                        break;
                    case 3:
                        z2 = c1161Ld2.V;
                        str3 = c1161Ld2.S;
                        mayaAccessibilityService2 = c1161Ld2.R;
                        c1680Qd24 = c1161Ld2.Q;
                        LX2.c(obj2);
                        str2 = "row";
                        k = str3;
                        c1680Qd23 = c1680Qd24;
                        z7 = z2;
                        mayaAccessibilityService7 = mayaAccessibilityService2;
                        long j222 = !z7 ? 1600L : 3200L;
                        c1161Ld2.Q = c1680Qd23;
                        c1161Ld2.R = mayaAccessibilityService7;
                        c1161Ld2.S = k;
                        c1161Ld2.V = z7;
                        c1161Ld2.X = 0;
                        c1161Ld2.a0 = 4;
                        e = c1680Qd23.e(mayaAccessibilityService7, z7, j222, false, c1161Ld2);
                        if (e != enumC7579tT) {
                        }
                        break;
                    case 4:
                        i2 = c1161Ld2.X;
                        z7 = c1161Ld2.V;
                        str5 = c1161Ld2.S;
                        mayaAccessibilityService3 = c1161Ld2.R;
                        c1680Qd23 = c1161Ld2.Q;
                        LX2.c(obj2);
                        str2 = "row";
                        List list9 = (List) obj2;
                        c1680Qd23.getClass();
                        it = list9.iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        c0849Id2 = (C0849Id2) obj;
                        if (c0849Id2 != null) {
                        }
                        if (c0849Id22 != null) {
                        }
                        break;
                    case 5:
                        i2 = c1161Ld2.X;
                        z7 = c1161Ld2.V;
                        String str15 = c1161Ld2.S;
                        mayaAccessibilityService3 = c1161Ld2.R;
                        C1680Qd2 c1680Qd214 = c1161Ld2.Q;
                        LX2.c(obj2);
                        str7 = str15;
                        c1680Qd26 = c1680Qd214;
                        c1161Ld2.Q = c1680Qd26;
                        c1161Ld2.R = mayaAccessibilityService3;
                        c1161Ld2.S = str7;
                        c1161Ld2.T = c1680Qd26;
                        c1161Ld2.V = z7;
                        c1161Ld2.X = i2;
                        c1161Ld2.a0 = 6;
                        a = c1680Qd26.a(1200L, c1161Ld2);
                        if (a != enumC7579tT) {
                        }
                        break;
                    case 6:
                        int i6 = c1161Ld2.X;
                        z7 = c1161Ld2.V;
                        c1680Qd26 = (C1680Qd2) c1161Ld2.T;
                        String str16 = c1161Ld2.S;
                        MayaAccessibilityService mayaAccessibilityService10 = c1161Ld2.R;
                        c1680Qd27 = c1161Ld2.Q;
                        LX2.c(obj2);
                        i3 = i6;
                        str8 = str16;
                        mayaAccessibilityService3 = mayaAccessibilityService10;
                        c1680Qd26.g = (EnumC3372ce2) obj2;
                        if (!c1680Qd27.g.a(c1680Qd27.c)) {
                        }
                        break;
                    case 7:
                        LX2.c(obj2);
                    case 8:
                        i2 = c1161Ld2.X;
                        z7 = c1161Ld2.V;
                        str9 = c1161Ld2.S;
                        mayaAccessibilityService3 = c1161Ld2.R;
                        c1680Qd28 = c1161Ld2.Q;
                        LX2.c(obj2);
                        it2 = ((List) obj2).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                            }
                        }
                        c0849Id22 = c0849Id25;
                        if (c0849Id22 != null) {
                        }
                        break;
                    case 9:
                        i2 = c1161Ld2.X;
                        boolean z11 = c1161Ld2.V;
                        c1680Qd25 = (C1680Qd2) c1161Ld2.U;
                        C0849Id2 c0849Id26 = (C0849Id2) c1161Ld2.T;
                        str6 = c1161Ld2.S;
                        mayaAccessibilityService4 = c1161Ld2.R;
                        C1680Qd2 c1680Qd215 = c1161Ld2.Q;
                        LX2.c(obj2);
                        C1161Ld2 c1161Ld23 = c1161Ld2;
                        z3 = z11;
                        c1680Qd29 = c1680Qd215;
                        c0849Id24 = c0849Id26;
                        c1161Ld22 = c1161Ld23;
                        c1680Qd25.g = (EnumC3372ce2) obj2;
                        enumC3372ce2 = c1680Qd29.g;
                        z4 = c1680Qd29.c;
                        if (!enumC3372ce2.a(z4)) {
                        }
                        break;
                    case 10:
                        LX2.c(obj2);
                    case 11:
                        LX2.c(obj2);
                        return new C1992Td2(true);
                    case 12:
                        i2 = c1161Ld2.X;
                        z5 = c1161Ld2.V;
                        enumC3372ce22 = (EnumC3372ce2) c1161Ld2.U;
                        c0849Id24 = (C0849Id2) c1161Ld2.T;
                        String str17 = c1161Ld2.S;
                        MayaAccessibilityService mayaAccessibilityService11 = c1161Ld2.R;
                        C1680Qd2 c1680Qd216 = c1161Ld2.Q;
                        LX2.c(obj2);
                        str6 = str17;
                        mayaAccessibilityService4 = mayaAccessibilityService11;
                        c1680Qd210 = c1680Qd216;
                        accessibilityNodeInfo2 = c0849Id24.b;
                        if (accessibilityNodeInfo2 != null) {
                            List list62 = AbstractC3873ee2.a;
                            EnumC3372ce2 enumC3372ce282 = c1680Qd210.i;
                            EnumC3372ce2 enumC3372ce292 = c1680Qd210.g;
                            if (enumC3372ce22 != enumC3372ce23) {
                                c1680Qd210.k = AbstractC5894mj.j(c1680Qd210.k, "+row");
                                if (mayaAccessibilityService4.h(accessibilityNodeInfo3)) {
                                }
                                break;
                            }
                            break;
                        }
                        z6 = z5;
                        c1680Qd211 = c1680Qd210;
                        str10 = str6;
                        mayaAccessibilityService5 = mayaAccessibilityService4;
                        i4 = i2;
                        List list722 = AbstractC3873ee2.a;
                        boolean z822 = c1680Qd211.c;
                        EnumC3372ce2 enumC3372ce21022 = c1680Qd211.g;
                        EnumC3372ce2 enumC3372ce21122 = c1680Qd211.i;
                        AbstractC2871ae2 c2096Ud2222 = !enumC3372ce21022.a(z822) ? new C2096Ud2(c1680Qd211.j) : (enumC3372ce21022 == enumC3372ce23 && enumC3372ce21122.a(z822)) ? C2512Yd2.c : (enumC3372ce21022 == enumC3372ce23 && enumC3372ce21122 == enumC3372ce23) ? C2512Yd2.b : new C2616Zd2(enumC3372ce21122);
                        c1161Ld2.Q = null;
                        c1161Ld2.R = null;
                        c1161Ld2.S = null;
                        c1161Ld2.T = null;
                        c1161Ld2.U = null;
                        c1161Ld2.a0 = 14;
                        obj2 = c1680Qd211.c(mayaAccessibilityService5, z6, str10, i4, c2096Ud2222, c1161Ld2);
                        if (obj2 != enumC7579tT) {
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        i2 = c1161Ld2.X;
                        z5 = c1161Ld2.V;
                        str11 = c1161Ld2.S;
                        mayaAccessibilityService6 = c1161Ld2.R;
                        c1680Qd210 = c1161Ld2.Q;
                        LX2.c(obj2);
                        i4 = i2;
                        z6 = z5;
                        str10 = str11;
                        mayaAccessibilityService5 = mayaAccessibilityService6;
                        c1680Qd211 = c1680Qd210;
                        List list7222 = AbstractC3873ee2.a;
                        boolean z8222 = c1680Qd211.c;
                        EnumC3372ce2 enumC3372ce210222 = c1680Qd211.g;
                        EnumC3372ce2 enumC3372ce211222 = c1680Qd211.i;
                        AbstractC2871ae2 c2096Ud22222 = !enumC3372ce210222.a(z8222) ? new C2096Ud2(c1680Qd211.j) : (enumC3372ce210222 == enumC3372ce23 && enumC3372ce211222.a(z8222)) ? C2512Yd2.c : (enumC3372ce210222 == enumC3372ce23 && enumC3372ce211222 == enumC3372ce23) ? C2512Yd2.b : new C2616Zd2(enumC3372ce211222);
                        c1161Ld2.Q = null;
                        c1161Ld2.R = null;
                        c1161Ld2.S = null;
                        c1161Ld2.T = null;
                        c1161Ld2.U = null;
                        c1161Ld2.a0 = 14;
                        obj2 = c1680Qd211.c(mayaAccessibilityService5, z6, str10, i4, c2096Ud22222, c1161Ld2);
                        if (obj2 != enumC7579tT) {
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        LX2.c(obj2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1161Ld2 = new C1161Ld2(this, cs);
        Object obj22 = c1161Ld2.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1161Ld2.a0;
        EnumC3372ce2 enumC3372ce232 = EnumC3372ce2.P;
        String str122 = "row";
        switch (i) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0432, code lost:
    
        if (r8 >= r10) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x026d, code lost:
    
        if (r11.f() > (r6.f() * 0.6d)) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0470, code lost:
    
        if (r1.isEmpty() == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x048e, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0404 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f3 A[LOOP:1: B:28:0x00ed->B:30:0x00f3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0469 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0499 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0523 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0524 -> B:11:0x0529). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(MayaAccessibilityService mayaAccessibilityService, boolean z, long j, boolean z2, CS cs) {
        C1264Md2 c1264Md2;
        C1680Qd2 c1680Qd2;
        int i;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z3;
        C1264Md2 c1264Md22;
        C1680Qd2 c1680Qd22;
        long elapsedRealtime;
        int i2;
        long j2;
        boolean z4;
        EnumC7579tT enumC7579tT;
        C1264Md2 c1264Md23;
        long j3;
        int i3;
        C1680Qd2 c1680Qd23;
        boolean z5;
        MayaAccessibilityService mayaAccessibilityService3;
        boolean z6;
        long j4;
        long j5;
        int i4;
        boolean z7;
        AccessibilityNodeInfo root;
        AccessibilityNodeInfo rootInActiveWindow;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        MayaAccessibilityService mayaAccessibilityService4;
        EnumC7579tT enumC7579tT2;
        long j6;
        int i5;
        C1264Md2 c1264Md24;
        long j7;
        List k0;
        C1264Md2 c1264Md25;
        long j8;
        int i6;
        long j9;
        AccessibilityNodeInfo accessibilityNodeInfo;
        GX1 c;
        Object next;
        int intValue;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        Object next2;
        C1937Sq e;
        Iterator it3;
        long elapsedRealtime2;
        MayaAccessibilityService mayaAccessibilityService5;
        C1264Md2 c1264Md26;
        int i7 = 1;
        if (cs instanceof C1264Md2) {
            c1264Md2 = (C1264Md2) cs;
            int i8 = c1264Md2.Z;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c1264Md2.Z = i8 - Integer.MIN_VALUE;
                c1680Qd2 = this;
                Object obj = c1264Md2.X;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                i = c1264Md2.Z;
                if (i != 0) {
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    z3 = z;
                    c1264Md22 = c1264Md2;
                    c1680Qd22 = c1680Qd2;
                    elapsedRealtime = SystemClock.elapsedRealtime() + j;
                    i2 = 0;
                    j2 = j;
                    z4 = z2;
                    c1680Qd22.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    C1888Sd2 c1888Sd2 = C1888Sd2.a;
                    ArrayList arrayList3 = new ArrayList();
                    if (z3) {
                    }
                    rootInActiveWindow = mayaAccessibilityService2.getRootInActiveWindow();
                    if (rootInActiveWindow != null) {
                    }
                    it = arrayList3.iterator();
                    while (it.hasNext()) {
                    }
                    arrayList = new ArrayList();
                    it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                    }
                    if (arrayList.isEmpty()) {
                    }
                    if (!z4) {
                    }
                    if (!k0.isEmpty()) {
                    }
                    elapsedRealtime2 = j7 - SystemClock.elapsedRealtime();
                    if (elapsedRealtime2 <= 0) {
                    }
                } else if (i == 1) {
                    i4 = c1264Md2.W;
                    j4 = c1264Md2.V;
                    z6 = c1264Md2.T;
                    long j10 = c1264Md2.U;
                    boolean z8 = c1264Md2.S;
                    mayaAccessibilityService3 = c1264Md2.R;
                    c1680Qd22 = c1264Md2.Q;
                    LX2.c(obj);
                    z7 = z8;
                    enumC7579tT = enumC7579tT3;
                    j5 = j10;
                    z5 = z7;
                    i3 = i4 + i7;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    c1680Qd23 = c1680Qd22;
                    boolean z9 = z6;
                    c1264Md23 = c1264Md2;
                    z4 = z9;
                    long j11 = j5;
                    j3 = j4;
                    j2 = j11;
                    c1264Md23.Q = c1680Qd23;
                    c1264Md23.R = mayaAccessibilityService2;
                    c1264Md23.S = z5;
                    c1264Md23.U = j2;
                    c1264Md23.T = z4;
                    c1264Md23.V = j3;
                    c1264Md23.W = i3;
                    c1264Md23.Z = 2;
                    boolean z10 = z4;
                    if (AbstractC4040fJ2.d(300L, c1264Md23) != enumC7579tT) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i9 = c1264Md2.W;
                    long j12 = c1264Md2.V;
                    boolean z11 = c1264Md2.T;
                    long j13 = c1264Md2.U;
                    boolean z12 = c1264Md2.S;
                    MayaAccessibilityService mayaAccessibilityService6 = c1264Md2.R;
                    C1680Qd2 c1680Qd24 = c1264Md2.Q;
                    LX2.c(obj);
                    C1264Md2 c1264Md27 = c1264Md2;
                    z4 = z11;
                    mayaAccessibilityService2 = mayaAccessibilityService6;
                    c1680Qd22 = c1680Qd24;
                    z3 = z12;
                    enumC7579tT = enumC7579tT3;
                    j3 = j12;
                    i2 = i9;
                    j2 = j13;
                    c1264Md22 = c1264Md27;
                    enumC7579tT3 = enumC7579tT;
                    elapsedRealtime = j3;
                    c1680Qd22.getClass();
                    ArrayList arrayList22 = new ArrayList();
                    C1888Sd2 c1888Sd22 = C1888Sd2.a;
                    ArrayList arrayList32 = new ArrayList();
                    if (z3) {
                        for (AccessibilityWindowInfo accessibilityWindowInfo : mayaAccessibilityService2.getWindows()) {
                            if (accessibilityWindowInfo.getType() == 3 && (root = accessibilityWindowInfo.getRoot()) != null) {
                                arrayList32.add(root);
                            }
                        }
                    }
                    rootInActiveWindow = mayaAccessibilityService2.getRootInActiveWindow();
                    if (rootInActiveWindow != null) {
                        if (!arrayList32.isEmpty()) {
                            Iterator it4 = arrayList32.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                if (TX2.b((AccessibilityNodeInfo) it4.next(), rootInActiveWindow)) {
                                    break;
                                }
                                it4 = it5;
                            }
                        }
                        arrayList32.add(rootInActiveWindow);
                    }
                    it = arrayList32.iterator();
                    while (it.hasNext()) {
                        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) it.next();
                        C1888Sd2 c1888Sd23 = C1888Sd2.a;
                        C1888Sd2.g(accessibilityNodeInfo3, arrayList22);
                    }
                    arrayList = new ArrayList();
                    it2 = arrayList22.iterator();
                    while (it2.hasNext()) {
                        Object next3 = it2.next();
                        Iterator it6 = it2;
                        AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) next3;
                        if (mayaAccessibilityService2.y(accessibilityNodeInfo4) && b(c1680Qd22, accessibilityNodeInfo4) >= 0) {
                            arrayList.add(next3);
                        }
                        it2 = it6;
                    }
                    if (arrayList.isEmpty()) {
                        k0 = H30.N;
                        mayaAccessibilityService4 = mayaAccessibilityService2;
                        enumC7579tT2 = enumC7579tT3;
                        j6 = j2;
                        i5 = i2;
                        c1264Md24 = c1264Md22;
                        j7 = elapsedRealtime;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it7 = arrayList22.iterator();
                        while (it7.hasNext()) {
                            Object next4 = it7.next();
                            AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) next4;
                            if (C1888Sd2.b(accessibilityNodeInfo5) && mayaAccessibilityService2.y(accessibilityNodeInfo5)) {
                                arrayList4.add(next4);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                        Iterator it8 = arrayList4.iterator();
                        while (it8.hasNext()) {
                            GX1 c2 = C1888Sd2.c((AccessibilityNodeInfo) it8.next());
                            if (c2 == null) {
                                it3 = it8;
                                c2 = new GX1(0, 0, 0, 0);
                            } else {
                                it3 = it8;
                            }
                            arrayList5.add(c2);
                            it8 = it3;
                        }
                        C1937Sq K = mayaAccessibilityService2.K();
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it9 = arrayList.iterator();
                        while (it9.hasNext()) {
                            Iterator it10 = it9;
                            AccessibilityNodeInfo accessibilityNodeInfo6 = (AccessibilityNodeInfo) it9.next();
                            EnumC7579tT enumC7579tT4 = enumC7579tT3;
                            GX1 c3 = C1888Sd2.c(accessibilityNodeInfo6);
                            if (c3 == null) {
                                it9 = it10;
                            } else if (C1888Sd2.b(accessibilityNodeInfo6)) {
                                arrayList6.add(new C0849Id2(accessibilityNodeInfo6, accessibilityNodeInfo6, accessibilityNodeInfo6, b(c1680Qd22, accessibilityNodeInfo6)));
                                it9 = it10;
                                mayaAccessibilityService2 = mayaAccessibilityService2;
                            } else {
                                MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService2;
                                AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo6;
                                int i10 = 0;
                                while (accessibilityNodeInfo7 != null && !accessibilityNodeInfo7.isClickable()) {
                                    c1264Md25 = c1264Md22;
                                    if (i10 >= 4) {
                                        break;
                                    }
                                    accessibilityNodeInfo7 = accessibilityNodeInfo7.getParent();
                                    i10++;
                                    c1264Md22 = c1264Md25;
                                }
                                c1264Md25 = c1264Md22;
                                C1937Sq e2 = MayaAccessibilityService.e(accessibilityNodeInfo6);
                                C1937Sq e3 = MayaAccessibilityService.e(accessibilityNodeInfo7);
                                if (accessibilityNodeInfo7 == null) {
                                    j8 = j2;
                                    i6 = i2;
                                } else if (!accessibilityNodeInfo7.isClickable() || !accessibilityNodeInfo7.isEnabled() || e2 == null || e3 == null || e3.i()) {
                                    j8 = j2;
                                    i6 = i2;
                                } else {
                                    i6 = i2;
                                    if (e3.b(e2.d(), e2.e())) {
                                        if (K.c() <= 0) {
                                            j8 = j2;
                                            j9 = elapsedRealtime;
                                        } else {
                                            j8 = j2;
                                            j9 = elapsedRealtime;
                                            if (e3.c() <= K.c() * 0.5d) {
                                                if (K.f() > 0) {
                                                }
                                            }
                                            accessibilityNodeInfo = null;
                                            if (accessibilityNodeInfo == null && C1888Sd2.b(accessibilityNodeInfo)) {
                                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                            } else {
                                                List list = JX1.a;
                                                c = accessibilityNodeInfo != null ? C1888Sd2.c(accessibilityNodeInfo) : null;
                                                if (c != null) {
                                                    C9204zy0 k = TK.k(arrayList5);
                                                    ArrayList arrayList7 = new ArrayList();
                                                    C8954yy0 it11 = k.iterator();
                                                    while (it11.P) {
                                                        Object next5 = it11.next();
                                                        GX1 gx1 = (GX1) arrayList5.get(((Number) next5).intValue());
                                                        C8954yy0 c8954yy0 = it11;
                                                        if (gx1.a >= c.a && gx1.c <= c.c && gx1.b >= c.b && gx1.d <= c.d) {
                                                            arrayList7.add(next5);
                                                        }
                                                        it11 = c8954yy0;
                                                    }
                                                    if (arrayList7.size() == 1) {
                                                        intValue = ((Number) arrayList7.get(0)).intValue();
                                                    } else if (arrayList7.size() > 1) {
                                                        Iterator it12 = arrayList7.iterator();
                                                        if (it12.hasNext()) {
                                                            next2 = it12.next();
                                                            if (it12.hasNext()) {
                                                                int abs = Math.abs(((GX1) arrayList5.get(((Number) next2).intValue())).a() - c3.a());
                                                                do {
                                                                    Object next6 = it12.next();
                                                                    int abs2 = Math.abs(((GX1) arrayList5.get(((Number) next6).intValue())).a() - c3.a());
                                                                    if (abs > abs2) {
                                                                        next2 = next6;
                                                                        abs = abs2;
                                                                    }
                                                                } while (it12.hasNext());
                                                            }
                                                        } else {
                                                            next2 = null;
                                                        }
                                                        Integer num = (Integer) next2;
                                                        if (num != null) {
                                                            intValue = num.intValue();
                                                        }
                                                        intValue = -1;
                                                    }
                                                    accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.N(intValue, arrayList4);
                                                }
                                                if (!z3) {
                                                    C9204zy0 k2 = TK.k(arrayList5);
                                                    ArrayList arrayList8 = new ArrayList();
                                                    C8954yy0 it13 = k2.iterator();
                                                    while (it13.P) {
                                                        Object next7 = it13.next();
                                                        GX1 gx12 = (GX1) arrayList5.get(((Number) next7).intValue());
                                                        if (gx12.a >= c3.c - 40) {
                                                            int i11 = c3.b - 40;
                                                            int i12 = c3.d + 40;
                                                            int a = gx12.a();
                                                            if (i11 <= a && a <= i12) {
                                                                arrayList8.add(next7);
                                                            }
                                                        }
                                                    }
                                                    Iterator it14 = arrayList8.iterator();
                                                    if (it14.hasNext()) {
                                                        next = it14.next();
                                                        if (it14.hasNext()) {
                                                            int abs3 = Math.abs(((GX1) arrayList5.get(((Number) next).intValue())).a() - c3.a());
                                                            do {
                                                                Object next8 = it14.next();
                                                                int abs4 = Math.abs(((GX1) arrayList5.get(((Number) next8).intValue())).a() - c3.a());
                                                                if (abs3 > abs4) {
                                                                    next = next8;
                                                                    abs3 = abs4;
                                                                }
                                                            } while (it14.hasNext());
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                    Integer num2 = (Integer) next;
                                                    if (num2 != null) {
                                                        intValue = num2.intValue();
                                                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.N(intValue, arrayList4);
                                                    }
                                                }
                                                intValue = -1;
                                                accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.N(intValue, arrayList4);
                                            }
                                            if (z3 && accessibilityNodeInfo2 == null) {
                                                e = MayaAccessibilityService.e(accessibilityNodeInfo);
                                                if (e != null) {
                                                    List list2 = AbstractC3873ee2.a;
                                                    int g = e.g();
                                                    int f = e.f();
                                                    int g2 = K.g();
                                                    if (g2 > 0) {
                                                        int i13 = g2 / 10;
                                                        if (g >= i13) {
                                                        }
                                                    }
                                                }
                                                it9 = it10;
                                                mayaAccessibilityService2 = mayaAccessibilityService7;
                                                j2 = j8;
                                                enumC7579tT3 = enumC7579tT4;
                                                c1264Md22 = c1264Md25;
                                                i2 = i6;
                                                elapsedRealtime = j9;
                                            }
                                            arrayList6.add(new C0849Id2(accessibilityNodeInfo6, accessibilityNodeInfo2, accessibilityNodeInfo, b(c1680Qd22, accessibilityNodeInfo6)));
                                            it9 = it10;
                                            mayaAccessibilityService2 = mayaAccessibilityService7;
                                            j2 = j8;
                                            enumC7579tT3 = enumC7579tT4;
                                            c1264Md22 = c1264Md25;
                                            i2 = i6;
                                            elapsedRealtime = j9;
                                        }
                                        accessibilityNodeInfo = accessibilityNodeInfo7;
                                        if (accessibilityNodeInfo == null) {
                                        }
                                        List list3 = JX1.a;
                                        if (accessibilityNodeInfo != null) {
                                        }
                                        if (c != null) {
                                        }
                                        if (!z3) {
                                        }
                                        intValue = -1;
                                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.N(intValue, arrayList4);
                                        if (z3) {
                                            e = MayaAccessibilityService.e(accessibilityNodeInfo);
                                            if (e != null) {
                                            }
                                            it9 = it10;
                                            mayaAccessibilityService2 = mayaAccessibilityService7;
                                            j2 = j8;
                                            enumC7579tT3 = enumC7579tT4;
                                            c1264Md22 = c1264Md25;
                                            i2 = i6;
                                            elapsedRealtime = j9;
                                        }
                                        arrayList6.add(new C0849Id2(accessibilityNodeInfo6, accessibilityNodeInfo2, accessibilityNodeInfo, b(c1680Qd22, accessibilityNodeInfo6)));
                                        it9 = it10;
                                        mayaAccessibilityService2 = mayaAccessibilityService7;
                                        j2 = j8;
                                        enumC7579tT3 = enumC7579tT4;
                                        c1264Md22 = c1264Md25;
                                        i2 = i6;
                                        elapsedRealtime = j9;
                                    } else {
                                        j8 = j2;
                                    }
                                }
                                j9 = elapsedRealtime;
                                accessibilityNodeInfo = null;
                                if (accessibilityNodeInfo == null) {
                                }
                                List list32 = JX1.a;
                                if (accessibilityNodeInfo != null) {
                                }
                                if (c != null) {
                                }
                                if (!z3) {
                                }
                                intValue = -1;
                                accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.N(intValue, arrayList4);
                                if (z3) {
                                }
                                arrayList6.add(new C0849Id2(accessibilityNodeInfo6, accessibilityNodeInfo2, accessibilityNodeInfo, b(c1680Qd22, accessibilityNodeInfo6)));
                                it9 = it10;
                                mayaAccessibilityService2 = mayaAccessibilityService7;
                                j2 = j8;
                                enumC7579tT3 = enumC7579tT4;
                                c1264Md22 = c1264Md25;
                                i2 = i6;
                                elapsedRealtime = j9;
                            }
                            enumC7579tT3 = enumC7579tT4;
                        }
                        mayaAccessibilityService4 = mayaAccessibilityService2;
                        enumC7579tT2 = enumC7579tT3;
                        j6 = j2;
                        i5 = i2;
                        c1264Md24 = c1264Md22;
                        j7 = elapsedRealtime;
                        k0 = SK.k0(arrayList6, AbstractC6467p03.a(C7002r92.Z, C7002r92.a0));
                    }
                    if (!z4 || !z3) {
                        if (!k0.isEmpty()) {
                            Iterator it15 = k0.iterator();
                            while (it15.hasNext()) {
                                if (((C0849Id2) it15.next()).b != null) {
                                    break;
                                }
                            }
                        }
                        elapsedRealtime2 = j7 - SystemClock.elapsedRealtime();
                        if (elapsedRealtime2 <= 0) {
                            return k0;
                        }
                        if (z3 || !k0.isEmpty()) {
                            mayaAccessibilityService5 = mayaAccessibilityService4;
                            j5 = j6;
                        } else {
                            j5 = j6;
                            if (elapsedRealtime2 >= j5 / 2) {
                                mayaAccessibilityService5 = mayaAccessibilityService4;
                            } else {
                                i3 = i5;
                                if (i3 < 2) {
                                    C1264Md2 c1264Md28 = c1264Md24;
                                    c1264Md28.Q = c1680Qd22;
                                    MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService4;
                                    c1264Md28.R = mayaAccessibilityService8;
                                    c1264Md28.S = z3;
                                    c1264Md28.U = j5;
                                    c1264Md28.T = z4;
                                    j4 = j7;
                                    c1264Md28.V = j4;
                                    c1264Md28.W = i3;
                                    i7 = 1;
                                    c1264Md28.Z = 1;
                                    enumC7579tT = enumC7579tT2;
                                    if (mayaAccessibilityService8.O(true, false, null, c1264Md28) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    mayaAccessibilityService3 = mayaAccessibilityService8;
                                    z6 = z4;
                                    c1264Md2 = c1264Md28;
                                    z7 = z3;
                                    i4 = i3;
                                    z5 = z7;
                                    i3 = i4 + i7;
                                    mayaAccessibilityService2 = mayaAccessibilityService3;
                                    c1680Qd23 = c1680Qd22;
                                    boolean z92 = z6;
                                    c1264Md23 = c1264Md2;
                                    z4 = z92;
                                    long j112 = j5;
                                    j3 = j4;
                                    j2 = j112;
                                    c1264Md23.Q = c1680Qd23;
                                    c1264Md23.R = mayaAccessibilityService2;
                                    c1264Md23.S = z5;
                                    c1264Md23.U = j2;
                                    c1264Md23.T = z4;
                                    c1264Md23.V = j3;
                                    c1264Md23.W = i3;
                                    c1264Md23.Z = 2;
                                    boolean z102 = z4;
                                    if (AbstractC4040fJ2.d(300L, c1264Md23) != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    z4 = z102;
                                    c1680Qd22 = c1680Qd23;
                                    z3 = z5;
                                    c1264Md27 = c1264Md23;
                                    i2 = i3;
                                } else {
                                    mayaAccessibilityService5 = mayaAccessibilityService4;
                                    enumC7579tT = enumC7579tT2;
                                    c1264Md26 = c1264Md24;
                                    c1264Md23 = c1264Md26;
                                    mayaAccessibilityService2 = mayaAccessibilityService5;
                                    z5 = z3;
                                    c1680Qd23 = c1680Qd22;
                                    long j14 = j5;
                                    j3 = j7;
                                    j2 = j14;
                                    c1264Md23.Q = c1680Qd23;
                                    c1264Md23.R = mayaAccessibilityService2;
                                    c1264Md23.S = z5;
                                    c1264Md23.U = j2;
                                    c1264Md23.T = z4;
                                    c1264Md23.V = j3;
                                    c1264Md23.W = i3;
                                    c1264Md23.Z = 2;
                                    boolean z1022 = z4;
                                    if (AbstractC4040fJ2.d(300L, c1264Md23) != enumC7579tT) {
                                    }
                                }
                            }
                        }
                        enumC7579tT = enumC7579tT2;
                        c1264Md26 = c1264Md24;
                        i3 = i5;
                        c1264Md23 = c1264Md26;
                        mayaAccessibilityService2 = mayaAccessibilityService5;
                        z5 = z3;
                        c1680Qd23 = c1680Qd22;
                        long j142 = j5;
                        j3 = j7;
                        j2 = j142;
                        c1264Md23.Q = c1680Qd23;
                        c1264Md23.R = mayaAccessibilityService2;
                        c1264Md23.S = z5;
                        c1264Md23.U = j2;
                        c1264Md23.T = z4;
                        c1264Md23.V = j3;
                        c1264Md23.W = i3;
                        c1264Md23.Z = 2;
                        boolean z10222 = z4;
                        if (AbstractC4040fJ2.d(300L, c1264Md23) != enumC7579tT) {
                        }
                    }
                    c1264Md22 = c1264Md27;
                    enumC7579tT3 = enumC7579tT;
                    elapsedRealtime = j3;
                    c1680Qd22.getClass();
                    ArrayList arrayList222 = new ArrayList();
                    C1888Sd2 c1888Sd222 = C1888Sd2.a;
                    ArrayList arrayList322 = new ArrayList();
                    if (z3) {
                    }
                    rootInActiveWindow = mayaAccessibilityService2.getRootInActiveWindow();
                    if (rootInActiveWindow != null) {
                    }
                    it = arrayList322.iterator();
                    while (it.hasNext()) {
                    }
                    arrayList = new ArrayList();
                    it2 = arrayList222.iterator();
                    while (it2.hasNext()) {
                    }
                    if (arrayList.isEmpty()) {
                    }
                    if (!z4) {
                    }
                    if (!k0.isEmpty()) {
                    }
                    elapsedRealtime2 = j7 - SystemClock.elapsedRealtime();
                    if (elapsedRealtime2 <= 0) {
                    }
                }
            }
        }
        c1680Qd2 = this;
        c1264Md2 = new C1264Md2(c1680Qd2, cs);
        Object obj2 = c1264Md2.X;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        i = c1264Md2.Z;
        if (i != 0) {
        }
    }

    public final void f(AbstractC2871ae2 abstractC2871ae2) {
        String str;
        File file = W5.a;
        String name = this.b.name();
        Locale locale = Locale.ROOT;
        String lowerCase = name.toLowerCase(locale);
        String str2 = this.c ? "on" : "off";
        String lowerCase2 = this.f.name().toLowerCase(locale);
        String str3 = this.j;
        String str4 = this.k;
        String lowerCase3 = this.g.name().toLowerCase(locale);
        String lowerCase4 = this.i.name().toLowerCase(locale);
        List list = AbstractC3873ee2.a;
        boolean z = abstractC2871ae2 instanceof C2096Ud2;
        if (z) {
            str = "done";
        } else if (abstractC2871ae2 instanceof C1992Td2) {
            str = ((C1992Td2) abstractC2871ae2).a ? "already_screen" : "already";
        } else if (abstractC2871ae2.equals(C2512Yd2.a)) {
            str = "opened_panel";
        } else if (abstractC2871ae2 instanceof C2616Zd2) {
            str = "pressed_not_confirmed";
        } else if (abstractC2871ae2.equals(C2512Yd2.c)) {
            str = "screen_only";
        } else if (abstractC2871ae2.equals(C2512Yd2.b)) {
            str = "pressed_unknown";
        } else if (abstractC2871ae2 instanceof C2304Wd2) {
            str = "needs_a11y_".concat(((C2304Wd2) abstractC2871ae2).a.name().toLowerCase(locale));
        } else if (abstractC2871ae2 instanceof C2200Vd2) {
            str = "locked";
        } else {
            if (!(abstractC2871ae2 instanceof C2408Xd2)) {
                throw new RuntimeException();
            }
            str = "not_possible";
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        StringBuilder o = AbstractC8195vw.o("SETTINGS toggle ", lowerCase, " want=", str2, " before=");
        AbstractC3637di0.o(o, lowerCase2, " via=", str3, " press=");
        AbstractC3637di0.o(o, str4, " after=", lowerCase3, " screen=");
        AbstractC3637di0.o(o, lowerCase4, " outcome=", str, " done=");
        o.append(z);
        o.append(" ms=");
        o.append(elapsedRealtime);
        o.append(" src=");
        AbstractC8195vw.y(o, this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a8 -> B:12:0x00ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum g(CS cs) {
        C1368Nd2 c1368Nd2;
        int i;
        EnumC3372ce2 enumC3372ce2;
        C1680Qd2 c1680Qd2;
        EnumC3372ce2 enumC3372ce22;
        long elapsedRealtime;
        if (cs instanceof C1368Nd2) {
            c1368Nd2 = (C1368Nd2) cs;
            int i2 = c1368Nd2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1368Nd2.U = i2 - Integer.MIN_VALUE;
                Object obj = c1368Nd2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1368Nd2.U;
                enumC3372ce2 = EnumC3372ce2.P;
                if (i != 0) {
                    LX2.c(obj);
                    c1368Nd2.Q = this;
                    c1368Nd2.U = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C4626he2(this.a, this.b, null), c1368Nd2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1680Qd2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            elapsedRealtime = c1368Nd2.R;
                            c1680Qd2 = c1368Nd2.Q;
                            LX2.c(obj);
                            Context context = c1680Qd2.a;
                            c1368Nd2.Q = c1680Qd2;
                            c1368Nd2.R = elapsedRealtime;
                            c1368Nd2.U = 3;
                            obj = KX2.h(AbstractC7349sY.b, new C4626he2(context, c1680Qd2.b, null), c1368Nd2);
                            if (obj == enumC7579tT) {
                            }
                            enumC3372ce22 = (EnumC3372ce2) obj;
                            if (enumC3372ce22 == enumC3372ce2) {
                            }
                            if (enumC3372ce22 != enumC3372ce2) {
                            }
                            return enumC3372ce22;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        elapsedRealtime = c1368Nd2.R;
                        c1680Qd2 = c1368Nd2.Q;
                        LX2.c(obj);
                        enumC3372ce22 = (EnumC3372ce2) obj;
                        if (enumC3372ce22 == enumC3372ce2 && SystemClock.elapsedRealtime() < elapsedRealtime) {
                            c1368Nd2.Q = c1680Qd2;
                            c1368Nd2.R = elapsedRealtime;
                            c1368Nd2.U = 2;
                            if (AbstractC4040fJ2.d(200L, c1368Nd2) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            Context context2 = c1680Qd2.a;
                            c1368Nd2.Q = c1680Qd2;
                            c1368Nd2.R = elapsedRealtime;
                            c1368Nd2.U = 3;
                            obj = KX2.h(AbstractC7349sY.b, new C4626he2(context2, c1680Qd2.b, null), c1368Nd2);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            enumC3372ce22 = (EnumC3372ce2) obj;
                            if (enumC3372ce22 == enumC3372ce2) {
                                c1368Nd2.Q = c1680Qd2;
                                c1368Nd2.R = elapsedRealtime;
                                c1368Nd2.U = 2;
                                if (AbstractC4040fJ2.d(200L, c1368Nd2) == enumC7579tT) {
                                }
                                Context context22 = c1680Qd2.a;
                                c1368Nd2.Q = c1680Qd2;
                                c1368Nd2.R = elapsedRealtime;
                                c1368Nd2.U = 3;
                                obj = KX2.h(AbstractC7349sY.b, new C4626he2(context22, c1680Qd2.b, null), c1368Nd2);
                                if (obj == enumC7579tT) {
                                }
                                enumC3372ce22 = (EnumC3372ce2) obj;
                                if (enumC3372ce22 == enumC3372ce2) {
                                }
                            }
                        }
                        if (enumC3372ce22 != enumC3372ce2) {
                            c1680Qd2.h = enumC3372ce22;
                        }
                        return enumC3372ce22;
                    }
                    c1680Qd2 = c1368Nd2.Q;
                    LX2.c(obj);
                }
                enumC3372ce22 = (EnumC3372ce2) obj;
                List list = AbstractC3873ee2.a;
                if (c1680Qd2.f == enumC3372ce2 && enumC3372ce22 == enumC3372ce2) {
                    elapsedRealtime = SystemClock.elapsedRealtime() + 3000;
                    if (enumC3372ce22 == enumC3372ce2) {
                    }
                }
                if (enumC3372ce22 != enumC3372ce2) {
                }
                return enumC3372ce22;
            }
        }
        c1368Nd2 = new C1368Nd2(this, cs);
        Object obj2 = c1368Nd2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1368Nd2.U;
        enumC3372ce2 = EnumC3372ce2.P;
        if (i != 0) {
        }
        enumC3372ce22 = (EnumC3372ce2) obj2;
        List list2 = AbstractC3873ee2.a;
        if (c1680Qd2.f == enumC3372ce2 && enumC3372ce22 == enumC3372ce2) {
        }
        if (enumC3372ce22 != enumC3372ce2) {
        }
        return enumC3372ce22;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(39:132|(1:134)|135|(3:247|(3:250|(34:252|253|140|141|142|143|(1:145)|146|147|148|(1:150)(1:240)|(1:239)(1:154)|155|156|(1:158)|159|(1:161)(1:237)|162|163|167|(1:210)(1:173)|174|175|(2:(2:178|(2:180|(1:201))(1:202))(2:203|(0))|182)(3:207|(0)|182)|(1:184)(1:200)|185|(2:186|(3:188|(2:190|191)(2:196|197)|(1:193)(1:195))(2:198|199))|194|13|(2:15|(2:17|(1:19)(3:20|21|(2:23|(1:25)(3:26|27|(2:29|30)(5:31|32|33|13|(0))))(3:34|13|(0))))(2:35|(1:37)(3:38|39|(4:41|(1:43)(1:46)|44|45)(3:47|(3:49|(1:56)(1:52)|(2:54|55))|(4:58|(1:60)|61|(2:69|(4:71|(1:75)|76|77)(3:78|79|(1:111)(5:81|(1:83)(1:110)|(1:85)(4:103|(1:105)(1:109)|(1:107)|108)|86|(1:88)(3:89|90|(1:(2:95|(1:97)(4:98|12|13|(0)))(6:99|(4:101|102|13|(0))|32|33|13|(0)))(2:92|93)))))(3:(2:64|(1:66))|67|68))(3:112|79|(0)(0))))))|(1:116)|(1:118)(1:121)|119|120)(1:254)|248)|255)|139|140|141|142|143|(0)|146|147|148|(0)(0)|(1:152)|239|155|156|(0)|159|(0)(0)|162|163|167|(2:169|171)|210|174|175|(0)(0)|(0)(0)|185|(3:186|(0)(0)|195)|194|13|(0)|(1:116)|(0)(0)|119|120) */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0380, code lost:
    
        if (r7 != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0382, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0388, code lost:
    
        if (r5 != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x01c0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x01d3, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x019f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x01a0, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0028. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bd A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:148:0x01b3, B:150:0x01bd, B:152:0x01c5, B:155:0x01ce), top: B:147:0x01b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0598  */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r4v20, types: [Qd2] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x044c -> B:13:0x03cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x05b1 -> B:12:0x05b4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        C1472Od2 c1472Od2;
        C1680Qd2 c1680Qd2;
        C1680Qd2 c1680Qd22;
        EnumC3372ce2 enumC3372ce2;
        C1680Qd2 c1680Qd23;
        String str;
        char c;
        boolean z;
        boolean z2;
        List singletonList;
        int ordinal;
        char c2;
        boolean z3;
        int i;
        Iterator it;
        Object obj;
        C3623de2 c3623de2;
        Iterator it2;
        MayaAccessibilityService mayaAccessibilityService;
        int i2;
        int i3;
        C1680Qd2 c1680Qd24;
        MayaAccessibilityService mayaAccessibilityService2;
        Iterator it3;
        C1680Qd2 c1680Qd25;
        int i4;
        C3623de2 c3623de22;
        Iterator it4;
        C3623de2 c3623de23;
        ?? r12;
        MayaAccessibilityService mayaAccessibilityService3;
        C1680Qd2 c1680Qd26;
        C1680Qd2 c1680Qd27;
        boolean z4;
        int i5;
        int i6;
        ?? r7;
        AbstractC2871ae2 abstractC2871ae2;
        MayaAccessibilityService mayaAccessibilityService4;
        int i7;
        ?? r4;
        MayaAccessibilityService mayaAccessibilityService5;
        String concat;
        if (cs instanceof C1472Od2) {
            c1472Od2 = (C1472Od2) cs;
            int i8 = c1472Od2.a0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c1472Od2.a0 = i8 - Integer.MIN_VALUE;
                Object obj2 = c1472Od2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c1472Od2.a0) {
                    case 0:
                        LX2.c(obj2);
                        c1472Od2.Q = this;
                        c1472Od2.R = this;
                        c1472Od2.a0 = 1;
                        obj2 = KX2.h(AbstractC7349sY.b, new C4626he2(this.a, this.b, null), c1472Od2);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1680Qd2 = this;
                        c1680Qd22 = c1680Qd2;
                        c1680Qd2.f = (EnumC3372ce2) obj2;
                        enumC3372ce2 = c1680Qd22.f;
                        c1680Qd22.g = enumC3372ce2;
                        c1680Qd22.h = enumC3372ce2;
                        if (!enumC3372ce2.a(c1680Qd22.c)) {
                            C1992Td2 c1992Td2 = new C1992Td2(false);
                            c1680Qd22.f(c1992Td2);
                            return c1992Td2;
                        }
                        c1472Od2.Q = c1680Qd22;
                        c1472Od2.R = null;
                        c1472Od2.a0 = 2;
                        obj2 = KX2.h(AbstractC7349sY.b, new C4375ge2(c1680Qd22.a, c1680Qd22.b, null), c1472Od2);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1680Qd23 = c1680Qd22;
                        str = (String) obj2;
                        if (str == null) {
                            C2408Xd2 c2408Xd2 = new C2408Xd2(str);
                            c1680Qd23.f(c2408Xd2);
                            return c2408Xd2;
                        }
                        List list = AbstractC3873ee2.a;
                        HX1 hx1 = c1680Qd23.b;
                        int i9 = Build.VERSION.SDK_INT;
                        String str2 = Build.MANUFACTURER;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String obj3 = AbstractC1564Pa2.s0(str2.toLowerCase(Locale.ROOT)).toString();
                        List list2 = AbstractC3873ee2.a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it5 = list2.iterator();
                            while (it5.hasNext()) {
                                if (AbstractC2396Xa2.u(obj3, (String) it5.next(), false)) {
                                    c = 1;
                                    Context applicationContext = c1680Qd23.a.getApplicationContext();
                                    Object rk1 = Boolean.valueOf(Settings.System.canWrite(applicationContext));
                                    Boolean bool = Boolean.FALSE;
                                    z = rk1 instanceof RK1;
                                    Object obj4 = rk1;
                                    if (z) {
                                        obj4 = bool;
                                    }
                                    boolean booleanValue = ((Boolean) obj4).booleanValue();
                                    Object systemService = applicationContext.getSystemService("notification");
                                    NotificationManager notificationManager = !(systemService instanceof NotificationManager) ? (NotificationManager) systemService : null;
                                    Object rk12 = Boolean.valueOf(notificationManager == null && notificationManager.isNotificationPolicyAccessGranted());
                                    Boolean bool2 = Boolean.FALSE;
                                    z2 = rk12 instanceof RK1;
                                    Object obj5 = rk12;
                                    if (z2) {
                                        obj5 = bool2;
                                    }
                                    boolean booleanValue2 = ((Boolean) obj5).booleanValue();
                                    boolean n = Build.VERSION.SDK_INT < 31 ? C8356wZ2.n(applicationContext, "android.permission.BLUETOOTH_CONNECT") : true;
                                    boolean n2 = C8356wZ2.n(applicationContext, "android.permission.CHANGE_WIFI_STATE");
                                    switch (hx1) {
                                        case null:
                                            if (i9 < 29) {
                                                singletonList = Collections.singletonList(AbstractC3873ee2.a("android.settings.WIFI_SETTINGS"));
                                                break;
                                            } else {
                                                singletonList = TK.m(AbstractC3873ee2.a("android.settings.panel.action.WIFI"), AbstractC3873ee2.a("android.settings.WIFI_SETTINGS"));
                                                break;
                                            }
                                        case 1:
                                            singletonList = Collections.singletonList(AbstractC3873ee2.a("android.settings.BLUETOOTH_SETTINGS"));
                                            break;
                                        case 2:
                                            if (c == 1 && 29 <= i9 && i9 < 31) {
                                                singletonList = TK.m(AbstractC3873ee2.a("android.settings.panel.action.INTERNET_CONNECTIVITY"), AbstractC3873ee2.a("android.settings.DATA_ROAMING_SETTINGS"));
                                                break;
                                            } else if (c != 1) {
                                                if (i9 < 28) {
                                                    singletonList = Collections.singletonList(AbstractC3873ee2.a("android.settings.DATA_ROAMING_SETTINGS"));
                                                    break;
                                                } else {
                                                    singletonList = TK.m(AbstractC3873ee2.a("android.settings.DATA_ROAMING_SETTINGS"), AbstractC3873ee2.a("android.settings.DATA_USAGE_SETTINGS"));
                                                    break;
                                                }
                                            } else {
                                                singletonList = TK.m(AbstractC3873ee2.a("android.settings.DATA_ROAMING_SETTINGS"), AbstractC3873ee2.a("android.settings.NETWORK_OPERATOR_SETTINGS"));
                                                break;
                                            }
                                        case 3:
                                            singletonList = TK.m(AbstractC3873ee2.a("android.settings.AIRPLANE_MODE_SETTINGS"), AbstractC3873ee2.a("android.settings.WIRELESS_SETTINGS"));
                                            break;
                                        case 4:
                                            singletonList = Collections.singletonList(AbstractC3873ee2.a("android.settings.LOCATION_SOURCE_SETTINGS"));
                                            break;
                                        case 5:
                                            if (i9 < 29) {
                                                singletonList = Collections.singletonList(AbstractC3873ee2.a("android.settings.NFC_SETTINGS"));
                                                break;
                                            } else {
                                                singletonList = TK.m(AbstractC3873ee2.a("android.settings.panel.action.NFC"), AbstractC3873ee2.a("android.settings.NFC_SETTINGS"));
                                                break;
                                            }
                                        case 6:
                                            singletonList = TK.m(new C3623de2(2, 2, null, "com.android.settings", "com.android.settings.TetherSettings"), AbstractC3873ee2.a("android.settings.TETHER_SETTINGS"));
                                            break;
                                        case 7:
                                            singletonList = TK.m(AbstractC3873ee2.a("android.settings.DARK_THEME_SETTINGS"), AbstractC3873ee2.a("android.settings.DISPLAY_SETTINGS"));
                                            break;
                                        case 8:
                                            singletonList = TK.m(AbstractC3873ee2.a("android.settings.AUTO_ROTATE_SETTINGS"), AbstractC3873ee2.a("android.settings.DISPLAY_SETTINGS"));
                                            break;
                                        case 9:
                                            singletonList = Collections.singletonList(AbstractC3873ee2.a("android.settings.BATTERY_SAVER_SETTINGS"));
                                            break;
                                        case 10:
                                            singletonList = Collections.singletonList(AbstractC3873ee2.a("android.settings.ZEN_MODE_SETTINGS"));
                                            break;
                                        default:
                                            throw new RuntimeException();
                                    }
                                    C3623de2 c3623de24 = new C3623de2(3, 14, null, null, null);
                                    List l0 = SK.l0((hx1 != HX1.DND || (c == 2 && AbstractC3873ee2.b.contains(hx1))) ? SK.d0(singletonList, Collections.singletonList(c3623de24)) : SK.e0(c3623de24, singletonList), 3);
                                    ordinal = hx1.ordinal();
                                    if (ordinal == 0) {
                                        if (ordinal != 1) {
                                            c2 = '\b';
                                            if (ordinal == 8) {
                                                z3 = booleanValue;
                                            } else if (ordinal == 10) {
                                                z3 = booleanValue2;
                                            }
                                        } else {
                                            c2 = '\b';
                                            if (i9 < 33) {
                                            }
                                        }
                                        z3 = false;
                                    } else {
                                        c2 = '\b';
                                        if (i9 < 29) {
                                        }
                                        z3 = false;
                                    }
                                    if (z3) {
                                        i = 2;
                                    } else {
                                        i = 2;
                                        l0 = SK.d0(l0, Collections.singletonList(new C3623de2(1, 14, null, null, null)));
                                    }
                                    it = l0.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            obj = null;
                                        } else {
                                            obj = it.next();
                                            if (((C3623de2) obj).a == i) {
                                            }
                                        }
                                    }
                                    c3623de2 = (C3623de2) obj;
                                    it2 = l0.iterator();
                                    mayaAccessibilityService = null;
                                    i2 = 0;
                                    C1680Qd2 c1680Qd28 = c1680Qd23;
                                    r7 = i2;
                                    if (it2.hasNext()) {
                                        c3623de22 = (C3623de2) it2.next();
                                        if (c3623de22.a == 1) {
                                            c1680Qd23.j = "direct";
                                            c1472Od2.Q = c1680Qd23;
                                            c1472Od2.R = c3623de2;
                                            c1472Od2.S = mayaAccessibilityService;
                                            c1472Od2.T = it2;
                                            c1472Od2.U = null;
                                            c1472Od2.W = i2 == true ? 1 : 0;
                                            c1472Od2.a0 = 3;
                                            Object h = KX2.h(AbstractC7349sY.b, new C4124fe2(c1680Qd23.a, c1680Qd23.b, c1680Qd23.c, null), c1472Od2);
                                            if (h == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            c1680Qd24 = c1680Qd23;
                                            mayaAccessibilityService2 = mayaAccessibilityService;
                                            i3 = i2 == true ? 1 : 0;
                                            it3 = it2;
                                            obj2 = h;
                                            if (((Boolean) obj2).booleanValue()) {
                                                i2 = i3;
                                                it2 = it3;
                                                mayaAccessibilityService = mayaAccessibilityService2;
                                                c1680Qd23 = c1680Qd24;
                                                C1680Qd2 c1680Qd282 = c1680Qd23;
                                                r7 = i2;
                                                if (it2.hasNext()) {
                                                }
                                            } else {
                                                c1680Qd24.l = true;
                                                c1472Od2.Q = c1680Qd24;
                                                c1472Od2.R = c3623de2;
                                                c1472Od2.S = mayaAccessibilityService2;
                                                c1472Od2.T = it3;
                                                c1472Od2.U = c1680Qd24;
                                                c1472Od2.W = i3;
                                                c1472Od2.a0 = 4;
                                                obj2 = c1680Qd24.a(4000L, c1472Od2);
                                                if (obj2 == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                c1680Qd25 = c1680Qd24;
                                                c1680Qd24.g = (EnumC3372ce2) obj2;
                                                if (!c1680Qd25.g.a(c1680Qd25.c)) {
                                                    C2096Ud2 c2096Ud2 = new C2096Ud2("direct");
                                                    c1680Qd25.f(c2096Ud2);
                                                    return c2096Ud2;
                                                }
                                                i2 = i3;
                                                it2 = it3;
                                                mayaAccessibilityService = mayaAccessibilityService2;
                                                c1680Qd23 = c1680Qd25;
                                                C1680Qd2 c1680Qd2822 = c1680Qd23;
                                                r7 = i2;
                                                if (it2.hasNext()) {
                                                }
                                            }
                                        } else {
                                            r12 = true;
                                            c1472Od2.Q = c1680Qd23;
                                            c1472Od2.R = c3623de2;
                                            c1472Od2.S = mayaAccessibilityService;
                                            c1472Od2.T = it2;
                                            c1472Od2.U = c3623de22;
                                            c1472Od2.V = c1680Qd23;
                                            c1472Od2.W = i2 == true ? 1 : 0;
                                            c1472Od2.a0 = 5;
                                            Enum g = c1680Qd23.g(c1472Od2);
                                            if (g == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            c1680Qd27 = c1680Qd23;
                                            c3623de23 = c3623de2;
                                            i4 = i2 == true ? 1 : 0;
                                            mayaAccessibilityService3 = mayaAccessibilityService;
                                            c1680Qd26 = c1680Qd27;
                                            it4 = it2;
                                            obj2 = g;
                                            c1680Qd26.g = (EnumC3372ce2) obj2;
                                            if (!c1680Qd27.g.a(c1680Qd27.c)) {
                                                List list3 = AbstractC3873ee2.a;
                                                AbstractC2871ae2 c2096Ud22 = c1680Qd27.l ? new C2096Ud2(c1680Qd27.j) : new C1992Td2(false);
                                                c1680Qd27.f(c2096Ud22);
                                                return c2096Ud22;
                                            }
                                            z4 = false;
                                            if (c1680Qd27.l) {
                                                List list4 = AbstractC3873ee2.a;
                                                EnumC3372ce2 enumC3372ce22 = c1680Qd27.f;
                                                EnumC3372ce2 enumC3372ce23 = c1680Qd27.g;
                                                EnumC3372ce2 enumC3372ce24 = EnumC3372ce2.P;
                                                if ((enumC3372ce22 == enumC3372ce24 || enumC3372ce23 != enumC3372ce24) ? false : r12) {
                                                    C2616Zd2 c2616Zd2 = new C2616Zd2(enumC3372ce24);
                                                    c1680Qd27.f(c2616Zd2);
                                                    return c2616Zd2;
                                                }
                                            }
                                            if (mayaAccessibilityService3 == null) {
                                                C3707e c3707e = C3707e.a;
                                                c1472Od2.Q = c1680Qd27;
                                                c1472Od2.R = c3623de23;
                                                c1472Od2.S = it4;
                                                c1472Od2.T = c3623de22;
                                                c1472Od2.U = null;
                                                c1472Od2.V = null;
                                                c1472Od2.W = i4;
                                                c1472Od2.a0 = 6;
                                                obj2 = C3707e.a.a(2500L, c1472Od2);
                                                if (obj2 == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                mayaAccessibilityService5 = (MayaAccessibilityService) obj2;
                                                if (mayaAccessibilityService5 == null) {
                                                    if (c3623de23 != null) {
                                                        C1888Sd2 c1888Sd2 = C1888Sd2.a;
                                                        if (C1888Sd2.d(c1680Qd27.a, c3623de23)) {
                                                            z4 = r12;
                                                        }
                                                    }
                                                    C3707e c3707e2 = C3707e.a;
                                                    C2304Wd2 c2304Wd2 = new C2304Wd2(C3707e.l(c1680Qd27.a), z4, C3707e.e(c1680Qd27.a));
                                                    c1680Qd27.f(c2304Wd2);
                                                    return c2304Wd2;
                                                }
                                                if (!WZ2.a(c1680Qd27.a)) {
                                                    if (c3623de23 != null && C1888Sd2.d(mayaAccessibilityService5, c3623de23)) {
                                                        z4 = r12;
                                                    }
                                                    C2200Vd2 c2200Vd2 = new C2200Vd2(z4);
                                                    c1680Qd27.f(c2200Vd2);
                                                    return c2200Vd2;
                                                }
                                                C8356wZ2.E("settings switch: ".concat(c1680Qd27.b.name().toLowerCase(Locale.ROOT)));
                                                i7 = i4;
                                                r4 = c1680Qd27;
                                                c3623de2 = c3623de23;
                                                if (SystemClock.elapsedRealtime() - r4.e > 15000) {
                                                    mayaAccessibilityService = mayaAccessibilityService5;
                                                    c1680Qd2822 = r4;
                                                    r7 = i7;
                                                } else {
                                                    ?? r5 = c3623de22.a == 3 ? r12 : 0;
                                                    if (r5 != 0) {
                                                        concat = "tile";
                                                    } else {
                                                        String str3 = c3623de22.b;
                                                        if (str3.length() == 0 ? r12 : false) {
                                                            str3 = c3623de22.d;
                                                        }
                                                        concat = "page:".concat(AbstractC1564Pa2.j0(str3, '.', str3));
                                                    }
                                                    r4.j = concat;
                                                    c1472Od2.Q = r4;
                                                    c1472Od2.R = c3623de2;
                                                    c1472Od2.S = mayaAccessibilityService5;
                                                    c1472Od2.T = it4;
                                                    c1472Od2.U = null;
                                                    c1472Od2.V = null;
                                                    c1472Od2.W = i7 == true ? 1 : 0;
                                                    c1472Od2.X = r5;
                                                    c1472Od2.a0 = 7;
                                                    Object d = r4.d(mayaAccessibilityService5, c3623de22, r5, c1472Od2);
                                                    if (d == enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                    c1680Qd25 = r4;
                                                    i5 = r5;
                                                    Iterator it6 = it4;
                                                    mayaAccessibilityService2 = mayaAccessibilityService5;
                                                    obj2 = d;
                                                    it3 = it6;
                                                    i6 = i7;
                                                    abstractC2871ae2 = (AbstractC2871ae2) obj2;
                                                    if (abstractC2871ae2 != null) {
                                                        c1680Qd25.f(abstractC2871ae2);
                                                        return abstractC2871ae2;
                                                    }
                                                    if (i5 != 0) {
                                                        C1888Sd2 c1888Sd22 = C1888Sd2.a;
                                                        c1472Od2.Q = c1680Qd25;
                                                        c1472Od2.R = c3623de2;
                                                        c1472Od2.S = mayaAccessibilityService2;
                                                        c1472Od2.T = it3;
                                                        c1472Od2.W = i6 == true ? 1 : 0;
                                                        c1472Od2.a0 = 8;
                                                        if (C1888Sd2.a(mayaAccessibilityService2, c1472Od2) == enumC7579tT) {
                                                            return enumC7579tT;
                                                        }
                                                        it2 = it3;
                                                        mayaAccessibilityService4 = mayaAccessibilityService2;
                                                        c1680Qd23 = c1680Qd25;
                                                        i2 = i6;
                                                        mayaAccessibilityService = mayaAccessibilityService4;
                                                        C1680Qd2 c1680Qd28222 = c1680Qd23;
                                                        r7 = i2;
                                                        if (it2.hasNext()) {
                                                        }
                                                    } else {
                                                        i2 = i6;
                                                        if (c1680Qd25.m) {
                                                            it2 = it3;
                                                            mayaAccessibilityService = mayaAccessibilityService2;
                                                            i2 = r12;
                                                            c1680Qd23 = c1680Qd25;
                                                            C1680Qd2 c1680Qd282222 = c1680Qd23;
                                                            r7 = i2;
                                                            if (it2.hasNext()) {
                                                            }
                                                        }
                                                        it2 = it3;
                                                        mayaAccessibilityService = mayaAccessibilityService2;
                                                        c1680Qd23 = c1680Qd25;
                                                        C1680Qd2 c1680Qd2822222 = c1680Qd23;
                                                        r7 = i2;
                                                        if (it2.hasNext()) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                mayaAccessibilityService5 = mayaAccessibilityService3;
                                                c3623de2 = c3623de23;
                                                i7 = i4;
                                                r4 = c1680Qd27;
                                                if (SystemClock.elapsedRealtime() - r4.e > 15000) {
                                                }
                                            }
                                        }
                                    }
                                    if (r7 == 0 && mayaAccessibilityService != null && c3623de2 != null) {
                                        r7 = C1888Sd2.d(mayaAccessibilityService, c3623de2);
                                    }
                                    AbstractC2871ae2 c2408Xd22 = r7 != 0 ? C2512Yd2.a : new C2408Xd2(AbstractC1815Rl1.g("is phone pe ", c1680Qd2822222.b.N, " ka page nahi khul paaya."));
                                    c1680Qd2822222.f(c2408Xd22);
                                    return c2408Xd22;
                                }
                            }
                        }
                        c = 2;
                        Context applicationContext2 = c1680Qd23.a.getApplicationContext();
                        Object rk13 = Boolean.valueOf(Settings.System.canWrite(applicationContext2));
                        Boolean bool3 = Boolean.FALSE;
                        z = rk13 instanceof RK1;
                        Object obj42 = rk13;
                        if (z) {
                        }
                        boolean booleanValue3 = ((Boolean) obj42).booleanValue();
                        Object systemService2 = applicationContext2.getSystemService("notification");
                        if (!(systemService2 instanceof NotificationManager)) {
                        }
                        Object rk122 = Boolean.valueOf(notificationManager == null && notificationManager.isNotificationPolicyAccessGranted());
                        Boolean bool22 = Boolean.FALSE;
                        z2 = rk122 instanceof RK1;
                        Object obj52 = rk122;
                        if (z2) {
                        }
                        boolean booleanValue22 = ((Boolean) obj52).booleanValue();
                        if (Build.VERSION.SDK_INT < 31) {
                        }
                        boolean n22 = C8356wZ2.n(applicationContext2, "android.permission.CHANGE_WIFI_STATE");
                        switch (hx1) {
                        }
                        C3623de2 c3623de242 = new C3623de2(3, 14, null, null, null);
                        List l02 = SK.l0((hx1 != HX1.DND || (c == 2 && AbstractC3873ee2.b.contains(hx1))) ? SK.d0(singletonList, Collections.singletonList(c3623de242)) : SK.e0(c3623de242, singletonList), 3);
                        ordinal = hx1.ordinal();
                        if (ordinal == 0) {
                        }
                        if (z3) {
                        }
                        it = l02.iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        c3623de2 = (C3623de2) obj;
                        it2 = l02.iterator();
                        mayaAccessibilityService = null;
                        i2 = 0;
                        C1680Qd2 c1680Qd28222222 = c1680Qd23;
                        r7 = i2;
                        if (it2.hasNext()) {
                        }
                        if (r7 == 0) {
                            r7 = C1888Sd2.d(mayaAccessibilityService, c3623de2);
                        }
                        if (r7 != 0) {
                        }
                        c1680Qd28222222.f(c2408Xd22);
                        return c2408Xd22;
                    case 1:
                        c1680Qd2 = (C1680Qd2) c1472Od2.R;
                        c1680Qd22 = c1472Od2.Q;
                        LX2.c(obj2);
                        c1680Qd2.f = (EnumC3372ce2) obj2;
                        enumC3372ce2 = c1680Qd22.f;
                        c1680Qd22.g = enumC3372ce2;
                        c1680Qd22.h = enumC3372ce2;
                        if (!enumC3372ce2.a(c1680Qd22.c)) {
                        }
                        break;
                    case 2:
                        C1680Qd2 c1680Qd29 = c1472Od2.Q;
                        LX2.c(obj2);
                        c1680Qd23 = c1680Qd29;
                        str = (String) obj2;
                        if (str == null) {
                        }
                        break;
                    case 3:
                        i3 = c1472Od2.W;
                        Iterator it7 = (Iterator) c1472Od2.T;
                        MayaAccessibilityService mayaAccessibilityService6 = (MayaAccessibilityService) c1472Od2.S;
                        C3623de2 c3623de25 = (C3623de2) c1472Od2.R;
                        c1680Qd24 = c1472Od2.Q;
                        LX2.c(obj2);
                        c3623de2 = c3623de25;
                        mayaAccessibilityService2 = mayaAccessibilityService6;
                        it3 = it7;
                        if (((Boolean) obj2).booleanValue()) {
                        }
                        break;
                    case 4:
                        i3 = c1472Od2.W;
                        C1680Qd2 c1680Qd210 = (C1680Qd2) c1472Od2.U;
                        it3 = (Iterator) c1472Od2.T;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c1472Od2.S;
                        C3623de2 c3623de26 = (C3623de2) c1472Od2.R;
                        c1680Qd25 = c1472Od2.Q;
                        LX2.c(obj2);
                        c3623de2 = c3623de26;
                        c1680Qd24 = c1680Qd210;
                        c1680Qd24.g = (EnumC3372ce2) obj2;
                        if (!c1680Qd25.g.a(c1680Qd25.c)) {
                        }
                        break;
                    case 5:
                        i4 = c1472Od2.W;
                        C1680Qd2 c1680Qd211 = c1472Od2.V;
                        c3623de22 = (C3623de2) c1472Od2.U;
                        it4 = (Iterator) c1472Od2.T;
                        MayaAccessibilityService mayaAccessibilityService7 = (MayaAccessibilityService) c1472Od2.S;
                        c3623de23 = (C3623de2) c1472Od2.R;
                        C1680Qd2 c1680Qd212 = c1472Od2.Q;
                        LX2.c(obj2);
                        r12 = true;
                        mayaAccessibilityService3 = mayaAccessibilityService7;
                        c1680Qd26 = c1680Qd211;
                        c1680Qd27 = c1680Qd212;
                        c1680Qd26.g = (EnumC3372ce2) obj2;
                        if (!c1680Qd27.g.a(c1680Qd27.c)) {
                        }
                        break;
                    case 6:
                        i4 = c1472Od2.W;
                        C3623de2 c3623de27 = (C3623de2) c1472Od2.T;
                        Iterator it8 = (Iterator) c1472Od2.S;
                        C3623de2 c3623de28 = (C3623de2) c1472Od2.R;
                        c1680Qd27 = c1472Od2.Q;
                        LX2.c(obj2);
                        r12 = true;
                        z4 = false;
                        c3623de23 = c3623de28;
                        it4 = it8;
                        c3623de22 = c3623de27;
                        mayaAccessibilityService5 = (MayaAccessibilityService) obj2;
                        if (mayaAccessibilityService5 == null) {
                        }
                        break;
                    case 7:
                        i5 = c1472Od2.X;
                        int i10 = c1472Od2.W;
                        it3 = (Iterator) c1472Od2.T;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c1472Od2.S;
                        C3623de2 c3623de29 = (C3623de2) c1472Od2.R;
                        c1680Qd25 = c1472Od2.Q;
                        LX2.c(obj2);
                        i6 = i10;
                        r12 = true;
                        c3623de2 = c3623de29;
                        abstractC2871ae2 = (AbstractC2871ae2) obj2;
                        if (abstractC2871ae2 != null) {
                        }
                        break;
                    case 8:
                        int i11 = c1472Od2.W;
                        Iterator it9 = (Iterator) c1472Od2.T;
                        mayaAccessibilityService4 = (MayaAccessibilityService) c1472Od2.S;
                        C3623de2 c3623de210 = (C3623de2) c1472Od2.R;
                        C1680Qd2 c1680Qd213 = c1472Od2.Q;
                        LX2.c(obj2);
                        i2 = i11;
                        it2 = it9;
                        c1680Qd23 = c1680Qd213;
                        c3623de2 = c3623de210;
                        mayaAccessibilityService = mayaAccessibilityService4;
                        C1680Qd2 c1680Qd282222222 = c1680Qd23;
                        r7 = i2;
                        if (it2.hasNext()) {
                        }
                        if (r7 == 0) {
                        }
                        if (r7 != 0) {
                        }
                        c1680Qd282222222.f(c2408Xd22);
                        return c2408Xd22;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1472Od2 = new C1472Od2(this, cs);
        Object obj22 = c1472Od2.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c1472Od2.a0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(C0849Id2 c0849Id2, CS cs) {
        C1576Pd2 c1576Pd2;
        int i;
        EnumC3372ce2 enumC3372ce2;
        long j;
        C1680Qd2 c1680Qd2;
        C0849Id2 c0849Id22;
        C1680Qd2 c1680Qd22;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object rk1;
        EnumC3372ce2 f;
        C1680Qd2 c1680Qd23;
        if (cs instanceof C1576Pd2) {
            c1576Pd2 = (C1576Pd2) cs;
            int i2 = c1576Pd2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1576Pd2.V = i2 - Integer.MIN_VALUE;
                Object obj = c1576Pd2.T;
                Object obj2 = EnumC7579tT.N;
                i = c1576Pd2.V;
                enumC3372ce2 = EnumC3372ce2.P;
                if (i != 0) {
                    LX2.c(obj);
                    if (this.h == enumC3372ce2) {
                        j = 1200;
                    } else {
                        List list = AbstractC3873ee2.a;
                        HX1 hx1 = HX1.WIFI;
                        HX1 hx12 = this.b;
                        j = (hx12 == hx1 || hx12 == HX1.BLUETOOTH || hx12 == HX1.HOTSPOT || hx12 == HX1.MOBILE_DATA || hx12 == HX1.AIRPLANE || hx12 == HX1.NFC) ? 4000L : 2000L;
                    }
                    c1576Pd2.Q = this;
                    c1576Pd2.R = c0849Id2;
                    c1576Pd2.S = this;
                    c1576Pd2.V = 1;
                    obj = a(j, c1576Pd2);
                    if (obj == obj2) {
                        return obj2;
                    }
                    c1680Qd2 = this;
                    c0849Id22 = c0849Id2;
                    c1680Qd22 = c1680Qd2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1680Qd23 = c1576Pd2.Q;
                        LX2.c(obj);
                        c1680Qd23.g = (EnumC3372ce2) obj;
                        return C0589Fq2.a;
                    }
                    c1680Qd22 = c1576Pd2.S;
                    c0849Id22 = c1576Pd2.R;
                    c1680Qd2 = c1576Pd2.Q;
                    LX2.c(obj);
                }
                c1680Qd22.g = (EnumC3372ce2) obj;
                C1888Sd2 c1888Sd2 = C1888Sd2.a;
                accessibilityNodeInfo = c0849Id22.b;
                if (accessibilityNodeInfo != null) {
                    try {
                        rk1 = Boolean.valueOf(accessibilityNodeInfo.refresh());
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj3;
                    }
                    if (((Boolean) rk1).booleanValue()) {
                        f = C1888Sd2.f(accessibilityNodeInfo);
                        c1680Qd2.i = f;
                        if (c1680Qd2.h != enumC3372ce2) {
                            EnumC3372ce2 enumC3372ce22 = c1680Qd2.g;
                            boolean z = c1680Qd2.c;
                            if (!enumC3372ce22.a(z) && c1680Qd2.i.a(z)) {
                                c1576Pd2.Q = c1680Qd2;
                                c1576Pd2.R = null;
                                c1576Pd2.S = null;
                                c1576Pd2.V = 2;
                                obj = c1680Qd2.a(3000L, c1576Pd2);
                                if (obj == obj2) {
                                    return obj2;
                                }
                                c1680Qd23 = c1680Qd2;
                                c1680Qd23.g = (EnumC3372ce2) obj;
                            }
                        }
                        return C0589Fq2.a;
                    }
                }
                f = enumC3372ce2;
                c1680Qd2.i = f;
                if (c1680Qd2.h != enumC3372ce2) {
                }
                return C0589Fq2.a;
            }
        }
        c1576Pd2 = new C1576Pd2(this, cs);
        Object obj4 = c1576Pd2.T;
        Object obj22 = EnumC7579tT.N;
        i = c1576Pd2.V;
        enumC3372ce2 = EnumC3372ce2.P;
        if (i != 0) {
        }
        c1680Qd22.g = (EnumC3372ce2) obj4;
        C1888Sd2 c1888Sd22 = C1888Sd2.a;
        accessibilityNodeInfo = c0849Id22.b;
        if (accessibilityNodeInfo != null) {
        }
        f = enumC3372ce2;
        c1680Qd2.i = f;
        if (c1680Qd2.h != enumC3372ce2) {
        }
        return C0589Fq2.a;
    }
}

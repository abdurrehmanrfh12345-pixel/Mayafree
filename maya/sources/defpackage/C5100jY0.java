package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: jY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5100jY0 {
    public volatile F82 a;
    public final /* synthetic */ MayaForegroundService b;

    public C5100jY0(MayaForegroundService mayaForegroundService) {
        this.b = mayaForegroundService;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x012c -> B:15:0x015a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0132 -> B:15:0x015a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0149 -> B:11:0x014d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C5100jY0 c5100jY0, long j, String str, CS cs) {
        UX0 ux0;
        C5100jY0 c5100jY02;
        int i;
        String str2;
        long j2;
        UX0 ux02;
        long j3;
        long j4;
        long j5;
        Y60 y60;
        String r2;
        if (cs instanceof UX0) {
            ux0 = (UX0) cs;
            int i2 = ux0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ux0.Y = i2 - Integer.MIN_VALUE;
                c5100jY02 = c5100jY0;
                Object obj = ux0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ux0.Y;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    str2 = str;
                    j2 = j + 300000;
                    ux02 = ux0;
                    j3 = j;
                    ux0 = ux02;
                    j5 = j2;
                    j4 = j3;
                    do {
                        y60 = null;
                        if (SystemClock.elapsedRealtime() < j5) {
                        }
                        File file = W5.a;
                        if (y60 != null) {
                        }
                        Object obj2 = "TIMEOUT";
                        W5.c("FACE enrol ended=" + obj2 + " owner=" + AbstractC2396Xa2.p(str2));
                        if (y60 != null) {
                        }
                        return c0589Fq2;
                    } while (AbstractC4040fJ2.d(500L, ux0) != enumC7579tT);
                    return enumC7579tT;
                }
                if (i == 1) {
                    long j6 = ux0.V;
                    long j7 = ux0.U;
                    String str3 = ux0.R;
                    C5100jY0 c5100jY03 = ux0.Q;
                    LX2.c(obj);
                    str2 = str3;
                    c5100jY02 = c5100jY03;
                    j5 = j7;
                    j4 = j6;
                    do {
                        y60 = null;
                        if (SystemClock.elapsedRealtime() < j5) {
                        }
                        File file2 = W5.a;
                        if (y60 != null) {
                        }
                        Object obj22 = "TIMEOUT";
                        W5.c("FACE enrol ended=" + obj22 + " owner=" + AbstractC2396Xa2.p(str2));
                        if (y60 != null) {
                        }
                        return c0589Fq2;
                    } while (AbstractC4040fJ2.d(500L, ux0) != enumC7579tT);
                    return enumC7579tT;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j5 = ux0.U;
                String str4 = ux0.T;
                Y60 y602 = ux0.S;
                String str5 = ux0.R;
                C5100jY0 c5100jY04 = ux0.Q;
                LX2.c(obj);
                U41 u41 = c5100jY04.b.O;
                if (u41 != null) {
                    U41.V(u41, str4, false, false, 6);
                }
                y60 = y602;
                str2 = str5;
                c5100jY02 = c5100jY04;
                j2 = j5;
                ux02 = ux0;
                if (y60.a != Z60.N) {
                    j3 = y60.d;
                    ux0 = ux02;
                    j5 = j2;
                    j4 = j3;
                    do {
                        y60 = null;
                        if (SystemClock.elapsedRealtime() < j5) {
                            Y60 y603 = (Y60) AbstractC2988b70.c.getValue();
                            if (y603 == null || y603.d <= j4) {
                                ux0.Q = c5100jY02;
                                ux0.R = str2;
                                ux0.S = null;
                                ux0.T = null;
                                ux0.U = j5;
                                ux0.V = j4;
                                ux0.Y = 1;
                            } else {
                                y60 = y603;
                            }
                        }
                        File file22 = W5.a;
                        if (y60 != null || (obj22 = y60.a) == null) {
                            Object obj222 = "TIMEOUT";
                        }
                        W5.c("FACE enrol ended=" + obj222 + " owner=" + AbstractC2396Xa2.p(str2));
                        if (y60 != null) {
                            int ordinal = y60.a.ordinal();
                            if (ordinal == 0) {
                                MayaForegroundService mayaForegroundService = c5100jY02.b;
                                C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("who", AbstractC2396Xa2.p(str2) ? "User ka apna" : str2.concat(" ka"))};
                                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                mayaForegroundService.getClass();
                                r2 = MayaForegroundService.r2("serviceFaceEnrolSaved", c1727Qp1Arr);
                            } else if (ordinal == 1) {
                                MayaForegroundService mayaForegroundService2 = c5100jY02.b;
                                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                                mayaForegroundService2.getClass();
                                r2 = MayaForegroundService.r2("serviceFaceEnrolInconsistent", new C1727Qp1[0]);
                            } else if (ordinal == 2) {
                                MayaForegroundService mayaForegroundService3 = c5100jY02.b;
                                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                                mayaForegroundService3.getClass();
                                r2 = MayaForegroundService.r2("serviceFaceEnrolFailed", new C1727Qp1[0]);
                            } else if (ordinal != 3) {
                                throw new RuntimeException();
                            }
                            if (r2 != null) {
                                MayaForegroundService mayaForegroundService4 = c5100jY02.b;
                                if (mayaForegroundService4.O != null) {
                                    ux0.Q = c5100jY02;
                                    ux0.R = str2;
                                    ux0.S = y60;
                                    ux0.T = r2;
                                    ux0.U = j5;
                                    ux0.Y = 2;
                                    if (mayaForegroundService4.w1(6000L, ux0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5100jY04 = c5100jY02;
                                    str5 = str2;
                                    y602 = y60;
                                    str4 = r2;
                                    U41 u412 = c5100jY04.b.O;
                                    if (u412 != null) {
                                    }
                                    y60 = y602;
                                    str2 = str5;
                                    c5100jY02 = c5100jY04;
                                }
                            }
                            j2 = j5;
                            ux02 = ux0;
                            if (y60.a != Z60.N) {
                            }
                        }
                    } while (AbstractC4040fJ2.d(500L, ux0) != enumC7579tT);
                    return enumC7579tT;
                }
                return c0589Fq2;
            }
        }
        c5100jY02 = c5100jY0;
        ux0 = new UX0(c5100jY02, cs);
        Object obj3 = ux0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ux0.Y;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
    }

    public static C6251o90 g(C5100jY0 c5100jY0, boolean z, String str) {
        c5100jY0.getClass();
        return new C6251o90(str, null, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:293:0x06e5, code lost:
    
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0220, code lost:
    
        if (defpackage.W70.a(r14, r1, com.getmaya.android.core.MayaForegroundService.d6) != false) goto L58;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0036. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:118:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x09e6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0822 -> B:28:0x0825). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, String str2, CS cs) {
        CX0 cx0;
        Context applicationContext;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        C8245w8 c8245w8;
        C5751m90 c5751m90;
        C5100jY0 c5100jY0;
        C8245w8 c8245w82;
        Context context;
        C5751m90 c5751m902;
        String str8;
        C5100jY0 c5100jY02;
        String str9;
        String str10;
        boolean z;
        C8610xa2 b;
        String str11;
        C8245w8 c8245w83;
        Object obj;
        List list;
        CX0 cx02;
        int i;
        List list2;
        String str12;
        String str13;
        C4620hd0 c4620hd0;
        InterfaceC5371kd0 interfaceC5371kd0;
        InterfaceC8370wd0 interfaceC8370wd0;
        C4369gd0 c4369gd0;
        C8610xa2 c8610xa2;
        C8245w8 c8245w84;
        long j;
        C6121nd0 c6121nd0;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        Object obj2;
        boolean z2;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        C5100jY0 c5100jY03;
        C4369gd0 c4369gd02;
        C8610xa2 c8610xa22;
        C8245w8 c8245w85;
        int i2;
        String str19;
        String str20;
        int i3;
        C4369gd0 c4369gd03;
        int i4;
        C5100jY0 c5100jY04;
        String str21;
        int i5;
        if (cs instanceof CX0) {
            cx0 = (CX0) cs;
            int i6 = cx0.d0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cx0.d0 = i6 - Integer.MIN_VALUE;
                Object obj3 = cx0.b0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                String str22 = "not_found";
                switch (cx0.d0) {
                    case 0:
                        LX2.c(obj3);
                        applicationContext = this.b.getApplicationContext();
                        C8245w8 c8245w86 = C8245w8.a;
                        Set set = AbstractC0365Dm2.a;
                        int i7 = Build.VERSION.SDK_INT;
                        str3 = " me mili, ";
                        str4 = " me se ";
                        if (i7 < 34 ? i7 < 33 ? RQ2.b(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : !(RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") == 0 || RQ2.b(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                            return new C6251o90("Gallery ki photos padhne ki permission nahi hai. User ko bolo Settings → Advanced → Permissions me Photos allow kare.", "needs_permission", false);
                        }
                        C5751m90 c5751m903 = C5751m90.a;
                        LV lv = AbstractC7349sY.b;
                        str5 = " photos dekh li: ";
                        DX0 dx0 = new DX0(applicationContext, null);
                        cx0.Q = this;
                        str6 = str;
                        cx0.R = str6;
                        cx0.S = str2;
                        cx0.T = applicationContext;
                        cx0.U = c8245w86;
                        cx0.V = c5751m903;
                        cx0.d0 = 1;
                        if (KX2.h(lv, dx0, cx0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str7 = str2;
                        c8245w8 = c8245w86;
                        c5751m90 = c5751m903;
                        c5100jY0 = this;
                        if (Y80.g(applicationContext)) {
                            Y80.c(applicationContext);
                            c8245w8.getClass();
                            c5100jY0.getClass();
                            return new C6251o90("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                        }
                        cx0.Q = c5100jY0;
                        cx0.R = str6;
                        cx0.S = str7;
                        cx0.T = applicationContext;
                        cx0.U = c8245w8;
                        cx0.V = c5751m90;
                        String str23 = str7;
                        cx0.d0 = 2;
                        Object h = c5100jY0.h(cx0, str6, false);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c8245w82 = c8245w8;
                        context = applicationContext;
                        c5751m902 = c5751m90;
                        str8 = str23;
                        C5100jY0 c5100jY05 = c5100jY0;
                        obj3 = h;
                        c5100jY02 = c5100jY05;
                        if (((Boolean) obj3).booleanValue()) {
                            c5751m902.getClass();
                            if (C5751m90.b(str6) == null) {
                                C6534pH1 c6534pH1 = W70.a;
                                str9 = "";
                                str10 = "' ki ";
                                String c = C8266wD0.c(3, 0L);
                                if (c == null) {
                                    c = str9;
                                }
                                break;
                            } else {
                                str9 = "";
                                str10 = "' ki ";
                            }
                            z = false;
                            c5751m902.getClass();
                            if (z) {
                                Iterator it3 = C5751m90.j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Object next = it3.next();
                                        Iterator it4 = it3;
                                        if (TX2.b(((C8610xa2) next).c, "boss")) {
                                            obj = next;
                                        } else {
                                            it3 = it4;
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                b = (C8610xa2) obj;
                            } else {
                                b = C5751m90.b(str6);
                            }
                            if (b == null) {
                                if (!z) {
                                    c5751m902.getClass();
                                    if (!C5751m90.j.isEmpty()) {
                                        List list3 = C5751m90.j;
                                        ArrayList arrayList2 = new ArrayList(UK.t(list3, 10));
                                        Iterator it5 = list3.iterator();
                                        while (it5.hasNext()) {
                                            arrayList2.add(((C8610xa2) it5.next()).b);
                                        }
                                        c8245w82.getClass();
                                        StringBuilder o = AbstractC8195vw.o("'", str6, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList2.isEmpty() ? str9 : AbstractC1815Rl1.g(" Saved: ", SK.R(arrayList2, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                                        o.append(str6);
                                        o.append(" ka chehra save karo' (wo saamne hon).");
                                        String sb = o.toString();
                                        c5100jY02.getClass();
                                        return new C6251o90(sb, "not_found", false);
                                    }
                                }
                                c8245w82.getClass();
                                c5100jY02.getClass();
                                return new C6251o90("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                            }
                            LV lv2 = AbstractC7349sY.b;
                            EX0 ex0 = new EX0(context, null);
                            cx0.Q = c5100jY02;
                            cx0.R = str8;
                            cx0.S = context;
                            cx0.T = c8245w82;
                            cx0.U = b;
                            cx0.V = null;
                            cx0.d0 = 3;
                            obj3 = KX2.h(lv2, ex0, cx0);
                            if (obj3 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str11 = str8;
                            c8245w83 = c8245w82;
                            list = (List) obj3;
                            if (!list.isEmpty()) {
                                c8245w83.getClass();
                                c5100jY02.getClass();
                                return new C6251o90("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                            }
                            if (AbstractC2396Xa2.p(str11)) {
                                c8245w83.getClass();
                                String str24 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + C8245w8.a(c8245w83, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                                c5100jY02.getClass();
                                return new C6251o90(str24, "needs_input", false);
                            }
                            HashMap hashMap = C5871md0.a;
                            String lowerCase = AbstractC1564Pa2.X("file://", AbstractC1564Pa2.s0(str11).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                            Iterator it6 = C5871md0.c.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    String str25 = (String) it6.next();
                                    cx02 = cx0;
                                    i = 0;
                                    if (AbstractC2396Xa2.u(lowerCase, str25, false)) {
                                        lowerCase = AbstractC1564Pa2.X(str25, lowerCase);
                                    } else {
                                        cx0 = cx02;
                                    }
                                } else {
                                    cx02 = cx0;
                                    i = 0;
                                }
                            }
                            char[] cArr = new char[1];
                            cArr[i] = '/';
                            List p = AbstractC8195vw.p("\\s+", i, AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(lowerCase, cArr)).toString());
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj4 : p) {
                                if (((String) obj4).length() > 0) {
                                    arrayList3.add(obj4);
                                }
                            }
                            String R = SK.R(arrayList3, " ", null, null, null, 62);
                            int length = R.length();
                            C4620hd0 c4620hd02 = C4620hd0.a;
                            if (length == 0 || list.isEmpty()) {
                                list2 = list;
                                str12 = str11;
                                str13 = "not_found";
                                c4620hd0 = c4620hd02;
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it7 = list.iterator();
                                while (it7.hasNext()) {
                                    String str26 = str22;
                                    Object next2 = it7.next();
                                    Iterator it8 = it7;
                                    String str27 = str11;
                                    C4620hd0 c4620hd03 = c4620hd02;
                                    if (AbstractC2396Xa2.o(AbstractC1564Pa2.v0(((C4369gd0) next2).c, '/'), R)) {
                                        arrayList4.add(next2);
                                    }
                                    it7 = it8;
                                    c4620hd02 = c4620hd03;
                                    str22 = str26;
                                    str11 = str27;
                                }
                                str12 = str11;
                                str13 = str22;
                                c4620hd0 = c4620hd02;
                                boolean z3 = !arrayList4.isEmpty();
                                HashMap hashMap2 = C5871md0.a;
                                if (z3) {
                                    interfaceC5371kd0 = C5871md0.a(arrayList4);
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj5 : list) {
                                        if (AbstractC2396Xa2.o(((C4369gd0) obj5).b, R)) {
                                            arrayList5.add(obj5);
                                        }
                                    }
                                    if (!arrayList5.isEmpty()) {
                                        interfaceC5371kd0 = C5871md0.a(arrayList5);
                                    } else {
                                        List d0 = AbstractC1564Pa2.d0(R, new char[]{' '}, 0, 6);
                                        ArrayList arrayList6 = new ArrayList();
                                        for (Object obj6 : d0) {
                                            if (!AbstractC2396Xa2.p((String) obj6)) {
                                                arrayList6.add(obj6);
                                            }
                                        }
                                        ArrayList arrayList7 = new ArrayList();
                                        Iterator it9 = arrayList6.iterator();
                                        while (it9.hasNext()) {
                                            Object next3 = it9.next();
                                            if (!C5871md0.b.contains((String) next3)) {
                                                arrayList7.add(next3);
                                            }
                                        }
                                        if (!arrayList7.isEmpty()) {
                                            arrayList6 = arrayList7;
                                        }
                                        Iterator it10 = arrayList6.iterator();
                                        while (true) {
                                            if (it10.hasNext()) {
                                                C4118fd0 c4118fd0 = (C4118fd0) C5871md0.a.get((String) it10.next());
                                                if (c4118fd0 != null) {
                                                    ArrayList arrayList8 = new ArrayList();
                                                    Iterator it11 = list.iterator();
                                                    while (it11.hasNext()) {
                                                        Object next4 = it11.next();
                                                        Iterator it12 = it10;
                                                        Iterator it13 = it11;
                                                        if (((Boolean) c4118fd0.b.l((C4369gd0) next4)).booleanValue()) {
                                                            arrayList8.add(next4);
                                                        }
                                                        it10 = it12;
                                                        it11 = it13;
                                                    }
                                                    Iterator it14 = it10;
                                                    if (arrayList8.isEmpty()) {
                                                        it10 = it14;
                                                    } else {
                                                        Iterator it15 = arrayList8.iterator();
                                                        while (true) {
                                                            if (it15.hasNext()) {
                                                                obj2 = it15.next();
                                                                if (AbstractC2396Xa2.o(((C4369gd0) obj2).b, c4118fd0.a)) {
                                                                }
                                                            } else {
                                                                obj2 = null;
                                                            }
                                                        }
                                                        C4369gd0 c4369gd04 = (C4369gd0) obj2;
                                                        interfaceC5371kd0 = c4369gd04 != null ? new C4871id0(c4369gd04) : C5871md0.a(arrayList8);
                                                    }
                                                }
                                            } else {
                                                ArrayList arrayList9 = new ArrayList();
                                                Iterator it16 = list.iterator();
                                                while (it16.hasNext()) {
                                                    Object next5 = it16.next();
                                                    C4369gd0 c4369gd05 = (C4369gd0) next5;
                                                    StringBuilder i8 = AbstractC1815Rl1.i(c4369gd05.b, " ");
                                                    i8.append(c4369gd05.c);
                                                    String lowerCase2 = i8.toString().toLowerCase(Locale.ROOT);
                                                    if (!arrayList6.isEmpty()) {
                                                        Iterator it17 = arrayList6.iterator();
                                                        while (it17.hasNext()) {
                                                            it2 = it16;
                                                            Iterator it18 = it17;
                                                            if (!AbstractC1564Pa2.x(lowerCase2, (String) it17.next(), false)) {
                                                                break;
                                                            }
                                                            it16 = it2;
                                                            it17 = it18;
                                                        }
                                                    }
                                                    it2 = it16;
                                                    arrayList9.add(next5);
                                                    it16 = it2;
                                                }
                                                if (!arrayList9.isEmpty()) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    Iterator it19 = arrayList9.iterator();
                                                    while (it19.hasNext()) {
                                                        Object next6 = it19.next();
                                                        C4369gd0 c4369gd06 = (C4369gd0) next6;
                                                        if (!arrayList6.isEmpty()) {
                                                            Iterator it20 = arrayList6.iterator();
                                                            while (it20.hasNext()) {
                                                                arrayList = arrayList9;
                                                                it = it19;
                                                                C4369gd0 c4369gd07 = c4369gd06;
                                                                if (!AbstractC1564Pa2.x(c4369gd06.b.toLowerCase(Locale.ROOT), (String) it20.next(), false)) {
                                                                    break;
                                                                }
                                                                arrayList9 = arrayList;
                                                                it19 = it;
                                                                c4369gd06 = c4369gd07;
                                                            }
                                                        }
                                                        arrayList = arrayList9;
                                                        it = it19;
                                                        arrayList10.add(next6);
                                                        arrayList9 = arrayList;
                                                        it19 = it;
                                                    }
                                                    interfaceC5371kd0 = C5871md0.a(arrayList10.isEmpty() ? arrayList9 : arrayList10);
                                                } else {
                                                    ArrayList arrayList11 = new ArrayList();
                                                    Iterator it21 = list.iterator();
                                                    while (it21.hasNext()) {
                                                        Object next7 = it21.next();
                                                        Iterator it22 = it21;
                                                        List list4 = list;
                                                        List d02 = AbstractC1564Pa2.d0(((C4369gd0) next7).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                                        ArrayList arrayList12 = new ArrayList(UK.t(d02, 10));
                                                        Iterator it23 = d02.iterator();
                                                        while (it23.hasNext()) {
                                                            arrayList12.add(C5871md0.b((String) it23.next()));
                                                        }
                                                        ArrayList arrayList13 = new ArrayList();
                                                        Iterator it24 = arrayList6.iterator();
                                                        while (it24.hasNext()) {
                                                            Object next8 = it24.next();
                                                            ArrayList arrayList14 = arrayList6;
                                                            Iterator it25 = it24;
                                                            if (((String) next8).length() >= 3) {
                                                                arrayList13.add(next8);
                                                            }
                                                            it24 = it25;
                                                            arrayList6 = arrayList14;
                                                        }
                                                        ArrayList arrayList15 = arrayList6;
                                                        if (!arrayList13.isEmpty()) {
                                                            if (!arrayList13.isEmpty()) {
                                                                Iterator it26 = arrayList13.iterator();
                                                                while (it26.hasNext()) {
                                                                    String str28 = (String) it26.next();
                                                                    if (arrayList12.isEmpty()) {
                                                                        break;
                                                                    }
                                                                    Iterator it27 = arrayList12.iterator();
                                                                    while (it27.hasNext()) {
                                                                        ArrayList arrayList16 = arrayList12;
                                                                        if (TX2.b((String) it27.next(), C5871md0.b(str28))) {
                                                                            break;
                                                                        }
                                                                        arrayList12 = arrayList16;
                                                                    }
                                                                }
                                                            }
                                                            arrayList11.add(next7);
                                                        }
                                                        it21 = it22;
                                                        list = list4;
                                                        arrayList6 = arrayList15;
                                                    }
                                                    list2 = list;
                                                    if (!arrayList11.isEmpty()) {
                                                        interfaceC5371kd0 = C5871md0.a(arrayList11);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                list2 = list;
                                if (interfaceC5371kd0 instanceof C4871id0) {
                                    if (interfaceC5371kd0 instanceof C5120jd0) {
                                        List list5 = ((C5120jd0) interfaceC5371kd0).a;
                                        c8245w83.getClass();
                                        String i9 = AT0.i("'", str12, "' se ek se zyada folder milte hain: ", C8245w8.a(c8245w83, list5), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                        c5100jY02.getClass();
                                        return new C6251o90(i9, "ambiguous", false);
                                    }
                                    String str29 = str12;
                                    if (!interfaceC5371kd0.equals(c4620hd0)) {
                                        throw new RuntimeException();
                                    }
                                    c8245w83.getClass();
                                    String i10 = AT0.i("'", str29, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", C8245w8.a(c8245w83, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                    c5100jY02.getClass();
                                    return new C6251o90(i10, str13, false);
                                }
                                C4369gd0 c4369gd08 = ((C4871id0) interfaceC5371kd0).a;
                                if (c4369gd08.d == 0) {
                                    c8245w83.getClass();
                                    String str30 = "'" + c4369gd08.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                                    c5100jY02.getClass();
                                    return new C6251o90(str30, "nothing_to_do", false);
                                }
                                String str31 = b.a;
                                String str32 = b.b;
                                HashMap hashMap3 = C5871md0.a;
                                String p0 = AbstractC1564Pa2.p0(40, AbstractC1564Pa2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC1564Pa2.s0(str32).toString()).replaceAll(str9)).toString());
                                if (AbstractC2396Xa2.p(p0)) {
                                    p0 = "Person";
                                }
                                C6121nd0 c6121nd02 = new C6121nd0(c4369gd08, str31, str32, AbstractC1815Rl1.g("Pictures/Maya/", p0, "/"));
                                C9120zd0 c9120zd0 = C9120zd0.a;
                                InterfaceC7120rd0 e = C9120zd0.e(context, c6121nd02, C5501l90.j0);
                                File file = W5.a;
                                W5.c("FACE copy-folder start=" + e.getClass().getSimpleName() + " photos=" + c4369gd08.d);
                                if (e instanceof C6371od0) {
                                    C8120vd0 c8120vd0 = ((C6371od0) e).a;
                                    C6121nd0 c6121nd03 = c8120vd0.a;
                                    int i11 = c8120vd0.b;
                                    int i12 = c8120vd0.c;
                                    c8245w83.getClass();
                                    String str33 = c6121nd03.a.b;
                                    StringBuilder sb2 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                                    AbstractC3637di0.o(sb2, c6121nd03.c, ", '", str33, "': ");
                                    sb2.append(i11);
                                    sb2.append("/");
                                    sb2.append(i12);
                                    sb2.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                                    String sb3 = sb2.toString();
                                    c5100jY02.getClass();
                                    return new C6251o90(sb3, "needs_input", false);
                                }
                                long elapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                                interfaceC8370wd0 = (InterfaceC8370wd0) C9120zd0.c.N.getValue();
                                c4369gd0 = c4369gd08;
                                c8610xa2 = b;
                                c8245w84 = c8245w83;
                                j = elapsedRealtime;
                                c6121nd0 = c6121nd02;
                                cx0 = cx02;
                                z2 = interfaceC8370wd0 instanceof C8120vd0;
                                if (z2 || SystemClock.elapsedRealtime() >= j) {
                                    str14 = c6121nd0.d;
                                    if (interfaceC8370wd0 instanceof C7370sd0) {
                                        C7370sd0 c7370sd0 = (C7370sd0) interfaceC8370wd0;
                                        i2 = c7370sd0.c;
                                        if (i2 > 0 && c7370sd0.d == 0) {
                                            String str34 = c8610xa2.b;
                                            c8245w84.getClass();
                                            String str35 = str34 + " " + i2 + " photos me mili par " + AbstractC1564Pa2.v0(str14, '/') + " me copy nahi ho payi (storage ne mana kiya). User ko sach batao; photos_of_person se gallery wali dikha sakti ho.";
                                            c5100jY02.getClass();
                                            return new C6251o90(str35, "error", false);
                                        }
                                        int i13 = c7370sd0.d;
                                        if (i13 == 0) {
                                            String str36 = c8610xa2.b;
                                            int i14 = c7370sd0.b;
                                            c8245w84.getClass();
                                            StringBuilder sb4 = new StringBuilder("'");
                                            AbstractC6454oy.h(i14, c4369gd0.b, str10, " photos dekh li, ", sb4);
                                            sb4.append(str36);
                                            sb4.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                                            String sb5 = sb4.toString();
                                            c5100jY02.getClass();
                                            return new C6251o90(sb5, "nothing_to_do", true);
                                        }
                                        str19 = str10;
                                        str20 = c8610xa2.b;
                                        int i15 = c7370sd0.b;
                                        MayaForegroundService mayaForegroundService = c5100jY02.b;
                                        String str37 = c8610xa2.a;
                                        cx0.Q = c5100jY02;
                                        cx0.R = c8245w84;
                                        cx0.S = str20;
                                        cx0.T = c4369gd0;
                                        cx0.U = str14;
                                        cx0.V = null;
                                        cx0.X = 1;
                                        cx0.Y = i15;
                                        cx0.Z = i2;
                                        cx0.a0 = i13;
                                        cx0.d0 = 5;
                                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                        Object W2 = mayaForegroundService.W2(str37, str14, cx0);
                                        if (W2 == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        i3 = i15;
                                        obj3 = W2;
                                        c4369gd03 = c4369gd0;
                                        i4 = 1;
                                        c5100jY04 = c5100jY02;
                                        str21 = str14;
                                        i5 = i13;
                                        boolean z4 = i4 == 0;
                                        boolean booleanValue = ((Boolean) obj3).booleanValue();
                                        c8245w84.getClass();
                                        String v0 = AbstractC1564Pa2.v0(str21, '/');
                                        String str38 = !booleanValue ? " — album screen pe khul gaya." : " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                                        StringBuilder sb6 = new StringBuilder("'");
                                        AbstractC6454oy.h(i3, c4369gd03.b, str19, str5, sb6);
                                        AbstractC6454oy.h(i2, str20, " ", " photos me mili, ", sb6);
                                        AbstractC6454oy.h(i5, v0, " me ab ", " photos hain", sb6);
                                        sb6.append(str38);
                                        return g(c5100jY04, z4, sb6.toString());
                                    }
                                    str15 = str10;
                                    if (interfaceC8370wd0 instanceof C7620td0) {
                                        String str39 = c8610xa2.b;
                                        C7620td0 c7620td0 = (C7620td0) interfaceC8370wd0;
                                        int i16 = c7620td0.c;
                                        int i17 = c7620td0.d;
                                        int i18 = c7620td0.e;
                                        int i19 = c7620td0.f;
                                        int i20 = c7620td0.b;
                                        c8245w84.getClass();
                                        String b2 = C8245w8.b(i20);
                                        String v02 = AbstractC1564Pa2.v0(str14, '/');
                                        StringBuilder sb7 = new StringBuilder("'");
                                        AbstractC3637di0.o(sb7, c4369gd0.b, "' ka scan beech me ruk gaya (", b2, "): ");
                                        AbstractC8195vw.x(sb7, i17, str4, i16, " photos dekhi, ");
                                        AbstractC6454oy.h(i18, str39, " ", str3, sb7);
                                        sb7.append(v02);
                                        sb7.append(" me ");
                                        sb7.append(i19);
                                        sb7.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                                        String sb8 = sb7.toString();
                                        c5100jY02.getClass();
                                        return new C6251o90(sb8, "error", false);
                                    }
                                    String str40 = str3;
                                    str16 = str4;
                                    if (!z2) {
                                        String str41 = c8610xa2.b;
                                        int i21 = c4369gd0.d;
                                        c8245w84.getClass();
                                        return g(c5100jY02, true, C8245w8.c(str41, c4369gd0, i21, str14));
                                    }
                                    C9120zd0 c9120zd02 = C9120zd0.a;
                                    str17 = str40;
                                    str18 = " ";
                                    C9120zd0.e(context, c6121nd0, new C6343oW0(c5100jY02.b, 5));
                                    C8120vd0 c8120vd02 = (C8120vd0) interfaceC8370wd0;
                                    if (c8120vd02.e <= 0) {
                                        String str42 = c8610xa2.b;
                                        int i22 = c8120vd02.c;
                                        c8245w84.getClass();
                                        return new C6251o90(C8245w8.c(str42, c4369gd0, i22, str14), null, true);
                                    }
                                    MayaForegroundService mayaForegroundService2 = c5100jY02.b;
                                    String str43 = c8610xa2.a;
                                    cx0.Q = c5100jY02;
                                    cx0.R = c8245w84;
                                    cx0.S = c8610xa2;
                                    cx0.T = c4369gd0;
                                    cx0.U = interfaceC8370wd0;
                                    cx0.V = str14;
                                    cx0.d0 = 6;
                                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                                    if (mayaForegroundService2.W2(str43, str14, cx0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5100jY03 = c5100jY02;
                                    c4369gd02 = c4369gd0;
                                    c8610xa22 = c8610xa2;
                                    c8245w85 = c8245w84;
                                    String str44 = c8610xa22.b;
                                    C8120vd0 c8120vd03 = (C8120vd0) interfaceC8370wd0;
                                    int i23 = c8120vd03.b;
                                    int i24 = c8120vd03.c;
                                    int i25 = c8120vd03.d;
                                    int i26 = c8120vd03.e;
                                    c8245w85.getClass();
                                    String v03 = AbstractC1564Pa2.v0(str14, '/');
                                    int i27 = i24 - i23;
                                    int i28 = i27 >= 0 ? 0 : i27;
                                    StringBuilder sb9 = new StringBuilder("'");
                                    AbstractC6454oy.h(i24, c4369gd02.b, str15, str16, sb9);
                                    AbstractC8195vw.t(i23, str5, str44, str18, sb9);
                                    AbstractC8195vw.x(sb9, i25, str17, i26, " photos ");
                                    AbstractC6454oy.h(i28, v03, " me hain. Baaki ", " abhi check ho rahi hain (~", sb9);
                                    sb9.append((i27 / 240) + 1);
                                    sb9.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                                    return g(c5100jY03, true, sb9.toString());
                                }
                                cx0.Q = c5100jY02;
                                cx0.R = context;
                                cx0.S = c8245w84;
                                cx0.T = c8610xa2;
                                cx0.U = c4369gd0;
                                cx0.V = c6121nd0;
                                cx0.W = j;
                                cx0.d0 = 4;
                                if (AbstractC4040fJ2.d(250L, cx0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                interfaceC8370wd0 = (InterfaceC8370wd0) C9120zd0.c.N.getValue();
                                z2 = interfaceC8370wd0 instanceof C8120vd0;
                                if (z2) {
                                }
                                str14 = c6121nd0.d;
                                if (interfaceC8370wd0 instanceof C7370sd0) {
                                }
                            }
                            interfaceC5371kd0 = c4620hd0;
                            if (interfaceC5371kd0 instanceof C4871id0) {
                            }
                        } else {
                            str9 = "";
                            str10 = "' ki ";
                        }
                        z = true;
                        c5751m902.getClass();
                        if (z) {
                        }
                        if (b == null) {
                        }
                        break;
                    case 1:
                        C5751m90 c5751m904 = (C5751m90) cx0.V;
                        C8245w8 c8245w87 = (C8245w8) cx0.U;
                        Context context2 = (Context) cx0.T;
                        String str45 = (String) cx0.S;
                        String str46 = (String) cx0.R;
                        C5100jY0 c5100jY06 = cx0.Q;
                        LX2.c(obj3);
                        c5100jY0 = c5100jY06;
                        str5 = " photos dekh li: ";
                        str7 = str45;
                        str6 = str46;
                        applicationContext = context2;
                        str3 = " me mili, ";
                        str4 = " me se ";
                        c8245w8 = c8245w87;
                        c5751m90 = c5751m904;
                        if (Y80.g(applicationContext)) {
                        }
                        break;
                    case 2:
                        C5751m90 c5751m905 = (C5751m90) cx0.V;
                        C8245w8 c8245w88 = (C8245w8) cx0.U;
                        Context context3 = (Context) cx0.T;
                        String str47 = (String) cx0.S;
                        String str48 = (String) cx0.R;
                        C5100jY0 c5100jY07 = cx0.Q;
                        LX2.c(obj3);
                        c5100jY02 = c5100jY07;
                        str5 = " photos dekh li: ";
                        str6 = str48;
                        c5751m902 = c5751m905;
                        str4 = " me se ";
                        c8245w82 = c8245w88;
                        str8 = str47;
                        str3 = " me mili, ";
                        context = context3;
                        if (((Boolean) obj3).booleanValue()) {
                        }
                        z = true;
                        c5751m902.getClass();
                        if (z) {
                        }
                        if (b == null) {
                        }
                        break;
                    case 3:
                        C8610xa2 c8610xa23 = (C8610xa2) cx0.U;
                        c8245w83 = (C8245w8) cx0.T;
                        Context context4 = (Context) cx0.S;
                        String str49 = (String) cx0.R;
                        C5100jY0 c5100jY08 = cx0.Q;
                        LX2.c(obj3);
                        str9 = "";
                        c5100jY02 = c5100jY08;
                        str10 = "' ki ";
                        str4 = " me se ";
                        str5 = " photos dekh li: ";
                        str11 = str49;
                        b = c8610xa23;
                        str3 = " me mili, ";
                        context = context4;
                        list = (List) obj3;
                        if (!list.isEmpty()) {
                        }
                        break;
                    case 4:
                        long j2 = cx0.W;
                        C6121nd0 c6121nd04 = (C6121nd0) cx0.V;
                        C4369gd0 c4369gd09 = (C4369gd0) cx0.U;
                        C8610xa2 c8610xa24 = (C8610xa2) cx0.T;
                        C8245w8 c8245w89 = (C8245w8) cx0.S;
                        Context context5 = (Context) cx0.R;
                        C5100jY0 c5100jY09 = cx0.Q;
                        LX2.c(obj3);
                        c5100jY02 = c5100jY09;
                        str10 = "' ki ";
                        str3 = " me mili, ";
                        str4 = " me se ";
                        str5 = " photos dekh li: ";
                        c8245w84 = c8245w89;
                        context = context5;
                        j = j2;
                        c6121nd0 = c6121nd04;
                        c4369gd0 = c4369gd09;
                        c8610xa2 = c8610xa24;
                        interfaceC8370wd0 = (InterfaceC8370wd0) C9120zd0.c.N.getValue();
                        z2 = interfaceC8370wd0 instanceof C8120vd0;
                        if (z2) {
                        }
                        str14 = c6121nd0.d;
                        if (interfaceC8370wd0 instanceof C7370sd0) {
                        }
                        break;
                    case 5:
                        i5 = cx0.a0;
                        i2 = cx0.Z;
                        i3 = cx0.Y;
                        i4 = cx0.X;
                        str21 = (String) cx0.U;
                        c4369gd03 = (C4369gd0) cx0.T;
                        String str50 = (String) cx0.S;
                        C8245w8 c8245w810 = (C8245w8) cx0.R;
                        c5100jY04 = cx0.Q;
                        LX2.c(obj3);
                        str5 = " photos dekh li: ";
                        str19 = "' ki ";
                        c8245w84 = c8245w810;
                        str20 = str50;
                        if (i4 == 0) {
                        }
                        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                        c8245w84.getClass();
                        String v04 = AbstractC1564Pa2.v0(str21, '/');
                        if (!booleanValue2) {
                        }
                        StringBuilder sb62 = new StringBuilder("'");
                        AbstractC6454oy.h(i3, c4369gd03.b, str19, str5, sb62);
                        AbstractC6454oy.h(i2, str20, " ", " photos me mili, ", sb62);
                        AbstractC6454oy.h(i5, v04, " me ab ", " photos hain", sb62);
                        sb62.append(str38);
                        return g(c5100jY04, z4, sb62.toString());
                    case 6:
                        str14 = (String) cx0.V;
                        InterfaceC8370wd0 interfaceC8370wd02 = (InterfaceC8370wd0) cx0.U;
                        c4369gd02 = (C4369gd0) cx0.T;
                        c8610xa22 = (C8610xa2) cx0.S;
                        c8245w85 = (C8245w8) cx0.R;
                        c5100jY03 = cx0.Q;
                        LX2.c(obj3);
                        interfaceC8370wd0 = interfaceC8370wd02;
                        str18 = " ";
                        str15 = "' ki ";
                        str17 = " me mili, ";
                        str16 = " me se ";
                        str5 = " photos dekh li: ";
                        String str442 = c8610xa22.b;
                        C8120vd0 c8120vd032 = (C8120vd0) interfaceC8370wd0;
                        int i232 = c8120vd032.b;
                        int i242 = c8120vd032.c;
                        int i252 = c8120vd032.d;
                        int i262 = c8120vd032.e;
                        c8245w85.getClass();
                        String v032 = AbstractC1564Pa2.v0(str14, '/');
                        int i272 = i242 - i232;
                        if (i272 >= 0) {
                        }
                        StringBuilder sb92 = new StringBuilder("'");
                        AbstractC6454oy.h(i242, c4369gd02.b, str15, str16, sb92);
                        AbstractC8195vw.t(i232, str5, str442, str18, sb92);
                        AbstractC8195vw.x(sb92, i252, str17, i262, " photos ");
                        AbstractC6454oy.h(i28, v032, " me hain. Baaki ", " abhi check ho rahi hain (~", sb92);
                        sb92.append((i272 / 240) + 1);
                        sb92.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                        return g(c5100jY03, true, sb92.toString());
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        cx0 = new CX0(this, cs);
        Object obj32 = cx0.b0;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        String str222 = "not_found";
        switch (cx0.d0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x02ca, code lost:
    
        if (r1 == null) goto L144;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x025a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, String str2, CS cs) {
        FX0 fx0;
        EnumC7579tT enumC7579tT;
        int i;
        String str3;
        String str4;
        C5751m90 c5751m90;
        C5100jY0 c5100jY0;
        Object h;
        String str5;
        C5100jY0 c5100jY02;
        String str6;
        boolean booleanValue;
        String str7;
        boolean z;
        int i2;
        String str8;
        C5100jY0 c5100jY03;
        long elapsedRealtime;
        boolean z2;
        boolean z3;
        int i3;
        String r2;
        int i4 = 3;
        if (cs instanceof FX0) {
            fx0 = (FX0) cs;
            int i5 = fx0.Y;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                fx0.Y = i5 - Integer.MIN_VALUE;
                Object obj = fx0.W;
                enumC7579tT = EnumC7579tT.N;
                i = fx0.Y;
                String str9 = "";
                if (i != 0) {
                    LX2.c(obj);
                    C5751m90 c5751m902 = C5751m90.a;
                    LV lv = AbstractC7349sY.b;
                    GX0 gx0 = new GX0(this.b, null);
                    fx0.Q = this;
                    str3 = str;
                    fx0.R = str3;
                    str4 = str2;
                    fx0.S = str4;
                    fx0.T = c5751m902;
                    fx0.Y = 1;
                    if (KX2.h(lv, gx0, fx0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5751m90 = c5751m902;
                    c5100jY0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            elapsedRealtime = fx0.V;
                            z2 = fx0.U;
                            String str10 = fx0.R;
                            c5100jY03 = fx0.Q;
                            LX2.c(obj);
                            str8 = str10;
                            do {
                                M92 m92 = AbstractC2988b70.a;
                                if (AbstractC2988b70.b) {
                                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                                    if (MainActivity.l0) {
                                        if (AbstractC2988b70.b) {
                                            C1310Mp0 c1310Mp02 = MainActivity.k0;
                                            if (MainActivity.l0) {
                                                z3 = true;
                                                MayaForegroundService mayaForegroundService = c5100jY03.b;
                                                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                                boolean f2 = mayaForegroundService.f2();
                                                File file = W5.a;
                                                StringBuilder sb = new StringBuilder("FACE enrol screen shown=");
                                                sb.append(z3);
                                                sb.append(" owner=");
                                                sb.append(z2);
                                                sb.append(" camera=");
                                                AbstractC8452wx2.k(sb, f2);
                                                if (z3) {
                                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                    F82 f82 = c5100jY03.a;
                                                    if (f82 != null) {
                                                        f82.g(null);
                                                    }
                                                    i3 = 0;
                                                    c5100jY03.a = KX2.d(c5100jY03.b.N, null, 0, new HX0(c5100jY03, elapsedRealtime2, z2, str8, null), 3);
                                                } else {
                                                    i3 = 0;
                                                }
                                                if (!z3) {
                                                    return new C6251o90("Screen nahi khul payi — user ko bolo Maya app khole, Settings → Advanced → Faces me 'Mera face add karo' dabaye.", "blocked_by_os", false);
                                                }
                                                MayaForegroundService mayaForegroundService2 = c5100jY03.b;
                                                if (!f2) {
                                                    mayaForegroundService2.getClass();
                                                    r2 = MayaForegroundService.r2("serviceFaceEnrolNoCamera", new C1727Qp1[i3]);
                                                }
                                                r2 = "";
                                                C1727Qp1 c1727Qp1 = new C1727Qp1("camera", r2);
                                                if (!z2) {
                                                    c5100jY03.b.getClass();
                                                    String r22 = MayaForegroundService.r2("serviceFaceEnrolPerson", new C1727Qp1[0]);
                                                    if (r22 != null) {
                                                        str9 = r22;
                                                    }
                                                }
                                                C1727Qp1[] c1727Qp1Arr = {c1727Qp1, new C1727Qp1("person", str9)};
                                                mayaForegroundService2.getClass();
                                                String r23 = MayaForegroundService.r2("serviceFaceEnrolSteps", c1727Qp1Arr);
                                                if (r23 == null) {
                                                    r23 = "Chehra save karne ki screen khul gayi. User ko bolo screen jo kahe wo kare. Screen pe 'Saved' aane se pehle 'save ho gaya' mat bolna.";
                                                }
                                                return new C6251o90(r23, null, true);
                                            }
                                        }
                                        z3 = false;
                                        MayaForegroundService mayaForegroundService3 = c5100jY03.b;
                                        C3160bo0 c3160bo02 = MayaForegroundService.p5;
                                        boolean f22 = mayaForegroundService3.f2();
                                        File file2 = W5.a;
                                        StringBuilder sb2 = new StringBuilder("FACE enrol screen shown=");
                                        sb2.append(z3);
                                        sb2.append(" owner=");
                                        sb2.append(z2);
                                        sb2.append(" camera=");
                                        AbstractC8452wx2.k(sb2, f22);
                                        if (z3) {
                                        }
                                        if (!z3) {
                                        }
                                    }
                                }
                                if (SystemClock.elapsedRealtime() < elapsedRealtime) {
                                    fx0.Q = c5100jY03;
                                    fx0.R = str8;
                                    fx0.S = null;
                                    fx0.T = null;
                                    fx0.U = z2;
                                    fx0.V = elapsedRealtime;
                                    fx0.Y = 3;
                                } else {
                                    if (AbstractC2988b70.b) {
                                    }
                                    z3 = false;
                                    MayaForegroundService mayaForegroundService32 = c5100jY03.b;
                                    C3160bo0 c3160bo022 = MayaForegroundService.p5;
                                    boolean f222 = mayaForegroundService32.f2();
                                    File file22 = W5.a;
                                    StringBuilder sb22 = new StringBuilder("FACE enrol screen shown=");
                                    sb22.append(z3);
                                    sb22.append(" owner=");
                                    sb22.append(z2);
                                    sb22.append(" camera=");
                                    AbstractC8452wx2.k(sb22, f222);
                                    if (z3) {
                                    }
                                    if (!z3) {
                                    }
                                }
                            } while (AbstractC4040fJ2.d(100L, fx0) != enumC7579tT);
                            return enumC7579tT;
                        }
                        c5751m90 = fx0.T;
                        str6 = fx0.S;
                        str5 = fx0.R;
                        c5100jY02 = fx0.Q;
                        LX2.c(obj);
                        booleanValue = ((Boolean) obj).booleanValue();
                        if (!booleanValue) {
                            c5751m90.getClass();
                            if (!C5751m90.d()) {
                                c5100jY02.getClass();
                                return new C6251o90("Pehle user ka apna chehra save hoga, phir family/dost ka. User ko bolo 'mera chehra save karo'.", "needs_input", false);
                            }
                        }
                        M92 m922 = AbstractC2988b70.a;
                        String obj2 = !booleanValue ? "" : AbstractC1564Pa2.s0(str5).toString();
                        String str11 = "boss";
                        if (booleanValue) {
                            c5751m90.getClass();
                            String lowerCase = AbstractC1564Pa2.s0(str6).toString().toLowerCase(Locale.ROOT);
                            if (!C5751m90.b.contains(lowerCase) || lowerCase.equals("boss")) {
                                if (lowerCase.length() == 0) {
                                    z = false;
                                } else {
                                    List<String> list = C5751m90.g;
                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                        loop5: for (String str12 : list) {
                                            char[] cArr = new char[i4];
                                            // fill-array-data instruction
                                            cArr[0] = ' ';
                                            cArr[1] = '-';
                                            cArr[2] = '_';
                                            List d0 = AbstractC1564Pa2.d0(lowerCase, cArr, 0, 6);
                                            if (!d0.isEmpty()) {
                                                Iterator it = d0.iterator();
                                                while (it.hasNext()) {
                                                    if (TX2.b((String) it.next(), str12)) {
                                                        str7 = "child";
                                                        break loop5;
                                                    }
                                                }
                                            }
                                            i4 = 3;
                                        }
                                    }
                                    List list2 = C5751m90.c;
                                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            if (AbstractC1564Pa2.x(lowerCase, (String) it2.next(), false)) {
                                                str7 = "partner";
                                                break;
                                            }
                                        }
                                    }
                                    List list3 = C5751m90.d;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        while (it3.hasNext()) {
                                            if (AbstractC1564Pa2.x(lowerCase, (String) it3.next(), false)) {
                                                str7 = "colleague";
                                                break;
                                            }
                                        }
                                    }
                                    List list4 = C5751m90.e;
                                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                        Iterator it4 = list4.iterator();
                                        while (it4.hasNext()) {
                                            if (AbstractC1564Pa2.x(lowerCase, (String) it4.next(), false)) {
                                                str7 = "friend";
                                                str11 = str7;
                                                z = false;
                                            }
                                        }
                                    }
                                    List list5 = C5751m90.f;
                                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                        Iterator it5 = list5.iterator();
                                        while (it5.hasNext()) {
                                            z = false;
                                            if (AbstractC1564Pa2.x(lowerCase, (String) it5.next(), false)) {
                                            }
                                        }
                                    }
                                    z = false;
                                    str11 = "other";
                                }
                                str11 = "family";
                                break;
                            }
                            str11 = lowerCase;
                            z = false;
                            i2 = 1;
                        } else {
                            i2 = 1;
                            z = false;
                        }
                        C2737a70 c2737a70 = new C2737a70(i2, obj2, str11, z);
                        m922.getClass();
                        m922.j(null, c2737a70);
                        C1310Mp0 c1310Mp03 = MainActivity.k0;
                        if (MainActivity.l0) {
                            MayaForegroundService mayaForegroundService4 = c5100jY02.b;
                            try {
                                Intent intent = new Intent(mayaForegroundService4, (Class<?>) MainActivity.class);
                                intent.addFlags(805306368);
                                intent.putExtra("open_route", "settings_faces_capture");
                                mayaForegroundService4.startActivity(intent);
                            } catch (Throwable unused) {
                            }
                        } else {
                            M92 m923 = MainActivity.m0;
                            m923.getClass();
                            m923.j(null, "settings_faces_capture");
                        }
                        str8 = str5;
                        c5100jY03 = c5100jY02;
                        elapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                        z2 = booleanValue;
                        do {
                            M92 m924 = AbstractC2988b70.a;
                            if (AbstractC2988b70.b) {
                            }
                            if (SystemClock.elapsedRealtime() < elapsedRealtime) {
                            }
                        } while (AbstractC4040fJ2.d(100L, fx0) != enumC7579tT);
                        return enumC7579tT;
                    }
                    c5751m90 = fx0.T;
                    String str13 = fx0.S;
                    str3 = fx0.R;
                    C5100jY0 c5100jY04 = fx0.Q;
                    LX2.c(obj);
                    c5100jY0 = c5100jY04;
                    str4 = str13;
                }
                fx0.Q = c5100jY0;
                fx0.R = str3;
                fx0.S = str4;
                fx0.T = c5751m90;
                fx0.Y = 2;
                h = c5100jY0.h(fx0, str3, false);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                str5 = str3;
                c5100jY02 = c5100jY0;
                obj = h;
                str6 = str4;
                booleanValue = ((Boolean) obj).booleanValue();
                if (!booleanValue) {
                }
                M92 m9222 = AbstractC2988b70.a;
                if (!booleanValue) {
                }
                String str112 = "boss";
                if (booleanValue) {
                }
                C2737a70 c2737a702 = new C2737a70(i2, obj2, str112, z);
                m9222.getClass();
                m9222.j(null, c2737a702);
                C1310Mp0 c1310Mp032 = MainActivity.k0;
                if (MainActivity.l0) {
                }
                str8 = str5;
                c5100jY03 = c5100jY02;
                elapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                z2 = booleanValue;
                do {
                    M92 m9242 = AbstractC2988b70.a;
                    if (AbstractC2988b70.b) {
                    }
                    if (SystemClock.elapsedRealtime() < elapsedRealtime) {
                    }
                } while (AbstractC4040fJ2.d(100L, fx0) != enumC7579tT);
                return enumC7579tT;
            }
        }
        fx0 = new FX0(this, cs);
        Object obj3 = fx0.W;
        enumC7579tT = EnumC7579tT.N;
        i = fx0.Y;
        String str92 = "";
        if (i != 0) {
        }
        fx0.Q = c5100jY0;
        fx0.R = str3;
        fx0.S = str4;
        fx0.T = c5751m90;
        fx0.Y = 2;
        h = c5100jY0.h(fx0, str3, false);
        if (h != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs, String str, boolean z) {
        IX0 ix0;
        EnumC7579tT enumC7579tT;
        int i;
        C5751m90 c5751m90;
        String str2;
        boolean z2;
        C5100jY0 c5100jY0;
        Object h;
        String str3;
        C5100jY0 c5100jY02;
        C5751m90 c5751m902;
        C8610xa2 b;
        Object s70;
        C8610xa2 c8610xa2;
        C5100jY0 c5100jY03;
        Object obj;
        if (cs instanceof IX0) {
            ix0 = (IX0) cs;
            int i2 = ix0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ix0.W = i2 - Integer.MIN_VALUE;
                Object obj2 = ix0.U;
                enumC7579tT = EnumC7579tT.N;
                i = ix0.W;
                if (i != 0) {
                    LX2.c(obj2);
                    c5751m90 = C5751m90.a;
                    LV lv = AbstractC7349sY.b;
                    JX0 jx0 = new JX0(this.b, null);
                    ix0.Q = this;
                    str2 = str;
                    ix0.R = str2;
                    ix0.S = c5751m90;
                    ix0.T = z;
                    ix0.W = 1;
                    if (KX2.h(lv, jx0, ix0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    z2 = z;
                    c5100jY0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c8610xa2 = (C8610xa2) ix0.R;
                            c5100jY03 = ix0.Q;
                            LX2.c(obj2);
                            return g(c5100jY03, true, c8610xa2.b + " ka chehra phone se mita diya.");
                        }
                        z2 = ix0.T;
                        c5751m902 = ix0.S;
                        str3 = (String) ix0.R;
                        c5100jY02 = ix0.Q;
                        LX2.c(obj2);
                        if (((Boolean) obj2).booleanValue()) {
                            c5751m902.getClass();
                            b = C5751m90.b(str3);
                        } else {
                            c5751m902.getClass();
                            Iterator it = C5751m90.j.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                if (TX2.b(((C8610xa2) obj).c, "boss")) {
                                    break;
                                }
                            }
                            b = (C8610xa2) obj;
                        }
                        if (b != null) {
                            c5751m902.getClass();
                            List list = C5751m90.j;
                            List list2 = list.isEmpty() ^ true ? list : null;
                            String g = list2 != null ? AbstractC1815Rl1.g(" Saved: ", SK.R(list2, null, null, null, ZR0.i0, 31), ".") : null;
                            if (g == null) {
                                g = "";
                            }
                            String str4 = "'" + str3 + "' naam se koi chehra saved nahi hai." + g;
                            c5100jY02.getClass();
                            return new C6251o90(str4, "not_found", false);
                        }
                        CP cp = c5100jY02.b.p4;
                        String str5 = b.a;
                        long j = AbstractC0389Ds2.a.get();
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (cp) {
                            U70 u70 = (U70) cp.O;
                            if (!z2 || u70 == null || !TX2.b(u70.a, str5) || currentTimeMillis - u70.c > 120000 || j <= u70.b) {
                                cp.O = new U70(j, currentTimeMillis, str5);
                                s70 = new S70(str5);
                            } else {
                                cp.O = null;
                                s70 = new T70(str5);
                            }
                        }
                        if (s70 instanceof S70) {
                            return new C6251o90(AbstractC1815Rl1.g("Pehle poochho: '", b.b, " ka saved chehra phone se mita du?' User haan bole tabhi isi tool ko confirmed=true ke saath dobara call karo."), "needs_input", false);
                        }
                        if (!(s70 instanceof T70)) {
                            throw new RuntimeException();
                        }
                        LV lv2 = AbstractC7349sY.b;
                        KX0 kx0 = new KX0(c5751m902, b, null);
                        ix0.Q = c5100jY02;
                        ix0.R = b;
                        ix0.S = null;
                        ix0.W = 3;
                        if (KX2.h(lv2, kx0, ix0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c8610xa2 = b;
                        c5100jY03 = c5100jY02;
                        return g(c5100jY03, true, c8610xa2.b + " ka chehra phone se mita diya.");
                    }
                    z2 = ix0.T;
                    C5751m90 c5751m903 = ix0.S;
                    str2 = (String) ix0.R;
                    c5100jY0 = ix0.Q;
                    LX2.c(obj2);
                    c5751m90 = c5751m903;
                }
                ix0.Q = c5100jY0;
                ix0.R = str2;
                ix0.S = c5751m90;
                ix0.T = z2;
                ix0.W = 2;
                h = c5100jY0.h(ix0, str2, true);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = str2;
                c5100jY02 = c5100jY0;
                c5751m902 = c5751m90;
                obj2 = h;
                if (((Boolean) obj2).booleanValue()) {
                }
                if (b != null) {
                }
            }
        }
        ix0 = new IX0(this, cs);
        Object obj22 = ix0.U;
        enumC7579tT = EnumC7579tT.N;
        i = ix0.W;
        if (i != 0) {
        }
        ix0.Q = c5100jY0;
        ix0.R = str2;
        ix0.S = c5751m90;
        ix0.T = z2;
        ix0.W = 2;
        h = c5100jY0.h(ix0, str2, true);
        if (h != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs) {
        LX0 lx0;
        int i;
        C5100jY0 c5100jY0;
        List list;
        if (cs instanceof LX0) {
            lx0 = (LX0) cs;
            int i2 = lx0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lx0.T = i2 - Integer.MIN_VALUE;
                Object obj = lx0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lx0.T;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    MX0 mx0 = new MX0(this.b, null);
                    lx0.Q = this;
                    lx0.T = 1;
                    obj = KX2.h(lv, mx0, lx0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5100jY0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5100jY0 = lx0.Q;
                    LX2.c(obj);
                }
                list = (List) obj;
                if (list.isEmpty()) {
                    return g(c5100jY0, true, "Saved chehre: " + SK.R(list, ", ", null, null, ZR0.j0, 30) + ". Inhe pehchanne ke liye 'mujhe pehchano' / 'ye kaun hai'; hatane ke liye '<naam> ka chehra bhool jao'.");
                }
                c5100jY0.getClass();
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                c5100jY0.b.getClass();
                String r2 = MayaForegroundService.r2("serviceFaceExplain", new C1727Qp1[0]);
                if (r2 == null) {
                    r2 = "Abhi koi chehra save nahi hai. User ko bolo 'mera chehra save karo' (enroll_face). Kisi ka naam guess mat karo.";
                }
                return new C6251o90(r2, "nothing_to_do", true);
            }
        }
        lx0 = new LX0(this, cs);
        Object obj2 = lx0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lx0.T;
        if (i != 0) {
        }
        list = (List) obj2;
        if (list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(List list, CS cs) {
        NX0 nx0;
        int i;
        List list2;
        if (cs instanceof NX0) {
            nx0 = (NX0) cs;
            int i2 = nx0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nx0.S = i2 - Integer.MIN_VALUE;
                Object obj = nx0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = nx0.S;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    OX0 ox0 = new OX0(this.b, list, null);
                    nx0.S = 1;
                    obj = KX2.h(lv, ox0, nx0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                list2 = (List) obj;
                if (!list2.isEmpty()) {
                    return "";
                }
                int size = list2.size();
                ArrayList arrayList = new ArrayList(UK.t(list2, 10));
                int i3 = 0;
                for (Object obj2 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        TK.s();
                        throw null;
                    }
                    C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                    arrayList.add(i4 + ") " + ((String) c1727Qp1.N) + " — " + ((String) c1727Qp1.O));
                    i3 = i4;
                }
                return AbstractC8195vw.i(" Sabse nayi ", size, ": ", SK.R(arrayList, "; ", null, null, null, 62), ". In me se koi bhi path edit_photo, look_at_file ya whatsapp_send_file ko de sakti ho.");
            }
        }
        nx0 = new NX0(this, cs);
        Object obj3 = nx0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = nx0.S;
        if (i != 0) {
        }
        list2 = (List) obj3;
        if (!list2.isEmpty()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:1|(2:3|(16:5|6|7|(1:(2:10|11)(2:151|152))(5:153|(2:155|(3:159|(3:162|(1:171)(3:167|168|169)|160)|173))|174|175|(1:177))|12|13|(1:15)|16|(1:20)|21|(2:23|(5:25|26|(9:30|(2:31|(3:33|(3:43|44|45)(3:35|36|(3:38|39|40)(1:42))|41)(1:46))|47|(4:50|(3:60|61|62)(3:52|53|(3:55|56|57)(1:59))|58|48)|63|64|(4:68|(3:70|(3:73|(1:75)(1:76)|71)|77)|78|(1:80))(0)|(2:84|(3:86|(4:89|(2:100|(1:143)(2:108|(4:113|(3:133|(3:136|(1:138)(1:139)|134)|140)|117|(2:119|(3:124|(3:127|(1:129)(1:130)|125)|131)(1:123))(1:132))(1:112)))|98|87)|145))|83)(0)|146|147))|149|26|(10:28|30|(3:31|(0)(0)|41)|47|(1:48)|63|64|(5:66|68|(0)|78|(0)(0))(0)|(0)|83)(0)|146|147))|180|6|7|(0)(0)|12|13|(0)|16|(2:18|20)|21|(0)|149|26|(0)(0)|146|147) */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x002b, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x009b, code lost:
    
        r10 = new defpackage.RK1(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018c, code lost:
    
        if (defpackage.SK.l0(r4, r11.size()).equals(r11) == false) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0118 A[EDGE_INSN: B:46:0x0118->B:47:0x0118 BREAK  A[LOOP:0: B:31:0x00f8->B:41:0x00f8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs, String str, boolean z) {
        PX0 px0;
        int i;
        Object rk1;
        String str2;
        boolean z2;
        String lowerCase;
        ArrayList arrayList;
        Iterator it;
        boolean hasNext;
        Set set;
        ArrayList arrayList2;
        Iterator it2;
        String str3;
        String c;
        boolean z3 = true;
        if (cs instanceof PX0) {
            px0 = (PX0) cs;
            int i2 = px0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                px0.U = i2 - Integer.MIN_VALUE;
                Object obj = px0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = px0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C5751m90 c5751m90 = C5751m90.a;
                    if (!AbstractC2396Xa2.p(str)) {
                        List<C8610xa2> list = C5751m90.j;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            for (C8610xa2 c8610xa2 : list) {
                                if (!TX2.b(c8610xa2.c, "boss") && AbstractC2396Xa2.o(c8610xa2.b, AbstractC1564Pa2.s0(str).toString())) {
                                    return Boolean.FALSE;
                                }
                            }
                        }
                    }
                    IW1 d = IW1.g.d(this.b.getApplicationContext());
                    px0.Q = str;
                    px0.R = z;
                    px0.U = 1;
                    obj = AbstractC7070rQ2.i(d.f, px0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = px0.R;
                    str = px0.Q;
                    LX2.c(obj);
                }
                rk1 = ((V41) obj).h;
                str2 = "";
                if (rk1 instanceof RK1) {
                    rk1 = "";
                }
                String str4 = (String) rk1;
                if (!z && (c = C8266wD0.c(3, 0L)) != null) {
                    str2 = c;
                }
                C6534pH1 c6534pH1 = W70.a;
                Set set2 = MayaForegroundService.d6;
                if (!z) {
                    C5751m90 c5751m902 = C5751m90.a;
                    if (!C5751m90.d()) {
                        z2 = false;
                        lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
                        if (lowerCase.length() != 0 && !set2.contains(lowerCase)) {
                            ArrayList g = W70.g(lowerCase);
                            arrayList = new ArrayList();
                            it = g.iterator();
                            boolean z4 = false;
                            while (true) {
                                hasNext = it.hasNext();
                                set = W70.D;
                                if (hasNext) {
                                    break;
                                }
                                Object next = it.next();
                                if (z4) {
                                    arrayList.add(next);
                                } else if (!set.contains((String) next)) {
                                    arrayList.add(next);
                                    z4 = true;
                                }
                            }
                            ArrayList g2 = W70.g(str4);
                            arrayList2 = new ArrayList();
                            it2 = g2.iterator();
                            boolean z5 = false;
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (z5) {
                                    arrayList2.add(next2);
                                } else if (!set.contains((String) next2)) {
                                    arrayList2.add(next2);
                                    z5 = true;
                                }
                            }
                            if ((!arrayList.isEmpty()) && (!arrayList2.isEmpty())) {
                                if (!arrayList.isEmpty()) {
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        if (W70.E.contains((String) it3.next())) {
                                            break;
                                        }
                                    }
                                }
                                if (!SK.l0(arrayList2, arrayList.size()).equals(arrayList)) {
                                }
                            }
                            if (!z2) {
                                ArrayList g3 = W70.g(str2);
                                if (!W70.e(g3, arrayList, set2)) {
                                    Iterator it4 = g3.iterator();
                                    int i3 = 0;
                                    loop3: while (it4.hasNext()) {
                                        int i4 = i3 + 1;
                                        String str5 = (String) it4.next();
                                        String str6 = (String) SK.N(i4, g3);
                                        if (str6 != null && ((str3 = (String) SK.N(i3 + 2, g3)) == null || (!W70.m.contains(str3) && !W70.L.contains(str3)))) {
                                            if ((W70.k.contains(str5) || W70.Z.contains(str5) || W70.A.contains(str5) || W70.a0.contains(str5)) && W70.c(str6)) {
                                                break;
                                            }
                                            if (W70.j.contains(str5) || W70.X.contains(str5)) {
                                                List list2 = W70.B;
                                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                    Iterator it5 = list2.iterator();
                                                    while (it5.hasNext()) {
                                                        if (AbstractC2396Xa2.u(str6, (String) it5.next(), false)) {
                                                            break loop3;
                                                        }
                                                    }
                                                }
                                                if (W70.C.contains(str6)) {
                                                    break;
                                                }
                                                List list3 = W70.e;
                                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                    Iterator it6 = list3.iterator();
                                                    while (it6.hasNext()) {
                                                        if (AbstractC2396Xa2.u(str6, (String) it6.next(), false)) {
                                                            break loop3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }
                }
                z2 = true;
                lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
                if (lowerCase.length() != 0) {
                    ArrayList g4 = W70.g(lowerCase);
                    arrayList = new ArrayList();
                    it = g4.iterator();
                    boolean z42 = false;
                    while (true) {
                        hasNext = it.hasNext();
                        set = W70.D;
                        if (hasNext) {
                        }
                    }
                    ArrayList g22 = W70.g(str4);
                    arrayList2 = new ArrayList();
                    it2 = g22.iterator();
                    boolean z52 = false;
                    while (it2.hasNext()) {
                    }
                    if (!arrayList.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                        }
                        if (!SK.l0(arrayList2, arrayList.size()).equals(arrayList)) {
                        }
                    }
                    if (!z2) {
                    }
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            }
        }
        px0 = new PX0(this, cs);
        Object obj2 = px0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = px0.U;
        if (i != 0) {
        }
        rk1 = ((V41) obj2).h;
        str2 = "";
        if (rk1 instanceof RK1) {
        }
        String str42 = (String) rk1;
        if (!z) {
            str2 = c;
        }
        C6534pH1 c6534pH12 = W70.a;
        Set set22 = MayaForegroundService.d6;
        if (!z) {
        }
        z2 = true;
        lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() != 0) {
        }
        return Boolean.valueOf(z3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0155, code lost:
    
        if (defpackage.W70.a(r11, r6, com.getmaya.android.core.MayaForegroundService.d6) != false) goto L58;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0029. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0352 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, CS cs) {
        QX0 qx0;
        Context applicationContext;
        C5751m90 c5751m90;
        String str2;
        C5100jY0 c5100jY0;
        String str3;
        boolean z;
        C8610xa2 b;
        C8610xa2 c8610xa2;
        Object h;
        Context context;
        C5100jY0 c5100jY02;
        Object obj;
        List list;
        int intValue;
        String str4;
        Object W2;
        C8610xa2 c8610xa22;
        Object obj2;
        C8610xa2 c8610xa23;
        int i;
        int i2;
        int i3;
        int i4;
        C5100jY0 c5100jY03;
        int i5;
        int i6;
        String str5;
        boolean z2;
        String str6;
        C5100jY0 c5100jY04;
        if (cs instanceof QX0) {
            qx0 = (QX0) cs;
            int i7 = qx0.b0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                qx0.b0 = i7 - Integer.MIN_VALUE;
                Object obj3 = qx0.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (qx0.b0) {
                    case 0:
                        LX2.c(obj3);
                        applicationContext = this.b.getApplicationContext();
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 < 34 ? i8 < 33 ? RQ2.b(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : !(RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") == 0 || RQ2.b(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                            return new C6251o90("Gallery ki photos padhne ki permission nahi hai. User ko bolo Settings → Advanced → Permissions me Photos allow kare.", "needs_input", false);
                        }
                        C5751m90 c5751m902 = C5751m90.a;
                        LV lv = AbstractC7349sY.b;
                        RX0 rx0 = new RX0(applicationContext, null);
                        qx0.Q = this;
                        qx0.R = str;
                        qx0.S = applicationContext;
                        qx0.T = c5751m902;
                        qx0.b0 = 1;
                        if (KX2.h(lv, rx0, qx0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5751m90 = c5751m902;
                        str2 = str;
                        c5100jY0 = this;
                        if (Y80.g(applicationContext)) {
                            Y80.c(applicationContext);
                            c5100jY0.getClass();
                            return new C6251o90("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                        }
                        qx0.Q = c5100jY0;
                        qx0.R = str2;
                        qx0.S = applicationContext;
                        qx0.T = c5751m90;
                        qx0.b0 = 2;
                        obj3 = c5100jY0.h(qx0, str2, false);
                        if (obj3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (((Boolean) obj3).booleanValue()) {
                            c5751m90.getClass();
                            if (C5751m90.b(str2) == null) {
                                C6534pH1 c6534pH1 = W70.a;
                                str3 = " ki ";
                                String c = C8266wD0.c(3, 0L);
                                if (c == null) {
                                    c = "";
                                }
                                break;
                            } else {
                                str3 = " ki ";
                            }
                            z = false;
                            c5751m90.getClass();
                            if (z) {
                                Iterator it = C5751m90.j.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (TX2.b(((C8610xa2) next).c, "boss")) {
                                            obj = next;
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                b = (C8610xa2) obj;
                            } else {
                                b = C5751m90.b(str2);
                            }
                            c8610xa2 = b;
                            if (c8610xa2 == null) {
                                if (!z) {
                                    c5751m90.getClass();
                                    if (!C5751m90.j.isEmpty()) {
                                        List list2 = C5751m90.j;
                                        List list3 = list2.isEmpty() ^ true ? list2 : null;
                                        String g = list3 != null ? AbstractC1815Rl1.g(" Saved: ", SK.R(list3, null, null, null, ZR0.k0, 31), ".") : null;
                                        StringBuilder o = AbstractC8195vw.o("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", g != null ? g : "", " Unka chehra save karne ke liye: '");
                                        o.append(str2);
                                        o.append(" ka chehra save karo' (wo saamne hon).");
                                        String sb = o.toString();
                                        c5100jY0.getClass();
                                        return new C6251o90(sb, "not_found", false);
                                    }
                                }
                                c5100jY0.getClass();
                                return new C6251o90("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                            }
                            LV lv2 = AbstractC7349sY.b;
                            SX0 sx0 = new SX0(applicationContext, c8610xa2, null);
                            qx0.Q = c5100jY0;
                            qx0.R = applicationContext;
                            qx0.S = c8610xa2;
                            qx0.T = null;
                            qx0.b0 = 3;
                            h = KX2.h(lv2, sx0, qx0);
                            if (h == enumC7579tT) {
                                return enumC7579tT;
                            }
                            context = applicationContext;
                            c5100jY02 = c5100jY0;
                            C1727Qp1 c1727Qp1 = (C1727Qp1) h;
                            list = (List) c1727Qp1.N;
                            intValue = ((Number) c1727Qp1.O).intValue();
                            File file = W5.a;
                            W5.c("FACE photos-of found=" + list.size() + " pending=" + intValue);
                            if (intValue > 0) {
                                str4 = str3;
                                if (list.isEmpty()) {
                                    String str7 = "Gallery ki nayi 1500 photos me " + c8610xa2.b + " ki koi photo nahi mili.";
                                    c5100jY02.getClass();
                                    return new C6251o90(str7, "nothing_to_do", true);
                                }
                                MayaForegroundService mayaForegroundService = c5100jY02.b;
                                String str8 = c8610xa2.a;
                                qx0.Q = c5100jY02;
                                qx0.R = c8610xa2;
                                qx0.S = list;
                                qx0.b0 = 6;
                                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                W2 = mayaForegroundService.W2(str8, null, qx0);
                                if (W2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c8610xa22 = c8610xa2;
                                boolean booleanValue = ((Boolean) W2).booleanValue();
                                String g2 = !booleanValue ? IB0.g(list.size(), c8610xa22.b, str4, " photos mil gayi — screen pe khol di.") : IB0.g(list.size(), c8610xa22.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                                qx0.Q = c5100jY02;
                                qx0.R = g2;
                                qx0.S = null;
                                qx0.Y = booleanValue;
                                qx0.b0 = 7;
                                obj3 = c5100jY02.f(list, qx0);
                                if (obj3 != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                z2 = booleanValue;
                                str6 = g2;
                                c5100jY04 = c5100jY02;
                                return g(c5100jY04, z2, str6 + obj3);
                            }
                            C6383og0 c6383og0 = C6383og0.a;
                            C6383og0.f(context, new C80(17, c5100jY02.b, c8610xa2));
                            int i9 = (intValue / 240) + 1;
                            if (list.isEmpty()) {
                                return new C6251o90(AbstractC6454oy.e(intValue, i9, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                            }
                            MayaForegroundService mayaForegroundService2 = c5100jY02.b;
                            String str9 = c8610xa2.a;
                            qx0.Q = c5100jY02;
                            qx0.R = c8610xa2;
                            qx0.S = list;
                            qx0.U = intValue;
                            qx0.V = i9;
                            qx0.b0 = 4;
                            C3160bo0 c3160bo02 = MayaForegroundService.p5;
                            obj2 = null;
                            if (mayaForegroundService2.W2(str9, null, qx0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8610xa23 = c8610xa2;
                            i = intValue;
                            i2 = i9;
                            String str10 = c8610xa23.b;
                            int size = list.size();
                            qx0.Q = c5100jY02;
                            qx0.R = str10;
                            qx0.S = obj2;
                            qx0.U = 1;
                            qx0.V = size;
                            qx0.W = i;
                            qx0.X = i2;
                            qx0.b0 = 5;
                            obj3 = c5100jY02.f(list, qx0);
                            if (obj3 != enumC7579tT) {
                                return enumC7579tT;
                            }
                            i3 = i2;
                            i4 = i;
                            c5100jY03 = c5100jY02;
                            i5 = size;
                            i6 = 1;
                            str5 = str10;
                            return g(c5100jY03, i6 != 0, str5 + str3 + i5 + " photos abhi tak mili, screen pe khol di. Baaki " + i4 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + obj3);
                        }
                        str3 = " ki ";
                        z = true;
                        c5751m90.getClass();
                        if (z) {
                        }
                        c8610xa2 = b;
                        if (c8610xa2 == null) {
                        }
                        break;
                    case 1:
                        c5751m90 = qx0.T;
                        applicationContext = (Context) qx0.S;
                        str2 = (String) qx0.R;
                        c5100jY0 = qx0.Q;
                        LX2.c(obj3);
                        if (Y80.g(applicationContext)) {
                        }
                        break;
                    case 2:
                        c5751m90 = qx0.T;
                        applicationContext = (Context) qx0.S;
                        str2 = (String) qx0.R;
                        c5100jY0 = qx0.Q;
                        LX2.c(obj3);
                        if (((Boolean) obj3).booleanValue()) {
                        }
                        z = true;
                        c5751m90.getClass();
                        if (z) {
                        }
                        c8610xa2 = b;
                        if (c8610xa2 == null) {
                        }
                        break;
                    case 3:
                        C8610xa2 c8610xa24 = (C8610xa2) qx0.S;
                        context = (Context) qx0.R;
                        c5100jY02 = qx0.Q;
                        LX2.c(obj3);
                        str3 = " ki ";
                        c8610xa2 = c8610xa24;
                        h = obj3;
                        C1727Qp1 c1727Qp12 = (C1727Qp1) h;
                        list = (List) c1727Qp12.N;
                        intValue = ((Number) c1727Qp12.O).intValue();
                        File file2 = W5.a;
                        W5.c("FACE photos-of found=" + list.size() + " pending=" + intValue);
                        if (intValue > 0) {
                        }
                        break;
                    case 4:
                        i2 = qx0.V;
                        i = qx0.U;
                        List list4 = (List) qx0.S;
                        c8610xa23 = (C8610xa2) qx0.R;
                        C5100jY0 c5100jY05 = qx0.Q;
                        LX2.c(obj3);
                        obj2 = null;
                        str3 = " ki ";
                        list = list4;
                        c5100jY02 = c5100jY05;
                        String str102 = c8610xa23.b;
                        int size2 = list.size();
                        qx0.Q = c5100jY02;
                        qx0.R = str102;
                        qx0.S = obj2;
                        qx0.U = 1;
                        qx0.V = size2;
                        qx0.W = i;
                        qx0.X = i2;
                        qx0.b0 = 5;
                        obj3 = c5100jY02.f(list, qx0);
                        if (obj3 != enumC7579tT) {
                        }
                        break;
                    case 5:
                        i3 = qx0.X;
                        i4 = qx0.W;
                        i5 = qx0.V;
                        i6 = qx0.U;
                        str5 = (String) qx0.R;
                        c5100jY03 = qx0.Q;
                        LX2.c(obj3);
                        str3 = " ki ";
                        if (i6 != 0) {
                        }
                        return g(c5100jY03, i6 != 0, str5 + str3 + i5 + " photos abhi tak mili, screen pe khol di. Baaki " + i4 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + obj3);
                    case 6:
                        List list5 = (List) qx0.S;
                        c8610xa22 = (C8610xa2) qx0.R;
                        C5100jY0 c5100jY06 = qx0.Q;
                        LX2.c(obj3);
                        list = list5;
                        c5100jY02 = c5100jY06;
                        W2 = obj3;
                        str4 = " ki ";
                        boolean booleanValue2 = ((Boolean) W2).booleanValue();
                        if (!booleanValue2) {
                        }
                        qx0.Q = c5100jY02;
                        qx0.R = g2;
                        qx0.S = null;
                        qx0.Y = booleanValue2;
                        qx0.b0 = 7;
                        obj3 = c5100jY02.f(list, qx0);
                        if (obj3 != enumC7579tT) {
                        }
                        break;
                    case 7:
                        z2 = qx0.Y;
                        str6 = (String) qx0.R;
                        c5100jY04 = qx0.Q;
                        LX2.c(obj3);
                        return g(c5100jY04, z2, str6 + obj3);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        qx0 = new QX0(this, cs);
        Object obj32 = qx0.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (qx0.b0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, int i, String str2, boolean z, CS cs) {
        TX0 tx0;
        int i2;
        C5100jY0 c5100jY0;
        if (cs instanceof TX0) {
            tx0 = (TX0) cs;
            int i3 = tx0.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tx0.T = i3 - Integer.MIN_VALUE;
                TX0 tx02 = tx0;
                Object obj = tx02.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = tx02.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    C0812Hu1 c0812Hu1 = (C0812Hu1) this.b.B4.getValue();
                    tx02.Q = this;
                    tx02.T = 1;
                    obj = c0812Hu1.a(str, i, str2, z, tx02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5100jY0 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5100jY0 = tx02.Q;
                    LX2.c(obj);
                }
                C0188Bu1 c0188Bu1 = (C0188Bu1) obj;
                boolean z2 = c0188Bu1.a;
                c5100jY0.getClass();
                return new C6251o90(c0188Bu1.b, c0188Bu1.c, z2);
            }
        }
        tx0 = new TX0(this, cs);
        TX0 tx022 = tx0;
        Object obj2 = tx022.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = tx022.T;
        if (i2 != 0) {
        }
        C0188Bu1 c0188Bu12 = (C0188Bu1) obj2;
        boolean z22 = c0188Bu12.a;
        c5100jY0.getClass();
        return new C6251o90(c0188Bu12.b, c0188Bu12.c, z22);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(boolean z, boolean z2, CS cs) {
        VX0 vx0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        boolean z3;
        C5100jY0 c5100jY0;
        boolean z4;
        String str;
        C5100jY0 c5100jY02;
        int i2;
        VX0 vx02;
        boolean z5;
        C5100jY0 c5100jY03;
        long elapsedRealtime;
        boolean z6;
        boolean z7;
        if (cs instanceof VX0) {
            vx0 = (VX0) cs;
            int i3 = vx0.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vx0.Y = i3 - Integer.MIN_VALUE;
                obj = vx0.W;
                enumC7579tT = EnumC7579tT.N;
                i = vx0.Y;
                if (i != 0) {
                    LX2.c(obj);
                    if (!z) {
                        WatchmanActivity watchmanActivity = WatchmanActivity.p0;
                        WatchmanActivity watchmanActivity2 = WatchmanActivity.p0;
                        if (watchmanActivity2 == null) {
                            z4 = false;
                        } else {
                            watchmanActivity2.runOnUiThread(new WB1(watchmanActivity2, 20));
                            z4 = true;
                        }
                        str = z4 ? "Watchman band kar diya. " : "Watchman pehle se band hai. ";
                        vx0.S = this;
                        vx0.T = str;
                        vx0.Q = z4;
                        vx0.U = 1;
                        vx0.Y = 1;
                        obj = KX2.h(AbstractC7349sY.b, new XX0(this.b, null), vx0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5100jY02 = this;
                        i2 = 1;
                        if (i2 != 0) {
                        }
                        String str2 = str + obj;
                        if (z4) {
                        }
                        c5100jY02.getClass();
                        return new C6251o90(str2, r5, r6);
                    }
                    MayaForegroundService mayaForegroundService = this.b;
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    if (!mayaForegroundService.f2()) {
                        return new C6251o90("Camera permission OFF hai — Permissions screen se 'Camera' allow karo.", "needs_input", false);
                    }
                    LV lv = AbstractC7349sY.b;
                    WX0 wx0 = new WX0(this.b, null);
                    vx0.S = this;
                    vx0.Q = z2;
                    vx0.Y = 2;
                    if (KX2.h(lv, wx0, vx0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    z3 = z2;
                    c5100jY0 = this;
                    C5751m90 c5751m90 = C5751m90.a;
                    if (!C5751m90.f()) {
                    }
                } else {
                    if (i == 1) {
                        i2 = vx0.U;
                        z4 = vx0.Q;
                        str = vx0.T;
                        c5100jY02 = vx0.S;
                        LX2.c(obj);
                        boolean z8 = i2 != 0;
                        String str22 = str + obj;
                        String str3 = z4 ? null : "nothing_to_do";
                        c5100jY02.getClass();
                        return new C6251o90(str22, str3, z8);
                    }
                    if (i == 2) {
                        z3 = vx0.Q;
                        c5100jY0 = vx0.S;
                        LX2.c(obj);
                        C5751m90 c5751m902 = C5751m90.a;
                        if (!C5751m90.f()) {
                            c5100jY0.getClass();
                            return new C6251o90("Pehle apna chehra save karo — warna watchman har chehre ko anjaan samjhega, tumhe bhi.", "needs_input", false);
                        }
                        WatchmanActivity watchmanActivity3 = WatchmanActivity.p0;
                        if (AbstractC4331gT2.c()) {
                            return g(c5100jY0, true, "Watchman pehle se chal raha hai.");
                        }
                        MayaForegroundService mayaForegroundService2 = c5100jY0.b;
                        try {
                            mayaForegroundService2.startActivity(new Intent(mayaForegroundService2, (Class<?>) WatchmanActivity.class).addFlags(268435456).putExtra("names", z3));
                        } catch (Throwable unused) {
                        }
                        vx02 = vx0;
                        z5 = z3;
                        c5100jY03 = c5100jY0;
                        elapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                    } else {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z6 = vx0.R;
                            z7 = vx0.Q;
                            c5100jY03 = vx0.S;
                            LX2.c(obj);
                            boolean z9 = obj == null;
                            if (z6) {
                                c5100jY03.getClass();
                                return new C6251o90("Watchman screen nahi khul payi — user Maya app me Settings → Advanced → Faces → Face Lock & more se start kare.", "blocked_by_os", false);
                            }
                            return g(c5100jY03, true, "Watchman screen khul gayi aur camera nazar rakh raha hai. User ko bolo phone ko stand pe darwaze ki taraf rakhe aur charger laga de. " + (z9 ? "Anjaan chehra dikha to photo Telegram pe bhej dungi." : "Telegram connect nahi hai, isliye alert sirf phone pe aur 'Who tried to get in' list me aayega.") + (z7 ? " Saved log aaye to unka naam bolungi; anjaan ke liye alert jaise pehle." : ""));
                        }
                        elapsedRealtime = vx0.V;
                        z5 = vx0.Q;
                        C5100jY0 c5100jY04 = vx0.S;
                        LX2.c(obj);
                        vx02 = vx0;
                        c5100jY03 = c5100jY04;
                    }
                }
                do {
                    WatchmanActivity watchmanActivity4 = WatchmanActivity.p0;
                    if (!AbstractC4331gT2.c() || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        boolean c = AbstractC4331gT2.c();
                        WP k = WP.c.k(c5100jY03.b.getApplicationContext());
                        vx02.S = c5100jY03;
                        vx02.Q = z5;
                        vx02.R = c;
                        vx02.Y = 4;
                        obj = k.a("telegram", vx02);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        z6 = c;
                        z7 = z5;
                        if (obj == null) {
                        }
                        if (z6) {
                        }
                    } else {
                        vx02.S = c5100jY03;
                        vx02.Q = z5;
                        vx02.V = elapsedRealtime;
                        vx02.Y = 3;
                    }
                } while (AbstractC4040fJ2.d(100L, vx02) != enumC7579tT);
                return enumC7579tT;
            }
        }
        vx0 = new VX0(this, cs);
        obj = vx0.W;
        enumC7579tT = EnumC7579tT.N;
        i = vx0.Y;
        if (i != 0) {
        }
        do {
            WatchmanActivity watchmanActivity42 = WatchmanActivity.p0;
            if (AbstractC4331gT2.c()) {
            }
            boolean c2 = AbstractC4331gT2.c();
            WP k2 = WP.c.k(c5100jY03.b.getApplicationContext());
            vx02.S = c5100jY03;
            vx02.Q = z5;
            vx02.R = c2;
            vx02.Y = 4;
            obj = k2.a("telegram", vx02);
            if (obj != enumC7579tT) {
            }
        } while (AbstractC4040fJ2.d(100L, vx02) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        YX0 yx0;
        int i;
        String str;
        int i2;
        C5100jY0 c5100jY0;
        if (cs instanceof YX0) {
            yx0 = (YX0) cs;
            int i3 = yx0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yx0.V = i3 - Integer.MIN_VALUE;
                Object obj = yx0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = yx0.V;
                if (i != 0) {
                    LX2.c(obj);
                    C0767Hj0 c0767Hj0 = C7996v80.b;
                    MayaForegroundService mayaForegroundService = this.b;
                    if (c0767Hj0.F(mayaForegroundService.getApplicationContext()).a.getLong("watch_started_at", 0L) <= 0) {
                        return new C6251o90("Watchman abhi tak kabhi chala nahi — 'darwaze pe nazar rakho' bolo to shuru karun.", "nothing_to_do", false);
                    }
                    WatchmanActivity watchmanActivity = WatchmanActivity.p0;
                    String str2 = AbstractC4331gT2.c() ? "Watchman abhi chal raha hai. " : "Watchman abhi band hai. ";
                    yx0.Q = this;
                    yx0.R = str2;
                    yx0.S = 1;
                    yx0.V = 1;
                    Object h = KX2.h(AbstractC7349sY.b, new XX0(mayaForegroundService, null), yx0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str = str2;
                    obj = h;
                    i2 = 1;
                    c5100jY0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = yx0.S;
                    str = yx0.R;
                    c5100jY0 = yx0.Q;
                    LX2.c(obj);
                }
                return g(c5100jY0, i2 != 0, str + obj);
            }
        }
        yx0 = new YX0(this, cs);
        Object obj2 = yx0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = yx0.V;
        if (i != 0) {
        }
        if (i2 != 0) {
        }
        return g(c5100jY0, i2 != 0, str + obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, CS cs) {
        ZX0 zx0;
        int i;
        Context context;
        String str2;
        C5100jY0 c5100jY0;
        C5100jY0 c5100jY02;
        C4242g71 c4242g71;
        C4242g71 c4242g712;
        C5100jY0 c5100jY03;
        List list;
        C4130fg0 c4130fg0;
        C4130fg0 c4130fg02;
        C5100jY0 c5100jY04;
        List list2;
        String n;
        String sb;
        if (cs instanceof ZX0) {
            zx0 = (ZX0) cs;
            int i2 = zx0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zx0.V = i2 - Integer.MIN_VALUE;
                Object obj = zx0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = zx0.V;
                if (i != 0) {
                    LX2.c(obj);
                    Context applicationContext = this.b.getApplicationContext();
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 < 34 ? i3 < 33 ? RQ2.b(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : !(RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") == 0 || RQ2.b(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                        return new C6251o90("Gallery ki photos padhne ki permission nahi hai. User ko bolo Settings → Advanced → Permissions me Photos allow kare.", "needs_input", false);
                    }
                    LV lv = AbstractC7349sY.b;
                    C2845aY0 c2845aY0 = new C2845aY0(applicationContext, null);
                    zx0.Q = this;
                    zx0.R = str;
                    zx0.S = applicationContext;
                    zx0.V = 1;
                    if (KX2.h(lv, c2845aY0, zx0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    context = applicationContext;
                    str2 = str;
                    c5100jY0 = this;
                } else if (i == 1) {
                    context = zx0.S;
                    str2 = (String) zx0.R;
                    c5100jY0 = zx0.Q;
                    LX2.c(obj);
                } else if (i == 2) {
                    context = zx0.S;
                    str2 = (String) zx0.R;
                    c5100jY0 = zx0.Q;
                    LX2.c(obj);
                    c4242g71 = (C4242g71) obj;
                    if (c4242g71 != null) {
                        String str3 = "'" + str2 + "' naam ya path ki koi photo nahi mili — poora path do (jaise /sdcard/Maya/photo.jpg).";
                        c5100jY0.getClass();
                        return new C6251o90(str3, "not_found", false);
                    }
                    RV rv = AbstractC7349sY.a;
                    C3597dY0 c3597dY0 = new C3597dY0(context, c4242g71, null);
                    zx0.Q = c5100jY0;
                    zx0.R = c4242g71;
                    zx0.S = null;
                    zx0.V = 3;
                    Object h = KX2.h(rv, c3597dY0, zx0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4242g712 = c4242g71;
                    obj = h;
                    c5100jY03 = c5100jY0;
                    list = (List) obj;
                    if (list != null) {
                    }
                } else {
                    if (i == 3) {
                        c4242g712 = (C4242g71) zx0.R;
                        c5100jY03 = zx0.Q;
                        LX2.c(obj);
                        list = (List) obj;
                        if (list != null) {
                            return g(c5100jY03, false, "Photo '" + c4242g712.a + "' khul nahi paayi, ya chehra model is phone pe nahi chal raha.");
                        }
                        MayaForegroundService mayaForegroundService = c5100jY03.b;
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        mayaForegroundService.s2(list);
                        File file = W5.a;
                        int size = list.size();
                        ArrayList arrayList = new ArrayList(UK.t(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(AbstractC1564Pa2.p0(3, ((C70) it.next()).b.a.name()));
                        }
                        W5.c("FACE photo by-path n=" + size + " kinds=" + arrayList);
                        return new C6251o90(AbstractC3830eU.k("Photo '", c4242g712.a, "': ", PP2.e(list)), null, true);
                    }
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4130fg02 = (C4130fg0) zx0.R;
                        c5100jY04 = zx0.Q;
                        LX2.c(obj);
                        list2 = (List) obj;
                        if (list2 != null) {
                            return g(c5100jY04, false, "Photo khul nahi paayi, ya chehra model is phone pe nahi chal raha.");
                        }
                        MayaForegroundService mayaForegroundService2 = c5100jY04.b;
                        C3160bo0 c3160bo02 = MayaForegroundService.p5;
                        mayaForegroundService2.s2(list2);
                        long j = 60;
                        long f = BU2.f(((System.currentTimeMillis() / 1000) - c4130fg02.c) / j, 0L);
                        File file2 = W5.a;
                        int size2 = list2.size();
                        ArrayList arrayList2 = new ArrayList(UK.t(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(AbstractC1564Pa2.p0(3, ((C70) it2.next()).b.a.name()));
                        }
                        W5.c("FACE photo n=" + size2 + " kinds=" + arrayList2 + " age=" + f + "m");
                        String g = f < 1 ? "abhi-abhi li gayi" : f < 60 ? AbstractC5894mj.g(f, " minute pehle ki") : f < 1440 ? AbstractC5894mj.g(f / j, " ghante pehle ki") : AbstractC5894mj.g(f / 1440, " din pehle ki");
                        if (list2.isEmpty()) {
                            n = AbstractC1815Rl1.g("Gallery ki sabse nayi photo (", g, ") me koi chehra nahi mila.");
                        } else {
                            ArrayList arrayList3 = new ArrayList(UK.t(list2, 10));
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                O80 o80 = ((C70) it3.next()).b;
                                N80 n80 = o80.b;
                                int ordinal = o80.a.ordinal();
                                if (ordinal == 0) {
                                    String h2 = PP2.h(n80.c);
                                    String d = PP2.d(n80.a);
                                    StringBuilder sb2 = new StringBuilder();
                                    AbstractC3637di0.o(sb2, n80.b, " (", h2, ") — pakka");
                                    sb2.append(d);
                                    sb = sb2.toString();
                                } else if (ordinal == 1) {
                                    sb = AbstractC6454oy.g(new StringBuilder("shayad "), n80.b, " — pakka nahi");
                                } else if (ordinal == 2) {
                                    sb = "ek anjaan chehra";
                                } else {
                                    if (ordinal != 3) {
                                        throw new RuntimeException();
                                    }
                                    sb = "ek chehra bahut chhota hai, pehchana nahi ja sakta";
                                }
                                arrayList3.add(sb);
                            }
                            n = AbstractC5894mj.n(AbstractC5894mj.q("Gallery ki sabse nayi photo (", list2.size(), g, ") me ", " chehr"), list2.size() == 1 ? "a" : "e", ": ", SK.R(arrayList3, "; ", null, null, null, 62), ". Sirf 'pakka' waalon ka naam lo. Photo unhe bhejni ho to PEHLE user se poochho, 'haan' ke baad har ek ke phone contact naam pe whatsapp_send_file (type=image, query khali — wahi sabse nayi photo jaati hai) chalao. Anjaan ka naam guess mat karo.");
                        }
                        return new C6251o90(n, null, true);
                    }
                    context = (Context) zx0.R;
                    c5100jY02 = zx0.Q;
                    LX2.c(obj);
                    c4130fg0 = (C4130fg0) obj;
                    if (c4130fg0 != null) {
                        c5100jY02.getClass();
                        return new C6251o90("Gallery me koi photo nahi mili.", "not_found", false);
                    }
                    RV rv2 = AbstractC7349sY.a;
                    C3847eY0 c3847eY0 = new C3847eY0(context, c4130fg0, null);
                    zx0.Q = c5100jY02;
                    zx0.R = c4130fg0;
                    zx0.V = 5;
                    Object h3 = KX2.h(rv2, c3847eY0, zx0);
                    if (h3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4130fg02 = c4130fg0;
                    obj = h3;
                    c5100jY04 = c5100jY02;
                    list2 = (List) obj;
                    if (list2 != null) {
                    }
                }
                if (Y80.g(context)) {
                    Y80.c(context);
                    c5100jY0.getClass();
                    return new C6251o90("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                }
                C5751m90 c5751m90 = C5751m90.a;
                if (C5751m90.f()) {
                    c5100jY0.getClass();
                    return new C6251o90("Koi chehra save nahi hai, isliye photo me kisi ko naam se nahi pehchan sakti.", "needs_input", false);
                }
                if (!(!AbstractC2396Xa2.p(str2))) {
                    LV lv2 = AbstractC7349sY.b;
                    C3346cY0 c3346cY0 = new C3346cY0(context, null);
                    zx0.Q = c5100jY0;
                    zx0.R = context;
                    zx0.S = null;
                    zx0.V = 4;
                    obj = KX2.h(lv2, c3346cY0, zx0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5100jY02 = c5100jY0;
                    c4130fg0 = (C4130fg0) obj;
                    if (c4130fg0 != null) {
                    }
                } else {
                    if (V61.b(str2)) {
                        String str4 = "'" + str2 + "' Termux ke private folder me hai — pehle termux_run se use /sdcard me copy karo, phir us path ke saath dobara chalao.";
                        c5100jY0.getClass();
                        return new C6251o90(str4, "needs_input", false);
                    }
                    LV lv3 = AbstractC7349sY.b;
                    C3096bY0 c3096bY0 = new C3096bY0(null, context, str2);
                    zx0.Q = c5100jY0;
                    zx0.R = str2;
                    zx0.S = context;
                    zx0.V = 2;
                    obj = KX2.h(lv3, c3096bY0, zx0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4242g71 = (C4242g71) obj;
                    if (c4242g71 != null) {
                    }
                }
            }
        }
        zx0 = new ZX0(this, cs);
        Object obj2 = zx0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = zx0.V;
        if (i != 0) {
        }
        if (Y80.g(context)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0241, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x036e A[Catch: all -> 0x0385, TRY_LEAVE, TryCatch #0 {all -> 0x0385, blocks: (B:16:0x0368, B:18:0x036e), top: B:15:0x0368 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02fd A[Catch: all -> 0x0348, TRY_LEAVE, TryCatch #1 {all -> 0x0348, blocks: (B:21:0x0387, B:27:0x0390, B:28:0x0392, B:37:0x02c6, B:42:0x02fd, B:46:0x034b, B:55:0x02da, B:57:0x02e2, B:59:0x02e8), top: B:36:0x02c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r3v31, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, CS cs) {
        C4098fY0 c4098fY0;
        int i;
        String d;
        MayaForegroundService mayaForegroundService;
        C5100jY0 c5100jY0;
        C5100jY0 c5100jY02;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        long j;
        long currentTimeMillis;
        C2745a90 c2745a90;
        Z80 z80;
        long j2;
        long j3;
        Z80 z802;
        MayaForegroundService mayaForegroundService2;
        String str2;
        long j4;
        boolean z;
        C6251o90 c6251o90;
        int i2 = 2;
        int i3 = 1;
        try {
            if (cs instanceof C4098fY0) {
                c4098fY0 = (C4098fY0) cs;
                int i4 = c4098fY0.X;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c4098fY0.X = i4 - Integer.MIN_VALUE;
                    Object obj = c4098fY0.V;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c4098fY0.X;
                    boolean z2 = false;
                    if (i != 0) {
                        LX2.c(obj);
                        String c = C8266wD0.c(3, 0L);
                        if (c == null) {
                            c = "";
                        }
                        if (!AbstractC2396Xa2.p(c)) {
                            ArrayList g = W70.g(c);
                            if (!g.isEmpty()) {
                                Iterator it = g.iterator();
                                while (it.hasNext()) {
                                    String str3 = (String) it.next();
                                    if (!W70.c(str3) && !W70.q.contains(str3) && !W70.w.contains(str3)) {
                                        List list = W70.e;
                                        if (!(list instanceof Collection) || !list.isEmpty()) {
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                if (AbstractC2396Xa2.u(str3, (String) it2.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                    Iterator it3 = g.iterator();
                                    int i5 = 0;
                                    loop2: while (it3.hasNext()) {
                                        int i6 = i5 + 1;
                                        String str4 = (String) it3.next();
                                        if (!W70.o.contains(str4) && !W70.v.contains(str4)) {
                                            List list2 = W70.p;
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it4 = list2.iterator();
                                                while (it4.hasNext()) {
                                                    if (AbstractC2396Xa2.u(str4, (String) it4.next(), z2)) {
                                                    }
                                                }
                                            }
                                            i5 = i6;
                                            i2 = 2;
                                            i3 = 1;
                                            z2 = false;
                                        }
                                        String str5 = (String) SK.N(i6, g);
                                        if ((!W70.r.contains(str4) && !W70.x.contains(str4)) || str5 == null || (!W70.s.contains(str5) && !W70.y.contains(str5))) {
                                            if ((AbstractC2396Xa2.u(str4, "bhul", z2) || AbstractC2396Xa2.u(str4, "bhool", z2) || AbstractC2396Xa2.u(str4, "भूल", z2)) && str5 != null) {
                                                List list3 = W70.t;
                                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                    Iterator it5 = list3.iterator();
                                                    while (it5.hasNext()) {
                                                        if (AbstractC2396Xa2.u(str5, (String) it5.next(), z2)) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                if (W70.z.contains(str5)) {
                                                    continue;
                                                }
                                            }
                                            String str6 = (String) SK.N(i5 - 1, g);
                                            Set set = W70.L;
                                            Set set2 = W70.m;
                                            if (str6 == null || (!set2.contains(str6) && !set.contains(str6) && !str6.equals("dont") && !str6.equals("don"))) {
                                                int min = Math.min(i5 + i2, g.size() - i3);
                                                if (i6 <= min) {
                                                    int i7 = i6;
                                                    while (true) {
                                                        String str7 = (String) g.get(i7);
                                                        if (set2.contains(str7) || set.contains(str7)) {
                                                            String str8 = (String) SK.N(i7 + 1, g);
                                                            boolean z3 = (str8 == null || !(AbstractC2396Xa2.u(str8, "kar", z2) || AbstractC2396Xa2.u(str8, "kr", z2) || AbstractC2396Xa2.u(str8, "कर", z2))) ? z2 : true;
                                                            if ((!TX2.b(str7, "na") && !TX2.b(str7, "ना")) || z3) {
                                                                if (str8 != null) {
                                                                    List list4 = W70.u;
                                                                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                                                        Iterator it6 = list4.iterator();
                                                                        while (it6.hasNext()) {
                                                                            if (AbstractC2396Xa2.u(str8, (String) it6.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (i7 == min) {
                                                            break loop2;
                                                        }
                                                        i7++;
                                                        z2 = false;
                                                    }
                                                }
                                                W5.c("FACE whose_face asked OFF -> off path, no scan");
                                                MayaForegroundService mayaForegroundService3 = this.b;
                                                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                                mayaForegroundService3.getClass();
                                                String r2 = MayaForegroundService.r2("serviceFaceOff", new C1727Qp1[0]);
                                                if (r2 == null) {
                                                    r2 = "User face feature band karna chahta hai: camera mat kholo. Face Lock Settings → Advanced → Faces me band hota hai; saved chehra forget_face se.";
                                                }
                                                return new C6251o90(r2, "needs_input", false);
                                            }
                                        }
                                        i5 = i6;
                                        i2 = 2;
                                        i3 = 1;
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        if ((!AbstractC2396Xa2.p(c)) && W70.b(c) == 2) {
                            W5.c("FACE redirect whose_face -> scanner");
                            WW0 ww0 = this.b.k4;
                            String d2 = W70.d(c, str);
                            c4098fY0.Q = this;
                            c4098fY0.X = 1;
                            obj = ww0.g(c4098fY0, d2, false);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c5100jY02 = this;
                            C7453sy c7453sy = (C7453sy) obj;
                            return g(c5100jY02, c7453sy.a, c7453sy.b);
                        }
                        d = W70.d(c, str);
                        mayaForegroundService = this.b;
                        C4625he1 c4625he12 = mayaForegroundService.s4;
                        c4098fY0.Q = this;
                        c4098fY0.R = d;
                        c4098fY0.S = c4625he12;
                        c4098fY0.T = mayaForegroundService;
                        c4098fY0.X = 2;
                        if (c4625he12.d(c4098fY0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5100jY0 = this;
                        c4625he1 = c4625he12;
                        interfaceC3872ee1 = c4625he1;
                        j = AbstractC0389Ds2.a.get();
                        currentTimeMillis = System.currentTimeMillis();
                        c2745a90 = mayaForegroundService.r4;
                        z80 = c2745a90.b;
                        if (z80 != null) {
                            long j5 = c2745a90.a;
                            j2 = j;
                            j3 = currentTimeMillis - z80.a;
                            if (0 <= j3) {
                                z802 = z80;
                                if (z802 != null) {
                                }
                            }
                            z802 = null;
                            if (z802 != null) {
                            }
                        }
                        j2 = j;
                        z802 = null;
                        if (z802 != null) {
                        }
                    } else {
                        if (i == 1) {
                            c5100jY02 = (C5100jY0) c4098fY0.Q;
                            LX2.c(obj);
                            C7453sy c7453sy2 = (C7453sy) obj;
                            return g(c5100jY02, c7453sy2.a, c7453sy2.b);
                        }
                        if (i == 2) {
                            MayaForegroundService mayaForegroundService4 = c4098fY0.T;
                            ?? r3 = (InterfaceC3872ee1) c4098fY0.S;
                            String str9 = (String) c4098fY0.R;
                            c5100jY0 = (C5100jY0) c4098fY0.Q;
                            LX2.c(obj);
                            mayaForegroundService = mayaForegroundService4;
                            d = str9;
                            c4625he1 = r3;
                            interfaceC3872ee1 = c4625he1;
                            try {
                                j = AbstractC0389Ds2.a.get();
                                currentTimeMillis = System.currentTimeMillis();
                                c2745a90 = mayaForegroundService.r4;
                                z80 = c2745a90.b;
                                if (z80 != null && TX2.b(z80.b, d) && z80.c == j) {
                                    long j52 = c2745a90.a;
                                    j2 = j;
                                    j3 = currentTimeMillis - z80.a;
                                    if (0 <= j3 && j3 <= j52) {
                                        z802 = z80;
                                        if (z802 != null) {
                                            File file = W5.a;
                                            W5.c("FACE whose repeat " + (currentTimeMillis - z802.a) + "ms — kept quiet");
                                            String str10 = "Ye scan abhi " + ((currentTimeMillis - z802.a) / 1000) + " second pehle ho chuka aur user ko jawab mil chuka hai. DOBARA mat bolo — chup raho jab tak user kuch naya na pooche.";
                                            c5100jY0.getClass();
                                            return new C6251o90(str10, "nothing_to_do", true);
                                        }
                                        mayaForegroundService.t4 = true;
                                        try {
                                            c4098fY0.Q = d;
                                            c4098fY0.R = interfaceC3872ee1;
                                            c4098fY0.S = mayaForegroundService;
                                            c4098fY0.T = null;
                                            long j6 = j2;
                                            c4098fY0.U = j6;
                                            c4098fY0.X = 3;
                                            Object o = c5100jY0.o(d, c4098fY0);
                                            if (o == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            str2 = d;
                                            mayaForegroundService2 = mayaForegroundService;
                                            j4 = j6;
                                            obj = o;
                                        } catch (Throwable th) {
                                            th = th;
                                            mayaForegroundService2 = mayaForegroundService;
                                            z = false;
                                            mayaForegroundService2.t4 = z;
                                            throw th;
                                        }
                                    }
                                } else {
                                    j2 = j;
                                }
                                z802 = null;
                                if (z802 != null) {
                                }
                            } finally {
                                ((C4625he1) interfaceC3872ee1).f(null);
                            }
                        } else {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            long j7 = c4098fY0.U;
                            mayaForegroundService2 = (MayaForegroundService) c4098fY0.S;
                            interfaceC3872ee1 = (InterfaceC3872ee1) c4098fY0.R;
                            String str11 = (String) c4098fY0.Q;
                            try {
                                LX2.c(obj);
                                str2 = str11;
                                j4 = j7;
                            } catch (Throwable th2) {
                                th = th2;
                                z = false;
                                mayaForegroundService2.t4 = z;
                                throw th;
                            }
                        }
                    }
                    c6251o90 = (C6251o90) obj;
                    if (c6251o90.a) {
                        C2745a90 c2745a902 = mayaForegroundService2.r4;
                        long currentTimeMillis2 = System.currentTimeMillis();
                        String str12 = c6251o90.b;
                        c2745a902.getClass();
                        c2745a902.b = new Z80(currentTimeMillis2, j4, str2, str12);
                    }
                    mayaForegroundService2.t4 = false;
                    return c6251o90;
                }
            }
            c6251o90 = (C6251o90) obj;
            if (c6251o90.a) {
            }
            mayaForegroundService2.t4 = false;
            return c6251o90;
        } catch (Throwable th3) {
            th = th3;
            z = false;
            mayaForegroundService2.t4 = z;
            throw th;
        }
        c4098fY0 = new C4098fY0(this, cs);
        Object obj2 = c4098fY0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4098fY0.X;
        boolean z22 = false;
        if (i != 0) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0026. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0175 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01ed -> B:12:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(String str, CS cs) {
        C4349gY0 c4349gY0;
        Context applicationContext;
        String str2;
        C5100jY0 c5100jY0;
        C5100jY0 c5100jY02;
        C6251o90 c6251o90;
        boolean z;
        C6751q90 c6751q90;
        String str3;
        WW0 ww0;
        C5100jY0 c5100jY03;
        long elapsedRealtime;
        C7453sy c7453sy;
        String str4;
        C6751q90 c6751q902;
        int i;
        C5100jY0 c5100jY04;
        long j;
        long j2;
        HN1 hn1;
        Float f;
        C6751q90 c6751q903;
        if (cs instanceof C4349gY0) {
            c4349gY0 = (C4349gY0) cs;
            int i2 = c4349gY0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4349gY0.Y = i2 - Integer.MIN_VALUE;
                Object obj = c4349gY0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c4349gY0.Y) {
                    case 0:
                        LX2.c(obj);
                        applicationContext = this.b.getApplicationContext();
                        C6534pH1 c6534pH1 = W70.a;
                        String c = C8266wD0.c(3, 0L);
                        if (c == null) {
                            c = "";
                        }
                        String d = W70.d(c, str);
                        LV lv = AbstractC7349sY.b;
                        C4600hY0 c4600hY0 = new C4600hY0(applicationContext, null);
                        c4349gY0.Q = this;
                        c4349gY0.R = applicationContext;
                        c4349gY0.S = d;
                        c4349gY0.Y = 1;
                        if (KX2.h(lv, c4600hY0, c4349gY0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str2 = d;
                        c5100jY0 = this;
                        C5751m90 c5751m90 = C5751m90.a;
                        if (!C5751m90.f()) {
                            c5100jY0.getClass();
                            C3160bo0 c3160bo0 = MayaForegroundService.p5;
                            c5100jY0.b.getClass();
                            String r2 = MayaForegroundService.r2("serviceFaceExplain", new C1727Qp1[0]);
                            if (r2 == null) {
                                r2 = "Abhi koi chehra save nahi hai. User ko bolo 'mera chehra save karo' (enroll_face). Kisi ka naam guess mat karo.";
                            }
                            return new C6251o90(r2, "needs_input", false);
                        }
                        if (!Y80.g(applicationContext)) {
                            Y80.c(applicationContext);
                            c5100jY0.getClass();
                            return new C6251o90("Chehra pehchanne ka model abhi phone pe nahi hai — download shuru kar diya (~10 MB, ek hi baar). Ek-do minute me dobara poochhna. Tab tak kisi ka naam mat lo.", "needs_input", false);
                        }
                        MayaForegroundService mayaForegroundService = c5100jY0.b;
                        C3160bo0 c3160bo02 = MayaForegroundService.p5;
                        if (!mayaForegroundService.f2()) {
                            return new C6251o90("Camera permission OFF hai — Permissions screen se 'Camera' allow karo.", "needs_permission", false);
                        }
                        RV rv = AbstractC7349sY.a;
                        C4851iY0 c4851iY0 = new C4851iY0(applicationContext, null);
                        c4349gY0.Q = c5100jY0;
                        c4349gY0.R = str2;
                        c4349gY0.S = null;
                        c4349gY0.Y = 2;
                        obj = KX2.h(rv, c4851iY0, c4349gY0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c5100jY02 = c5100jY0;
                        if (obj != null) {
                            c5100jY02.getClass();
                            return new C6251o90("Chehra pehchanne ka model is phone pe chal nahi paya. User ko sach batao — abhi face recognition yahan kaam nahi karega. Kisi ka naam guess mat karo.", "error", false);
                        }
                        MayaForegroundService mayaForegroundService2 = c5100jY02.b;
                        c4349gY0.Q = c5100jY02;
                        c4349gY0.R = str2;
                        c4349gY0.Y = 3;
                        obj = MayaForegroundService.i0(c4349gY0, mayaForegroundService2, str2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6251o90 = (C6251o90) obj;
                        if (c6251o90 == null) {
                            return c6251o90;
                        }
                        C3160bo0 c3160bo03 = MayaForegroundService.p5;
                        if (MayaForegroundService.c6) {
                            C1310Mp0 c1310Mp0 = MainActivity.k0;
                            if (MainActivity.l0) {
                                z = true;
                                C1265Me c1265Me = AbstractC7000r90.a;
                                c6751q90 = AbstractC7000r90.d;
                                if (c6751q90 != null || (str3 = c6751q90.b) == null) {
                                    str3 = MayaForegroundService.Z5;
                                }
                                if (z && !TX2.b(str3, str2)) {
                                    ww0 = c5100jY02.b.k4;
                                    c4349gY0.Q = c5100jY02;
                                    c4349gY0.R = str2;
                                    c4349gY0.Y = 4;
                                    if (ww0.c(c4349gY0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                                c5100jY03 = c5100jY02;
                                elapsedRealtime = SystemClock.elapsedRealtime();
                                WW0 ww02 = c5100jY03.b.k4;
                                c4349gY0.Q = c5100jY03;
                                c4349gY0.R = str2;
                                c4349gY0.T = elapsedRealtime;
                                c4349gY0.Y = 5;
                                obj = ww02.g(c4349gY0, str2, false);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c7453sy = (C7453sy) obj;
                                if (c7453sy.a) {
                                    String str5 = c7453sy.b;
                                    c5100jY03.getClass();
                                    return new C6251o90(str5, "blocked_by_os", false);
                                }
                                long j3 = 7000 + elapsedRealtime;
                                str4 = str2;
                                c6751q902 = null;
                                i = 0;
                                long j4 = elapsedRealtime;
                                c5100jY04 = c5100jY03;
                                j = j3;
                                j2 = j4;
                                if (SystemClock.elapsedRealtime() < j) {
                                    C1265Me c1265Me2 = AbstractC7000r90.a;
                                    c6751q903 = AbstractC7000r90.d;
                                    if (c6751q903 == null || c6751q903.a <= j2 || !TX2.b(c6751q903.b, str4) || c6751q903 == c6751q902) {
                                        c6751q903 = c6751q902;
                                    } else {
                                        i++;
                                        if (c6751q903.e || i >= 5) {
                                            c6751q902 = c6751q903;
                                        }
                                    }
                                    c4349gY0.Q = c5100jY04;
                                    c4349gY0.R = str4;
                                    c4349gY0.S = c6751q903;
                                    c4349gY0.T = j2;
                                    c4349gY0.V = i;
                                    c4349gY0.U = j;
                                    c4349gY0.Y = 6;
                                    if (AbstractC4040fJ2.d(150L, c4349gY0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c6751q902 = c6751q903;
                                    if (SystemClock.elapsedRealtime() < j) {
                                    }
                                }
                                hn1 = c5100jY04.b.G4;
                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                synchronized (hn1) {
                                    hn1.g = 10000 + elapsedRealtime2;
                                    if (hn1.a()) {
                                        hn1.b = true;
                                        hn1.c = elapsedRealtime2;
                                        int[] iArr = hn1.e;
                                        if (iArr != null) {
                                            hn1.i = iArr;
                                        }
                                    }
                                }
                                if (c6751q902 == null) {
                                    return new C6251o90("Camera khul gaya par abhi frame nahi aaya — 2-3 second baad dobara poochho. Naam guess mat karo.", "error", false);
                                }
                                List list = c6751q902.e ? c6751q902.d : c6751q902.c;
                                O60 o60 = c5100jY04.b.o4;
                                o60.b = PP2.f(list);
                                o60.a = null;
                                o60.c = 0;
                                File file = W5.a;
                                int size = list.size();
                                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(AbstractC1564Pa2.p0(3, ((C70) it.next()).b.a.name()));
                                }
                                Iterator it2 = list.iterator();
                                if (it2.hasNext()) {
                                    float f2 = ((C70) it2.next()).b.c;
                                    while (it2.hasNext()) {
                                        f2 = Math.max(f2, ((C70) it2.next()).b.c);
                                    }
                                    f = new Float(f2);
                                } else {
                                    f = null;
                                }
                                String format = String.format("%.2f", Arrays.copyOf(new Object[]{new Float(f != null ? f.floatValue() : 0.0f)}, 1));
                                StringBuilder q = AbstractC5894mj.q("FACE whose via=scanner lens=", size, str4, " n=", " kinds=");
                                q.append(arrayList);
                                q.append(" best=");
                                q.append(format);
                                q.append(" frames=");
                                q.append(i);
                                W5.c(q.toString());
                                C5751m90 c5751m902 = C5751m90.a;
                                return new C6251o90(PP2.b(str4, list, C5751m90.d()), null, true);
                            }
                        }
                        z = false;
                        C1265Me c1265Me3 = AbstractC7000r90.a;
                        c6751q90 = AbstractC7000r90.d;
                        if (c6751q90 != null) {
                        }
                        str3 = MayaForegroundService.Z5;
                        if (z) {
                            ww0 = c5100jY02.b.k4;
                            c4349gY0.Q = c5100jY02;
                            c4349gY0.R = str2;
                            c4349gY0.Y = 4;
                            if (ww0.c(c4349gY0) == enumC7579tT) {
                            }
                        }
                        c5100jY03 = c5100jY02;
                        elapsedRealtime = SystemClock.elapsedRealtime();
                        WW0 ww022 = c5100jY03.b.k4;
                        c4349gY0.Q = c5100jY03;
                        c4349gY0.R = str2;
                        c4349gY0.T = elapsedRealtime;
                        c4349gY0.Y = 5;
                        obj = ww022.g(c4349gY0, str2, false);
                        if (obj == enumC7579tT) {
                        }
                        c7453sy = (C7453sy) obj;
                        if (c7453sy.a) {
                        }
                        break;
                    case 1:
                        str2 = (String) c4349gY0.S;
                        applicationContext = (Context) c4349gY0.R;
                        c5100jY0 = c4349gY0.Q;
                        LX2.c(obj);
                        C5751m90 c5751m903 = C5751m90.a;
                        if (!C5751m90.f()) {
                        }
                        break;
                    case 2:
                        str2 = (String) c4349gY0.R;
                        c5100jY02 = c4349gY0.Q;
                        LX2.c(obj);
                        if (obj != null) {
                        }
                        break;
                    case 3:
                        str2 = (String) c4349gY0.R;
                        c5100jY02 = c4349gY0.Q;
                        LX2.c(obj);
                        c6251o90 = (C6251o90) obj;
                        if (c6251o90 == null) {
                        }
                        break;
                    case 4:
                        str2 = (String) c4349gY0.R;
                        c5100jY02 = c4349gY0.Q;
                        LX2.c(obj);
                        c5100jY03 = c5100jY02;
                        elapsedRealtime = SystemClock.elapsedRealtime();
                        WW0 ww0222 = c5100jY03.b.k4;
                        c4349gY0.Q = c5100jY03;
                        c4349gY0.R = str2;
                        c4349gY0.T = elapsedRealtime;
                        c4349gY0.Y = 5;
                        obj = ww0222.g(c4349gY0, str2, false);
                        if (obj == enumC7579tT) {
                        }
                        c7453sy = (C7453sy) obj;
                        if (c7453sy.a) {
                        }
                        break;
                    case 5:
                        elapsedRealtime = c4349gY0.T;
                        str2 = (String) c4349gY0.R;
                        c5100jY03 = c4349gY0.Q;
                        LX2.c(obj);
                        c7453sy = (C7453sy) obj;
                        if (c7453sy.a) {
                        }
                        break;
                    case 6:
                        j = c4349gY0.U;
                        i = c4349gY0.V;
                        j2 = c4349gY0.T;
                        c6751q903 = (C6751q90) c4349gY0.S;
                        str4 = (String) c4349gY0.R;
                        c5100jY04 = c4349gY0.Q;
                        LX2.c(obj);
                        c6751q902 = c6751q903;
                        if (SystemClock.elapsedRealtime() < j) {
                        }
                        hn1 = c5100jY04.b.G4;
                        long elapsedRealtime22 = SystemClock.elapsedRealtime();
                        synchronized (hn1) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c4349gY0 = new C4349gY0(this, cs);
        Object obj2 = c4349gY0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c4349gY0.Y) {
        }
    }
}

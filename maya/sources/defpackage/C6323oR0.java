package defpackage;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: oR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6323oR0 {
    public final InterfaceC7329sT a;
    public final C9114zb2 b;
    public final C1221Lt c;
    public final C3572dS d;
    public final C7822uR0 e;
    public final YQ1 f;
    public final C5671lp2 g;
    public final InterfaceC1167Lf0 h;
    public final InterfaceC0543Ff0 i;
    public final InterfaceC0543Ff0 j;
    public volatile F82 k;
    public volatile String l;
    public volatile NL m;
    public final AtomicReference n = new AtomicReference(EnumC2817aR0.P);
    public volatile String o = "";

    public C6323oR0(AS as, C9114zb2 c9114zb2, C1221Lt c1221Lt, C3572dS c3572dS, C7822uR0 c7822uR0, YQ1 yq1, C5671lp2 c5671lp2, C4724i21 c4724i21, C6343oW0 c6343oW0, C6343oW0 c6343oW02) {
        this.a = as;
        this.b = c9114zb2;
        this.c = c1221Lt;
        this.d = c3572dS;
        this.e = c7822uR0;
        this.f = yq1;
        this.g = c5671lp2;
        this.h = c4724i21;
        this.i = c6343oW0;
        this.j = c6343oW02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x00aa, code lost:
    
        if (r1 == r3) goto L111;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0027. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C6323oR0 c6323oR0, C6823qR0 c6823qR0, CS cs) {
        C5823mR0 c5823mR0;
        C6823qR0 c6823qR02;
        C8322wR0 c8322wR0;
        String uuid;
        C6323oR0 c6323oR02;
        C8322wR0 c8322wR02;
        C8072vR0 c8072vR0;
        EnumC7579tT enumC7579tT;
        C6323oR0 c6323oR03 = c6323oR0;
        c6323oR0.getClass();
        if (cs instanceof C5823mR0) {
            c5823mR0 = (C5823mR0) cs;
            int i = c5823mR0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5823mR0.U = i - Integer.MIN_VALUE;
                Object obj = c5823mR0.S;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                switch (c5823mR0.U) {
                    case 0:
                        LX2.c(obj);
                        C1221Lt c1221Lt = c6323oR03.c;
                        c5823mR0.Q = c6323oR03;
                        c6823qR02 = c6823qR0;
                        c5823mR0.R = c6823qR02;
                        c5823mR0.U = 1;
                        obj = c1221Lt.a(c5823mR0);
                        enumC7579tT = enumC7579tT2;
                        break;
                    case 1:
                        C6823qR0 c6823qR03 = (C6823qR0) c5823mR0.R;
                        C6323oR0 c6323oR04 = c5823mR0.Q;
                        LX2.c(obj);
                        c6823qR02 = c6823qR03;
                        c6323oR03 = c6323oR04;
                        C8683xt c8683xt = (C8683xt) obj;
                        C7822uR0 c7822uR0 = c6323oR03.e;
                        String c = AbstractC3637di0.c(c6823qR02.a);
                        String a = c6823qR02.a();
                        synchronized (c7822uR0) {
                            uuid = UUID.randomUUID().toString();
                            c8322wR0 = new C8322wR0(uuid, c, a, "running", H30.N, "", System.currentTimeMillis(), null);
                            M92 m92 = c7822uR0.d;
                            m92.getClass();
                            m92.j(null, c8322wR0);
                            KX2.d(c7822uR0.b, null, 0, new C7572tR0(c7822uR0, null), 3);
                        }
                        c6323oR03.l = uuid;
                        File file = W5.a;
                        IB0.l("==== MARKETING ", AbstractC3637di0.c(c6823qR02.a), ": ", c6823qR02.a());
                        int i2 = c6823qR02.a;
                        if (i2 == 0) {
                            throw null;
                        }
                        if (i2 == 9 || i2 == 10 || i2 == 11 || i2 == 12) {
                            c5823mR0.Q = c6323oR03;
                            c5823mR0.R = c8322wR0;
                            c5823mR0.U = 2;
                            obj = c6323oR03.p(c6823qR02, c8683xt, uuid, c5823mR0);
                            enumC7579tT = enumC7579tT2;
                            if (obj != enumC7579tT2) {
                                c6323oR02 = c6323oR03;
                                c8322wR02 = c8322wR0;
                                c8072vR0 = (C8072vR0) obj;
                                C8072vR0 c8072vR02 = c8072vR0;
                                String str = !c8072vR02.c ? "partial" : c8072vR02.b ? "done" : "failed";
                                c6323oR02.e.d(c8322wR02.a, str, c8072vR02.d);
                                c6323oR02.l = null;
                                File file2 = W5.a;
                                IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR02.d));
                                enumC7579tT = c8072vR02;
                            }
                        } else {
                            if (i2 == 0) {
                                throw null;
                            }
                            if (i2 == 13 || i2 == 14) {
                                c5823mR0.Q = c6323oR03;
                                c5823mR0.R = c8322wR0;
                                c5823mR0.U = 3;
                                obj = c6323oR03.n(c6823qR02, c8683xt, c5823mR0);
                                enumC7579tT = enumC7579tT2;
                                if (obj != enumC7579tT2) {
                                    c6323oR02 = c6323oR03;
                                    c8322wR02 = c8322wR0;
                                    c8072vR0 = (C8072vR0) obj;
                                    C8072vR0 c8072vR022 = c8072vR0;
                                    if (!c8072vR022.c) {
                                    }
                                    c6323oR02.e.d(c8322wR02.a, str, c8072vR022.d);
                                    c6323oR02.l = null;
                                    File file22 = W5.a;
                                    IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR022.d));
                                    enumC7579tT = c8072vR022;
                                }
                            } else {
                                if (i2 == 0) {
                                    throw null;
                                }
                                if (i2 == 1 || i2 == 15 || i2 == 16) {
                                    c5823mR0.Q = c6323oR03;
                                    c5823mR0.R = c8322wR0;
                                    c5823mR0.U = 4;
                                    obj = c6323oR03.o(c6823qR02, c8683xt, c5823mR0);
                                    enumC7579tT = enumC7579tT2;
                                    if (obj != enumC7579tT2) {
                                        c6323oR02 = c6323oR03;
                                        c8322wR02 = c8322wR0;
                                        c8072vR0 = (C8072vR0) obj;
                                        C8072vR0 c8072vR0222 = c8072vR0;
                                        if (!c8072vR0222.c) {
                                        }
                                        c6323oR02.e.d(c8322wR02.a, str, c8072vR0222.d);
                                        c6323oR02.l = null;
                                        File file222 = W5.a;
                                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR0222.d));
                                        enumC7579tT = c8072vR0222;
                                    }
                                } else if (i2 == 17) {
                                    c5823mR0.Q = c6323oR03;
                                    c5823mR0.R = c8322wR0;
                                    c5823mR0.U = 5;
                                    obj = c6323oR03.l(c6823qR02, c8683xt, c5823mR0);
                                    enumC7579tT = enumC7579tT2;
                                    if (obj != enumC7579tT2) {
                                        c6323oR02 = c6323oR03;
                                        c8322wR02 = c8322wR0;
                                        c8072vR0 = (C8072vR0) obj;
                                        C8072vR0 c8072vR02222 = c8072vR0;
                                        if (!c8072vR02222.c) {
                                        }
                                        c6323oR02.e.d(c8322wR02.a, str, c8072vR02222.d);
                                        c6323oR02.l = null;
                                        File file2222 = W5.a;
                                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR02222.d));
                                        enumC7579tT = c8072vR02222;
                                    }
                                } else if (i2 == 18) {
                                    c5823mR0.Q = c6323oR03;
                                    c5823mR0.R = c8322wR0;
                                    c5823mR0.U = 6;
                                    obj = c6323oR03.k(c6823qR02, c8683xt, c5823mR0);
                                    enumC7579tT = enumC7579tT2;
                                    if (obj != enumC7579tT2) {
                                        c6323oR02 = c6323oR03;
                                        c8322wR02 = c8322wR0;
                                        c8072vR0 = (C8072vR0) obj;
                                        C8072vR0 c8072vR022222 = c8072vR0;
                                        if (!c8072vR022222.c) {
                                        }
                                        c6323oR02.e.d(c8322wR02.a, str, c8072vR022222.d);
                                        c6323oR02.l = null;
                                        File file22222 = W5.a;
                                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR022222.d));
                                        enumC7579tT = c8072vR022222;
                                    }
                                } else if (i2 == 6) {
                                    c5823mR0.Q = c6323oR03;
                                    c5823mR0.R = c8322wR0;
                                    c5823mR0.U = 7;
                                    obj = c6323oR03.e(c6823qR02, c8683xt, uuid, c5823mR0);
                                    enumC7579tT = enumC7579tT2;
                                    if (obj != enumC7579tT2) {
                                        c6323oR02 = c6323oR03;
                                        c8322wR02 = c8322wR0;
                                        c8072vR0 = (C8072vR0) obj;
                                        C8072vR0 c8072vR0222222 = c8072vR0;
                                        if (!c8072vR0222222.c) {
                                        }
                                        c6323oR02.e.d(c8322wR02.a, str, c8072vR0222222.d);
                                        c6323oR02.l = null;
                                        File file222222 = W5.a;
                                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR0222222.d));
                                        enumC7579tT = c8072vR0222222;
                                    }
                                } else if (i2 == 7) {
                                    c5823mR0.Q = c6323oR03;
                                    c5823mR0.R = c8322wR0;
                                    c5823mR0.U = 8;
                                    obj = c6323oR03.g(c6823qR02, c8683xt, c5823mR0);
                                    enumC7579tT = enumC7579tT2;
                                    if (obj != enumC7579tT2) {
                                        c6323oR02 = c6323oR03;
                                        c8322wR02 = c8322wR0;
                                        c8072vR0 = (C8072vR0) obj;
                                        C8072vR0 c8072vR02222222 = c8072vR0;
                                        if (!c8072vR02222222.c) {
                                        }
                                        c6323oR02.e.d(c8322wR02.a, str, c8072vR02222222.d);
                                        c6323oR02.l = null;
                                        File file2222222 = W5.a;
                                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR02222222.d));
                                        enumC7579tT = c8072vR02222222;
                                    }
                                } else {
                                    c5823mR0.Q = c6323oR03;
                                    c5823mR0.R = c8322wR0;
                                    c5823mR0.U = 9;
                                    obj = c6323oR03.m(c6823qR02, c8683xt, c5823mR0);
                                    enumC7579tT = enumC7579tT2;
                                    if (obj != enumC7579tT2) {
                                        c6323oR02 = c6323oR03;
                                        c8322wR02 = c8322wR0;
                                        c8072vR0 = (C8072vR0) obj;
                                        C8072vR0 c8072vR022222222 = c8072vR0;
                                        if (!c8072vR022222222.c) {
                                        }
                                        c6323oR02.e.d(c8322wR02.a, str, c8072vR022222222.d);
                                        c6323oR02.l = null;
                                        File file22222222 = W5.a;
                                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR022222222.d));
                                        enumC7579tT = c8072vR022222222;
                                    }
                                }
                            }
                        }
                        return enumC7579tT;
                    case 2:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR0222222222 = c8072vR0;
                        if (!c8072vR0222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR0222222222.d);
                        c6323oR02.l = null;
                        File file222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR0222222222.d));
                        enumC7579tT = c8072vR0222222222;
                        return enumC7579tT;
                    case 3:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR02222222222 = c8072vR0;
                        if (!c8072vR02222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR02222222222.d);
                        c6323oR02.l = null;
                        File file2222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR02222222222.d));
                        enumC7579tT = c8072vR02222222222;
                        return enumC7579tT;
                    case 4:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR022222222222 = c8072vR0;
                        if (!c8072vR022222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR022222222222.d);
                        c6323oR02.l = null;
                        File file22222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR022222222222.d));
                        enumC7579tT = c8072vR022222222222;
                        return enumC7579tT;
                    case 5:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR0222222222222 = c8072vR0;
                        if (!c8072vR0222222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR0222222222222.d);
                        c6323oR02.l = null;
                        File file222222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR0222222222222.d));
                        enumC7579tT = c8072vR0222222222222;
                        return enumC7579tT;
                    case 6:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR02222222222222 = c8072vR0;
                        if (!c8072vR02222222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR02222222222222.d);
                        c6323oR02.l = null;
                        File file2222222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR02222222222222.d));
                        enumC7579tT = c8072vR02222222222222;
                        return enumC7579tT;
                    case 7:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR022222222222222 = c8072vR0;
                        if (!c8072vR022222222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR022222222222222.d);
                        c6323oR02.l = null;
                        File file22222222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR022222222222222.d));
                        enumC7579tT = c8072vR022222222222222;
                        return enumC7579tT;
                    case 8:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR0222222222222222 = c8072vR0;
                        if (!c8072vR0222222222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR0222222222222222.d);
                        c6323oR02.l = null;
                        File file222222222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR0222222222222222.d));
                        enumC7579tT = c8072vR0222222222222222;
                        return enumC7579tT;
                    case 9:
                        c8322wR02 = (C8322wR0) c5823mR0.R;
                        c6323oR02 = c5823mR0.Q;
                        LX2.c(obj);
                        c8072vR0 = (C8072vR0) obj;
                        C8072vR0 c8072vR02222222222222222 = c8072vR0;
                        if (!c8072vR02222222222222222.c) {
                        }
                        c6323oR02.e.d(c8322wR02.a, str, c8072vR02222222222222222.d);
                        c6323oR02.l = null;
                        File file2222222222222222 = W5.a;
                        IB0.l("MARKETING FINISH ", str, ": ", AbstractC1564Pa2.p0(160, c8072vR02222222222222222.d));
                        enumC7579tT = c8072vR02222222222222222;
                        return enumC7579tT;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c5823mR0 = new C5823mR0(c6323oR03, cs);
        Object obj2 = c5823mR0.S;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        switch (c5823mR0.U) {
        }
    }

    public static /* synthetic */ Object c(C6323oR0 c6323oR0, ER er, MR mr, NR nr, int i, boolean z, DS ds, int i2) {
        return c6323oR0.b(er, mr, nr, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? false : z, ds);
    }

    public static C8072vR0 h(C6823qR0 c6823qR0, String str) {
        return new C8072vR0(c6823qR0, false, false, str, "", H30.N, false);
    }

    public static String i(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        int i = 0;
        while (true) {
            char c = ' ';
            if (i >= str.length()) {
                break;
            }
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt) || charAt == ' ' || charAt == '-') {
                c = charAt;
            }
            arrayList.add(Character.valueOf(c));
            i++;
        }
        List d0 = AbstractC1564Pa2.d0(SK.R(arrayList, "", null, null, null, 62), new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String p0 = AbstractC1564Pa2.p0(50, SK.R(arrayList2, " ", null, null, null, 62));
        if (p0.length() == 0) {
            p0 = "workflow";
        }
        return "n8n - " + ((Object) p0);
    }

    public static String q(C7571tR c7571tR) {
        StringBuilder sb = new StringBuilder();
        sb.append(c7571tR.c.O + " ka draft ban gaya (" + c7571tR.d.O + "), Content tab me save hai.\n");
        String str = c7571tR.f;
        if (!AbstractC2396Xa2.p(str)) {
            AbstractC1815Rl1.k("Hook: ", str, "\n", sb);
        }
        for (C2806aO1 c2806aO1 : SK.l0(c7571tR.l, 6)) {
            StringBuilder g = AbstractC8232w42.g("Scene ", c2806aO1.a, ": ");
            g.append(c2806aO1.b);
            sb.append(g.toString());
            String str2 = c2806aO1.d;
            if (!AbstractC2396Xa2.p(str2)) {
                sb.append(" | VO: ".concat(str2));
            }
            sb.append('\n');
        }
        int i = 0;
        for (Object obj : c7571tR.k) {
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            P02 p02 = (P02) obj;
            String str3 = p02.a;
            String str4 = p02.b;
            StringBuilder l = AbstractC8195vw.l("Slide ", i2, ": ", str3, AbstractC2396Xa2.p(str4) ? "" : " - ".concat(str4));
            l.append("\n");
            sb.append(l.toString());
            i = i2;
        }
        String str5 = c7571tR.g;
        if (!AbstractC2396Xa2.p(str5)) {
            AbstractC1815Rl1.k("Caption: ", str5, "\n", sb);
        }
        String str6 = c7571tR.j;
        if (!AbstractC2396Xa2.p(str6)) {
            AbstractC1815Rl1.k("Brief (shuru ka hissa, poora Marketing screen pe hai): ", AbstractC1564Pa2.p0(500, str6), "\n", sb);
        }
        String str7 = c7571tR.i;
        if (!AbstractC2396Xa2.p(str7)) {
            AbstractC1815Rl1.k("CTA: ", str7, "\n", sb);
        }
        if (!c7571tR.h.isEmpty()) {
            AbstractC1815Rl1.k("Hashtags: ", SK.R(c7571tR.h, " ", null, null, null, 62), "\n", sb);
        }
        sb.append("Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.");
        return AbstractC1564Pa2.p0(1400, sb.toString());
    }

    public static C7571tR r(OR or, long j, long j2) {
        UR ur = UR.Q;
        return new C7571tR(0L, j, or.a, or.b, or.e, or.f, or.g, or.h, or.i, or.j, or.k, or.l, or.c, ur, j2, 0L, 0L, 0L, 0L, H30.N);
    }

    public static String s(C5615lb2 c5615lb2) {
        String p0;
        String str;
        String str2;
        if (c5615lb2.d) {
            p0 = AbstractC1564Pa2.p0(120, c5615lb2.c());
            str = "AI provider abhi busy hai (";
            str2 = ") - thodi der me dobara try karo.";
        } else {
            p0 = AbstractC1564Pa2.p0(120, c5615lb2.c());
            str = "AI brain ne jawab nahi diya (";
            str2 = ") - Settings me sub-agent key check karo.";
        }
        return AbstractC1815Rl1.g(str, p0, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:139:0x0412. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x049f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0969 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x098a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r1v97, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00f9 -> B:11:0x0105). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ER er, MR mr, NR nr, int i, boolean z, CS cs) {
        C3068bR0 c3068bR0;
        int i2;
        ER er2;
        NR nr2;
        int i3;
        boolean z2;
        C6323oR0 c6323oR0;
        C3068bR0 c3068bR02;
        int i4;
        int i5;
        UG1 ug1;
        MR mr2;
        int i6;
        C6323oR0 c6323oR02;
        MR mr3;
        C5615lb2 c5615lb2;
        int i7;
        int i8;
        ER er3;
        C3068bR0 c3068bR03;
        UG1 ug12;
        int i9;
        boolean z3;
        EnumC7579tT enumC7579tT;
        C3068bR0 c3068bR04;
        int i10;
        ?? arrayList;
        ER er4;
        int i11;
        UG1 ug13;
        int i12;
        C6323oR0 c6323oR03;
        NR nr3;
        String str;
        Object pr;
        ArrayList arrayList2;
        NR nr4;
        String str2;
        ArrayList arrayList3;
        String str3;
        ArrayList arrayList4;
        NR nr5;
        String str4;
        String str5;
        ArrayList arrayList5;
        int i13;
        String str6;
        int i14;
        int i15;
        C2806aO1 c2806aO1;
        P02 p02;
        C6323oR0 c6323oR04;
        int i16;
        String c;
        ER er5;
        ER er6;
        if (cs instanceof C3068bR0) {
            c3068bR0 = (C3068bR0) cs;
            int i17 = c3068bR0.c0;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                c3068bR0.c0 = i17 - Integer.MIN_VALUE;
                Object obj = c3068bR0.a0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i2 = c3068bR0.c0;
                if (i2 != 0) {
                    LX2.c(obj);
                    this.o = "";
                    ?? obj2 = new Object();
                    er2 = er;
                    obj2.N = er2;
                    nr2 = nr;
                    i3 = i;
                    z2 = z;
                    c6323oR0 = this;
                    c3068bR02 = c3068bR0;
                    i4 = 0;
                    i5 = 2;
                    ug1 = obj2;
                    mr2 = mr;
                    if (i4 < i5) {
                    }
                } else if (i2 == 1) {
                    int i18 = c3068bR0.Y;
                    int i19 = c3068bR0.X;
                    int i20 = c3068bR0.W;
                    z2 = c3068bR0.Z;
                    int i21 = c3068bR0.V;
                    UG1 ug14 = c3068bR0.U;
                    NR nr6 = c3068bR0.T;
                    mr3 = c3068bR0.S;
                    ER er7 = c3068bR0.R;
                    c6323oR02 = c3068bR0.Q;
                    LX2.c(obj);
                    c5615lb2 = (C5615lb2) obj;
                    i7 = i20;
                    i8 = i21;
                    i6 = i18;
                    er3 = er7;
                    i4 = i19;
                    nr2 = nr6;
                    c3068bR03 = c3068bR0;
                    ug12 = ug14;
                    if (c5615lb2.a()) {
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i6 = c3068bR0.Y;
                    i4 = c3068bR0.X;
                    i5 = c3068bR0.W;
                    boolean z4 = c3068bR0.Z;
                    int i22 = c3068bR0.V;
                    UG1 ug15 = c3068bR0.U;
                    nr2 = c3068bR0.T;
                    MR mr4 = c3068bR0.S;
                    ER er8 = c3068bR0.R;
                    C6323oR0 c6323oR05 = c3068bR0.Q;
                    LX2.c(obj);
                    c5615lb2 = (C5615lb2) obj;
                    i7 = i5;
                    mr3 = mr4;
                    z2 = z4;
                    C3068bR0 c3068bR05 = c3068bR0;
                    ug12 = ug15;
                    er3 = er8;
                    c3068bR03 = c3068bR05;
                    int i23 = i22;
                    c6323oR02 = c6323oR05;
                    i8 = i23;
                    if (c5615lb2.a()) {
                        c6323oR02.getClass();
                        c6323oR02.o = s(c5615lb2);
                        return null;
                    }
                    Set set = RR.a;
                    String str7 = c5615lb2.a;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String obj3 = AbstractC1564Pa2.s0(str7).toString();
                    if (AbstractC2396Xa2.u(obj3, "```", false)) {
                        String X = AbstractC1564Pa2.X("```", obj3);
                        i9 = i7;
                        String l0 = AbstractC1564Pa2.l0(X, '\n', "");
                        if (l0.length() > 0 && !AbstractC1564Pa2.y(l0, ' ') && l0.length() <= 12) {
                            X = AbstractC1564Pa2.h0(X, '\n', "");
                        }
                        obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.o0(X, "```")).toString();
                    } else {
                        i9 = i7;
                    }
                    String str8 = "): ";
                    if (AbstractC2396Xa2.p(obj3)) {
                        pr = new QR("empty reply");
                        er4 = er3;
                        i11 = i8;
                        z3 = z2;
                        ug13 = ug12;
                        enumC7579tT = enumC7579tT2;
                        i12 = i6;
                        c3068bR04 = c3068bR03;
                        i10 = i4;
                    } else {
                        List S = AbstractC1564Pa2.S(obj3);
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it = S.iterator();
                        z3 = z2;
                        ArrayList arrayList7 = null;
                        boolean z5 = false;
                        while (it.hasNext()) {
                            EnumC7579tT enumC7579tT3 = enumC7579tT2;
                            String str9 = (String) it.next();
                            C3068bR0 c3068bR06 = c3068bR03;
                            int i24 = i4;
                            Iterator it2 = it;
                            String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str9).toString(), '*', '#', '-', ' ');
                            if (AbstractC2396Xa2.u(t0, "@@", false) && AbstractC2396Xa2.u(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("@@", t0)).toString().toUpperCase(Locale.ROOT), "ITEM", false)) {
                                arrayList7 = new ArrayList();
                                arrayList6.add(arrayList7);
                                it = it2;
                                enumC7579tT2 = enumC7579tT3;
                                c3068bR03 = c3068bR06;
                                i4 = i24;
                                z5 = true;
                            } else {
                                if (arrayList7 != null) {
                                    arrayList7.add(str9);
                                }
                                it = it2;
                                enumC7579tT2 = enumC7579tT3;
                                c3068bR03 = c3068bR06;
                                i4 = i24;
                            }
                        }
                        enumC7579tT = enumC7579tT2;
                        c3068bR04 = c3068bR03;
                        i10 = i4;
                        H30 h30 = H30.N;
                        Set set2 = RR.a;
                        if (z5) {
                            arrayList = new ArrayList();
                            Iterator it3 = arrayList6.iterator();
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                List list = (List) next;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it4 = list.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        if (!AbstractC2396Xa2.p((String) it4.next())) {
                                            arrayList.add(next);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (!S.isEmpty()) {
                                Iterator it5 = S.iterator();
                                while (it5.hasNext()) {
                                    if (RR.c((String) it5.next()) != null) {
                                        arrayList = Collections.singletonList(S);
                                    }
                                }
                            }
                            arrayList = h30;
                        }
                        if (arrayList.isEmpty()) {
                            pr = new QR("no labelled content found");
                            er4 = er3;
                            i11 = i8;
                            ug13 = ug12;
                            i12 = i6;
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it6 = arrayList.iterator();
                            int i25 = 0;
                            while (it6.hasNext()) {
                                i25++;
                                List list2 = (List) it6.next();
                                ArrayList arrayList10 = new ArrayList();
                                Iterator it7 = it6;
                                ArrayList arrayList11 = new ArrayList();
                                H30 h302 = h30;
                                ArrayList arrayList12 = new ArrayList();
                                Iterator it8 = list2.iterator();
                                ER er9 = er3;
                                int i26 = i8;
                                UG1 ug16 = ug12;
                                int i27 = i6;
                                String str10 = "";
                                String str11 = str10;
                                String str12 = str11;
                                String str13 = str12;
                                C6323oR0 c6323oR06 = c6323oR02;
                                H30 h303 = h302;
                                String str14 = null;
                                EnumC7821uR enumC7821uR = null;
                                DR dr = null;
                                int i28 = 0;
                                String str15 = str13;
                                while (true) {
                                    String str16 = str8;
                                    if (it8.hasNext()) {
                                        String str17 = (String) it8.next();
                                        C1727Qp1 c2 = RR.c(str17);
                                        Iterator it9 = it8;
                                        if (c2 == null || !TX2.b(str14, "BODY")) {
                                            arrayList4 = arrayList8;
                                            nr5 = nr2;
                                            str4 = str11;
                                            str5 = str15;
                                            if (c2 == null) {
                                                String obj4 = AbstractC1564Pa2.s0(str17).toString();
                                                if (str14 != null) {
                                                    arrayList5 = arrayList9;
                                                    switch (str14.hashCode()) {
                                                        case 2044322:
                                                            if (str14.equals("BODY")) {
                                                                arrayList12.add(AbstractC1564Pa2.u0(str17).toString());
                                                                break;
                                                            }
                                                            break;
                                                        case 2223395:
                                                            if (str14.equals("HOOK") && obj4.length() > 0) {
                                                                str12 = RR.b(str12, obj4, " ");
                                                                break;
                                                            }
                                                            break;
                                                        case 78717036:
                                                            if (str14.equals("SCENE") && obj4.length() > 0 && (!arrayList11.isEmpty())) {
                                                                C2806aO1 c2806aO12 = (C2806aO1) arrayList11.remove(arrayList11.size() - 1);
                                                                arrayList11.add(new C2806aO1(c2806aO12.a, c2806aO12.b, c2806aO12.c, RR.b(c2806aO12.d, obj4, " ")));
                                                                break;
                                                            }
                                                            break;
                                                        case 78988689:
                                                            if (str14.equals("SLIDE") && obj4.length() > 0 && (!arrayList10.isEmpty())) {
                                                                P02 p022 = (P02) arrayList10.remove(arrayList10.size() - 1);
                                                                arrayList10.add(new P02(p022.a, RR.b(p022.b, obj4, " ")));
                                                                break;
                                                            }
                                                            break;
                                                        case 1270556102:
                                                            if (str14.equals("CAPTION") && obj4.length() > 0) {
                                                                str10 = RR.b(str10, obj4, "\n");
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                    str8 = str16;
                                                    arrayList8 = arrayList4;
                                                    nr2 = nr5;
                                                    arrayList9 = arrayList5;
                                                } else {
                                                    arrayList5 = arrayList9;
                                                }
                                            } else {
                                                arrayList5 = arrayList9;
                                                str14 = (String) c2.N;
                                                String str18 = (String) c2.O;
                                                String str19 = str10;
                                                switch (str14.hashCode()) {
                                                    case -1934878934:
                                                        if (str14.equals("PILLAR")) {
                                                            str13 = AbstractC1564Pa2.p0(60, RR.a(str18));
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case -1637656461:
                                                        if (str14.equals("PLATFORM")) {
                                                            DR.P.getClass();
                                                            dr = C8356wZ2.H(str18);
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 67056:
                                                        if (str14.equals("CTA")) {
                                                            str11 = RR.a(str18);
                                                            str15 = str5;
                                                            break;
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                    case 67452:
                                                        if (str14.equals("DAY")) {
                                                            int length = str18.length();
                                                            int i29 = 0;
                                                            while (true) {
                                                                if (i29 < length) {
                                                                    i13 = 1;
                                                                    if (!Character.isDigit(str18.charAt(i29))) {
                                                                        i29++;
                                                                    } else {
                                                                        str6 = str18.substring(i29);
                                                                    }
                                                                } else {
                                                                    i13 = 1;
                                                                    str6 = "";
                                                                }
                                                            }
                                                            int length2 = str6.length();
                                                            int i30 = 0;
                                                            while (true) {
                                                                if (i30 >= length2) {
                                                                    i14 = 0;
                                                                } else if (Character.isDigit(str6.charAt(i30))) {
                                                                    i30 += i13;
                                                                } else {
                                                                    i14 = 0;
                                                                    str6 = str6.substring(0, i30);
                                                                }
                                                            }
                                                            Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.p0(3, str6));
                                                            if (k != null) {
                                                                int intValue = k.intValue();
                                                                if (i13 > intValue || intValue >= 367) {
                                                                    k = null;
                                                                }
                                                                if (k != null) {
                                                                    i15 = k.intValue();
                                                                    i28 = i15;
                                                                    str11 = str4;
                                                                    str15 = str5;
                                                                    break;
                                                                }
                                                            }
                                                            i15 = i14;
                                                            i28 = i15;
                                                            str11 = str4;
                                                            str15 = str5;
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 2044322:
                                                        if (str14.equals("BODY") && (!AbstractC2396Xa2.p(str18))) {
                                                            AbstractC8195vw.w(str18, arrayList12);
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 2223395:
                                                        if (str14.equals("HOOK")) {
                                                            str12 = RR.a(str18);
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 2306964:
                                                        if (str14.equals("KIND")) {
                                                            EnumC7821uR.P.getClass();
                                                            enumC7821uR = C3841eW2.H(str18);
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 78717036:
                                                        if (str14.equals("SCENE")) {
                                                            List d0 = AbstractC1564Pa2.d0(str18, new char[]{'|'}, 0, 6);
                                                            ArrayList arrayList13 = new ArrayList(UK.t(d0, 10));
                                                            Iterator it10 = d0.iterator();
                                                            while (it10.hasNext()) {
                                                                arrayList13.add(RR.a((String) it10.next()));
                                                            }
                                                            if (!arrayList13.isEmpty()) {
                                                                Iterator it11 = arrayList13.iterator();
                                                                while (it11.hasNext()) {
                                                                    if (((String) it11.next()).length() != 0) {
                                                                        if (arrayList13.size() == 1) {
                                                                            c2806aO1 = new C2806aO1("", (String) arrayList13.get(0), "", "");
                                                                        } else {
                                                                            String p0 = AbstractC1564Pa2.p0(24, (String) arrayList13.get(0));
                                                                            String str20 = (String) SK.N(1, arrayList13);
                                                                            if (str20 == null) {
                                                                                str20 = "";
                                                                            }
                                                                            String p03 = AbstractC1564Pa2.p0(400, str20);
                                                                            String str21 = (String) SK.N(2, arrayList13);
                                                                            if (str21 == null) {
                                                                                str21 = "";
                                                                            }
                                                                            String p04 = AbstractC1564Pa2.p0(200, str21);
                                                                            List F = SK.F(arrayList13, 3);
                                                                            ArrayList arrayList14 = new ArrayList();
                                                                            for (Object obj5 : F) {
                                                                                if (((String) obj5).length() > 0) {
                                                                                    arrayList14.add(obj5);
                                                                                }
                                                                            }
                                                                            c2806aO1 = new C2806aO1(p0, p03, p04, AbstractC1564Pa2.p0(400, SK.R(arrayList14, " ", null, null, null, 62)));
                                                                        }
                                                                        if (c2806aO1 != null) {
                                                                            arrayList11.add(c2806aO1);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c2806aO1 = null;
                                                            if (c2806aO1 != null) {
                                                            }
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 78988689:
                                                        if (str14.equals("SLIDE")) {
                                                            List d02 = AbstractC1564Pa2.d0(str18, new char[]{'|'}, 0, 6);
                                                            ArrayList arrayList15 = new ArrayList(UK.t(d02, 10));
                                                            Iterator it12 = d02.iterator();
                                                            while (it12.hasNext()) {
                                                                arrayList15.add(RR.a((String) it12.next()));
                                                            }
                                                            String str22 = (String) SK.N(0, arrayList15);
                                                            if (str22 == null) {
                                                                str22 = "";
                                                            }
                                                            if (str22.length() == 0) {
                                                                p02 = null;
                                                            } else {
                                                                String p05 = AbstractC1564Pa2.p0(200, str22);
                                                                List F2 = SK.F(arrayList15, 1);
                                                                ArrayList arrayList16 = new ArrayList();
                                                                for (Object obj6 : F2) {
                                                                    if (((String) obj6).length() > 0) {
                                                                        arrayList16.add(obj6);
                                                                    }
                                                                }
                                                                p02 = new P02(p05, AbstractC1564Pa2.p0(400, SK.R(arrayList16, " ", null, null, null, 62)));
                                                            }
                                                            if (p02 != null) {
                                                                arrayList10.add(p02);
                                                            }
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 79833656:
                                                        if (str14.equals("TITLE")) {
                                                            str15 = RR.a(str18);
                                                            str11 = str4;
                                                            break;
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                    case 931769895:
                                                        if (str14.equals("HASHTAGS")) {
                                                            ?? arrayList17 = new ArrayList();
                                                            char c3 = 0;
                                                            Iterator it13 = AbstractC1564Pa2.d0(str18.replace(',', ' '), new char[]{' ', '\t'}, 0, 6).iterator();
                                                            while (it13.hasNext()) {
                                                                String obj7 = AbstractC1564Pa2.s0((String) it13.next()).toString();
                                                                char[] cArr = new char[1];
                                                                cArr[c3] = '#';
                                                                String x0 = AbstractC1564Pa2.x0(obj7, cArr);
                                                                StringBuilder sb = new StringBuilder();
                                                                int length3 = x0.length();
                                                                for (int i31 = 0; i31 < length3; i31++) {
                                                                    char charAt = x0.charAt(i31);
                                                                    if (Character.isLetterOrDigit(charAt) || charAt == '_') {
                                                                        sb.append(charAt);
                                                                    }
                                                                }
                                                                String sb2 = sb.toString();
                                                                if (sb2.length() != 0) {
                                                                    String concat = "#".concat(sb2);
                                                                    if (!arrayList17.isEmpty()) {
                                                                        Iterator it14 = arrayList17.iterator();
                                                                        while (it14.hasNext()) {
                                                                            if (AbstractC2396Xa2.o((String) it14.next(), concat)) {
                                                                                if (arrayList17.size() < 15) {
                                                                                    h303 = arrayList17;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    arrayList17.add(concat);
                                                                    if (arrayList17.size() < 15) {
                                                                    }
                                                                }
                                                                c3 = 0;
                                                            }
                                                            h303 = arrayList17;
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    case 1270556102:
                                                        if (str14.equals("CAPTION")) {
                                                            str19 = RR.a(str18);
                                                        }
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                    default:
                                                        str11 = str4;
                                                        str15 = str5;
                                                        break;
                                                }
                                                it8 = it9;
                                                str10 = str19;
                                                str8 = str16;
                                                arrayList8 = arrayList4;
                                                nr2 = nr5;
                                                arrayList9 = arrayList5;
                                            }
                                        } else {
                                            arrayList12.add(AbstractC1564Pa2.u0(str17).toString());
                                            arrayList4 = arrayList8;
                                            nr5 = nr2;
                                            str4 = str11;
                                            arrayList5 = arrayList9;
                                            str5 = str15;
                                        }
                                        it8 = it9;
                                        str11 = str4;
                                        str15 = str5;
                                        str8 = str16;
                                        arrayList8 = arrayList4;
                                        nr2 = nr5;
                                        arrayList9 = arrayList5;
                                    } else {
                                        ArrayList arrayList18 = arrayList8;
                                        String str23 = str10;
                                        NR nr7 = nr2;
                                        String str24 = str11;
                                        ArrayList arrayList19 = arrayList9;
                                        String str25 = str15;
                                        String obj8 = AbstractC1564Pa2.s0(SK.R(arrayList12, "\n", null, null, null, 62)).toString();
                                        EnumC7821uR enumC7821uR2 = enumC7821uR == null ? mr3.a : enumC7821uR;
                                        if (enumC7821uR2 == null) {
                                            arrayList2 = arrayList19;
                                            arrayList2.add("item " + i25 + ": no KIND");
                                            str3 = str16;
                                            arrayList3 = arrayList18;
                                            nr4 = nr7;
                                        } else {
                                            arrayList2 = arrayList19;
                                            if (dr == null) {
                                                dr = mr3.b;
                                            }
                                            String str26 = AbstractC2396Xa2.p(str13) ? mr3.c : str13;
                                            String p06 = AbstractC1564Pa2.p0(200, str25);
                                            String p07 = AbstractC1564Pa2.p0(400, str12);
                                            String p08 = AbstractC1564Pa2.p0(2200, str23);
                                            String p09 = AbstractC1564Pa2.p0(200, str24);
                                            String p010 = AbstractC1564Pa2.p0(12000, obj8);
                                            List l02 = SK.l0(arrayList10, 12);
                                            List l03 = SK.l0(arrayList11, 14);
                                            OR or = new OR(enumC7821uR2, dr, str26, i28, p06, p07, p08, h303, p09, p010, l02, l03);
                                            nr4 = nr7;
                                            if (nr4 == NR.O) {
                                                str2 = (AbstractC2396Xa2.p(p06) && AbstractC2396Xa2.p(p07)) ? "no TITLE or HOOK" : null;
                                            } else {
                                                int ordinal = enumC7821uR2.ordinal();
                                                if (ordinal != 0) {
                                                    if (ordinal != 1) {
                                                        if (ordinal == 2) {
                                                            if (l02.size() < 3) {
                                                                str2 = "fewer than 3 SLIDE lines";
                                                            }
                                                            str2 = null;
                                                        } else if (ordinal != 3) {
                                                            if (ordinal != 4 && ordinal != 5) {
                                                                throw new RuntimeException();
                                                            }
                                                            if (AbstractC2396Xa2.p(p010)) {
                                                                str2 = "no BODY";
                                                            }
                                                            str2 = null;
                                                        }
                                                    } else if (AbstractC2396Xa2.p(p07)) {
                                                        str2 = "no HOOK";
                                                    } else {
                                                        if (l03.size() < 2) {
                                                            str2 = "fewer than 2 SCENE lines";
                                                        }
                                                        str2 = null;
                                                    }
                                                }
                                                if (AbstractC2396Xa2.p(p08)) {
                                                    str2 = "no CAPTION";
                                                }
                                                str2 = null;
                                            }
                                            arrayList3 = arrayList18;
                                            if (str2 == null) {
                                                arrayList3.add(or);
                                                str3 = str16;
                                            } else {
                                                StringBuilder h = AbstractC1815Rl1.h("item ", i25, " (");
                                                h.append(enumC7821uR2.N);
                                                str3 = str16;
                                                h.append(str3);
                                                h.append(str2);
                                                arrayList2.add(h.toString());
                                            }
                                        }
                                        arrayList8 = arrayList3;
                                        str8 = str3;
                                        arrayList9 = arrayList2;
                                        nr2 = nr4;
                                        it6 = it7;
                                        h30 = h302;
                                        ug12 = ug16;
                                        er3 = er9;
                                        i6 = i27;
                                        c6323oR02 = c6323oR06;
                                        i8 = i26;
                                    }
                                }
                            }
                            er4 = er3;
                            i11 = i8;
                            ug13 = ug12;
                            ArrayList arrayList20 = arrayList9;
                            i12 = i6;
                            c6323oR03 = c6323oR02;
                            ArrayList arrayList21 = arrayList8;
                            nr3 = nr2;
                            str = str8;
                            if (arrayList21.isEmpty()) {
                                String str27 = (String) SK.M(arrayList20);
                                if (str27 == null) {
                                    str27 = "no usable items";
                                }
                                pr = new QR(str27);
                            } else {
                                pr = new PR(arrayList20, SK.l0(arrayList21, 40));
                            }
                            if (pr instanceof PR) {
                                c6323oR04 = c6323oR03;
                                i16 = i11;
                                if (pr instanceof QR) {
                                    c6323oR04.o = AbstractC1815Rl1.g("jawab padha nahi gaya (", ((QR) pr).b, ")");
                                }
                            } else {
                                Set set3 = RR.a;
                                PR pr2 = (PR) pr;
                                int size = pr2.b.size();
                                if (i11 <= 0 || size * 100 >= i11 * 60) {
                                    return pr;
                                }
                                i16 = i11;
                                c6323oR04 = c6323oR03;
                                c6323oR04.o = AbstractC6454oy.e(pr2.b.size(), i16, "sirf ", "/", " items padhe gaye");
                            }
                            File file = W5.a;
                            W5.c("  MARKETING unreadable reply (attempt " + (i12 + 1) + str + c6323oR04.o);
                            String str28 = c6323oR04.o;
                            C6909qm2 c6909qm2 = C6909qm2.a;
                            c = C6909qm2.c("contentRepair", new C1727Qp1("reason", str28));
                            if (c == null) {
                                er5 = er4;
                                er6 = new ER(er5.a, AbstractC6454oy.g(new StringBuilder(), er5.b, c));
                            } else {
                                er5 = er4;
                                er6 = null;
                            }
                            if (er6 != null) {
                                return null;
                            }
                            UG1 ug17 = ug13;
                            ug17.N = er6;
                            z2 = z3;
                            i4 = i10 + 1;
                            i3 = i16;
                            er2 = er5;
                            mr2 = mr3;
                            c6323oR0 = c6323oR04;
                            enumC7579tT2 = enumC7579tT;
                            c3068bR02 = c3068bR04;
                            i5 = i9;
                            NR nr8 = nr3;
                            ug1 = ug17;
                            nr2 = nr8;
                            if (i4 < i5) {
                                return null;
                            }
                            AbstractC3599dY2.d(c3068bR02.O);
                            if (z2) {
                                C9114zb2 c9114zb2 = c6323oR0.b;
                                ER er10 = (ER) ug1.N;
                                String str29 = er10.a;
                                String str30 = er10.b;
                                c3068bR02.Q = c6323oR0;
                                c3068bR02.R = er2;
                                c3068bR02.S = mr2;
                                c3068bR02.T = nr2;
                                c3068bR02.U = ug1;
                                c3068bR02.V = i3;
                                c3068bR02.Z = z2;
                                c3068bR02.W = i5;
                                c3068bR02.X = i4;
                                c3068bR02.Y = i4;
                                c3068bR02.c0 = 1;
                                Object f = C9114zb2.f(c9114zb2, str29, str30, c3068bR02);
                                if (f == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                ER er11 = er2;
                                c6323oR02 = c6323oR0;
                                int i32 = i4;
                                int i33 = i3;
                                int i34 = i5;
                                mr3 = mr2;
                                c5615lb2 = (C5615lb2) f;
                                i7 = i34;
                                i8 = i33;
                                i6 = i32;
                                er3 = er11;
                                i4 = i32;
                                nr2 = nr2;
                                c3068bR03 = c3068bR02;
                                ug12 = ug1;
                                if (c5615lb2.a()) {
                                }
                            } else {
                                C9114zb2 c9114zb22 = c6323oR0.b;
                                ER er12 = (ER) ug1.N;
                                String str31 = er12.a;
                                String str32 = er12.b;
                                c3068bR02.Q = c6323oR0;
                                c3068bR02.R = er2;
                                c3068bR02.S = mr2;
                                c3068bR02.T = nr2;
                                c3068bR02.U = ug1;
                                c3068bR02.V = i3;
                                c3068bR02.Z = z2;
                                c3068bR02.W = i5;
                                c3068bR02.X = i4;
                                c3068bR02.Y = i4;
                                c3068bR02.c0 = 2;
                                Object r = C9114zb2.r(c9114zb22, str31, str32, c3068bR02);
                                if (r == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                i22 = i3;
                                z4 = z2;
                                c6323oR05 = c6323oR0;
                                i6 = i4;
                                mr4 = mr2;
                                obj = r;
                                C3068bR0 c3068bR07 = c3068bR02;
                                er8 = er2;
                                ug15 = ug1;
                                c3068bR0 = c3068bR07;
                                c5615lb2 = (C5615lb2) obj;
                                i7 = i5;
                                mr3 = mr4;
                                z2 = z4;
                                C3068bR0 c3068bR052 = c3068bR0;
                                ug12 = ug15;
                                er3 = er8;
                                c3068bR03 = c3068bR052;
                                int i232 = i22;
                                c6323oR02 = c6323oR05;
                                i8 = i232;
                                if (c5615lb2.a()) {
                                }
                            }
                        }
                    }
                    c6323oR03 = c6323oR02;
                    nr3 = nr2;
                    str = "): ";
                    if (pr instanceof PR) {
                    }
                    File file2 = W5.a;
                    W5.c("  MARKETING unreadable reply (attempt " + (i12 + 1) + str + c6323oR04.o);
                    String str282 = c6323oR04.o;
                    C6909qm2 c6909qm22 = C6909qm2.a;
                    c = C6909qm2.c("contentRepair", new C1727Qp1("reason", str282));
                    if (c == null) {
                    }
                    if (er6 != null) {
                    }
                }
            }
        }
        c3068bR0 = new C3068bR0(this, cs);
        Object obj9 = c3068bR0.a0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i2 = c3068bR0.c0;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(1:22))(2:38|(1:40)(2:41|(1:43)(1:44)))|23|(1:25)(4:26|(3:29|(8:31|32|(1:34)|12|13|(0)|16|17)(1:35)|27)|36|37)))|47|6|7|(0)(0)|23|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x002b, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0083, code lost:
    
        r10 = new defpackage.RK1(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, CS cs) {
        C3318cR0 c3318cR0;
        int i;
        C6323oR0 c6323oR0;
        NL nl;
        C8072vR0 c8072vR0;
        if (cs instanceof C3318cR0) {
            c3318cR0 = (C3318cR0) cs;
            int i2 = c3318cR0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3318cR0.U = i2 - Integer.MIN_VALUE;
                Object obj = c3318cR0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3318cR0.U;
                if (i != 0) {
                    LX2.c(obj);
                    NL nl2 = this.m;
                    if (nl2 == null) {
                        return null;
                    }
                    C3569dR0 c3569dR0 = new C3569dR0(nl2, null);
                    c3318cR0.Q = this;
                    c3318cR0.R = nl2;
                    c3318cR0.U = 1;
                    Object e = AbstractC6067nP2.e(j, c3569dR0, c3318cR0);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6323oR0 = this;
                    obj = e;
                    nl = nl2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        Object rk1 = (C8072vR0) obj;
                        return (C8072vR0) (rk1 instanceof RK1 ? null : rk1);
                    }
                    nl = c3318cR0.R;
                    c6323oR0 = c3318cR0.Q;
                    LX2.c(obj);
                }
                c8072vR0 = (C8072vR0) obj;
                if (c8072vR0 == null) {
                    return c8072vR0;
                }
                AtomicReference atomicReference = c6323oR0.n;
                EnumC2817aR0 enumC2817aR0 = EnumC2817aR0.N;
                EnumC2817aR0 enumC2817aR02 = EnumC2817aR0.P;
                while (!atomicReference.compareAndSet(enumC2817aR0, enumC2817aR02)) {
                    if (atomicReference.get() != enumC2817aR0) {
                        c3318cR0.Q = null;
                        c3318cR0.R = null;
                        c3318cR0.U = 2;
                        obj = nl.x(c3318cR0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        Object rk12 = (C8072vR0) obj;
                        return (C8072vR0) (rk12 instanceof RK1 ? null : rk12);
                    }
                }
                return null;
            }
        }
        c3318cR0 = new C3318cR0(this, cs);
        Object obj2 = c3318cR0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3318cR0.U;
        if (i != 0) {
        }
        c8072vR0 = (C8072vR0) obj2;
        if (c8072vR0 == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x03b9, code lost:
    
        defpackage.TK.s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03bd, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x0406 -> B:11:0x0411). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(C6823qR0 c6823qR0, C8683xt c8683xt, String str, CS cs) {
        C3819eR0 c3819eR0;
        int i;
        String str2;
        C6823qR0 c6823qR02;
        C6323oR0 c6323oR0;
        Iterator it;
        String str3;
        long j;
        ArrayList arrayList;
        int i2;
        C3819eR0 c3819eR02;
        ArrayList arrayList2;
        C8683xt c8683xt2;
        String str4;
        String str5;
        String str6;
        C8683xt c8683xt3;
        String str7;
        ArrayList arrayList3;
        int i3;
        long j2;
        C5438ku c5438ku;
        String str8;
        Iterator it2;
        C6823qR0 c6823qR03;
        C6323oR0 c6323oR02;
        PR pr;
        Iterator it3;
        List list;
        C3988f62 c3988f62;
        C3819eR0 c3819eR03;
        C7571tR r;
        Object obj;
        String str9;
        String str10;
        C6823qR0 c6823qR04;
        String g;
        if (cs instanceof C3819eR0) {
            c3819eR0 = (C3819eR0) cs;
            int i4 = c3819eR0.f0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3819eR0.f0 = i4 - Integer.MIN_VALUE;
                Object obj2 = c3819eR0.d0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3819eR0.f0;
                String str11 = ": ";
                String str12 = "";
                if (i != 0) {
                    str2 = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
                    LX2.c(obj2);
                    c6823qR02 = c6823qR0;
                    int l = BU2.l(c6823qR02.f, 1, 31);
                    ArrayList arrayList4 = new ArrayList();
                    int i5 = 1;
                    int i6 = 0;
                    while (i5 <= l) {
                        int min = Math.min(7, (l - i5) + 1);
                        arrayList4.add(new C5438ku(i6, i5, min));
                        i5 += min;
                        i6++;
                    }
                    Iterator it4 = arrayList4.iterator();
                    int i7 = 0;
                    while (it4.hasNext()) {
                        i7 += ((C5438ku) it4.next()).c;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
                    calendar.setTimeInMillis(currentTimeMillis);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    calendar.add(6, 1);
                    long timeInMillis = calendar.getTimeInMillis();
                    ArrayList arrayList5 = new ArrayList();
                    c6323oR0 = this;
                    it = arrayList4.iterator();
                    str3 = "";
                    j = timeInMillis;
                    arrayList = arrayList4;
                    i2 = i7;
                    c3819eR02 = c3819eR0;
                    arrayList2 = arrayList5;
                    c8683xt2 = c8683xt;
                    str4 = str;
                    if (it.hasNext()) {
                    }
                } else if (i == 1) {
                    long j3 = c3819eR0.c0;
                    int i8 = c3819eR0.b0;
                    c5438ku = c3819eR0.Y;
                    Iterator it5 = c3819eR0.X;
                    String str13 = c3819eR0.W;
                    ArrayList arrayList6 = c3819eR0.V;
                    ?? r12 = c3819eR0.U;
                    str7 = c3819eR0.T;
                    c8683xt3 = c3819eR0.S;
                    C6823qR0 c6823qR05 = c3819eR0.R;
                    c6323oR02 = c3819eR0.Q;
                    LX2.c(obj2);
                    str6 = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
                    str5 = ": ";
                    str8 = str13;
                    c6823qR03 = c6823qR05;
                    it2 = it5;
                    j2 = j3;
                    arrayList2 = arrayList6;
                    i3 = i8;
                    arrayList3 = r12;
                    pr = (PR) obj2;
                    if (pr != null) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j4 = c3819eR0.c0;
                    int i9 = c3819eR0.b0;
                    ArrayList arrayList7 = c3819eR0.a0;
                    ArrayList arrayList8 = c3819eR0.Z;
                    C5438ku c5438ku2 = c3819eR0.Y;
                    Iterator it6 = c3819eR0.X;
                    String str14 = c3819eR0.W;
                    arrayList2 = c3819eR0.V;
                    ?? r2 = c3819eR0.U;
                    String str15 = c3819eR0.T;
                    C8683xt c8683xt4 = c3819eR0.S;
                    C6823qR0 c6823qR06 = c3819eR0.R;
                    C6323oR0 c6323oR03 = c3819eR0.Q;
                    LX2.c(obj2);
                    str6 = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
                    str5 = ": ";
                    ArrayList arrayList9 = arrayList7;
                    ArrayList arrayList10 = arrayList8;
                    String str16 = str14;
                    c6823qR03 = c6823qR06;
                    ArrayList arrayList11 = r2;
                    str7 = str15;
                    Iterator it7 = it6;
                    String str17 = "";
                    c3819eR02 = c3819eR0;
                    C6323oR0 c6323oR04 = c6323oR03;
                    EnumC7579tT enumC7579tT2 = enumC7579tT;
                    C8683xt c8683xt5 = c8683xt4;
                    i2 = i9;
                    j = j4;
                    YK.w((Iterable) obj2, arrayList9);
                    EnumC7579tT enumC7579tT3 = enumC7579tT2;
                    String str18 = str5;
                    c6323oR04.e.c(str7, AbstractC6454oy.e(c5438ku2.a + 1, arrayList10.size(), "Hafta ", str18, " din plan hue"));
                    c8683xt2 = c8683xt5;
                    str11 = str18;
                    c6823qR02 = c6823qR03;
                    arrayList = arrayList11;
                    str4 = str7;
                    it = it7;
                    c6323oR0 = c6323oR04;
                    str12 = str17;
                    str3 = str16;
                    str2 = str6;
                    enumC7579tT = enumC7579tT3;
                    if (it.hasNext()) {
                        str6 = str2;
                        C5438ku c5438ku3 = (C5438ku) it.next();
                        str5 = str11;
                        AbstractC3599dY2.d(c3819eR02.O);
                        EnumC7579tT enumC7579tT4 = enumC7579tT;
                        long j5 = j;
                        int i10 = i2;
                        Iterator it8 = it;
                        c6323oR0.i.l(AbstractC6454oy.e(c5438ku3.a + 1, arrayList.size(), "Calendar: hafta ", "/", " plan kar rahi hoon…"));
                        int i11 = c5438ku3.a;
                        int i12 = c5438ku3.c;
                        ArrayList arrayList12 = new ArrayList(UK.t(arrayList2, 10));
                        Iterator it9 = arrayList2.iterator();
                        while (it9.hasNext()) {
                            arrayList12.add(((C7571tR) it9.next()).b());
                        }
                        ER u = UG.u(c6823qR02, c8683xt2, i11, i12, arrayList12);
                        if (u == null) {
                            str3 = "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.";
                            i2 = i10;
                            str9 = str12;
                            str10 = str5;
                            if (arrayList2.isEmpty()) {
                                return h(c6823qR02, AbstractC2396Xa2.p(str3) ? str6 : str3);
                            }
                            String a = c6823qR02.a();
                            TimeZone timeZone = TimeZone.getDefault();
                            StringBuilder sb = new StringBuilder("# ");
                            sb.append(N03.c(a));
                            sb.append('\n');
                            ArrayList arrayList13 = new ArrayList();
                            for (Object obj3 : arrayList2) {
                                if (((C7571tR) obj3).o > 0) {
                                    arrayList13.add(obj3);
                                }
                            }
                            List k0 = SK.k0(arrayList13, new C6108na(25));
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE d MMM", Locale.ENGLISH);
                            simpleDateFormat.setTimeZone(timeZone);
                            C7571tR c7571tR = (C7571tR) SK.M(k0);
                            long j6 = c7571tR != null ? c7571tR.o : 0L;
                            Iterator it10 = k0.iterator();
                            int i13 = -1;
                            while (true) {
                                c6823qR04 = c6823qR02;
                                if (!it10.hasNext()) {
                                    break;
                                }
                                C7571tR c7571tR2 = (C7571tR) it10.next();
                                int i14 = i2;
                                int i15 = (int) ((c7571tR2.o - j6) / 604800000);
                                if (i15 != i13) {
                                    sb.append("## Week ");
                                    sb.append(i15 + 1);
                                    sb.append('\n');
                                    i13 = i15;
                                }
                                sb.append("- ");
                                sb.append(simpleDateFormat.format(new Date(c7571tR2.o)));
                                sb.append(str10);
                                sb.append(c7571tR2.d.O);
                                sb.append(' ');
                                sb.append(c7571tR2.c.O.toLowerCase(Locale.ROOT));
                                String str19 = c7571tR2.m;
                                if (!AbstractC2396Xa2.p(str19)) {
                                    sb.append(" (");
                                    sb.append(N03.c(str19));
                                    sb.append(')');
                                }
                                sb.append(" - ");
                                sb.append(N03.c(c7571tR2.b()));
                                sb.append(" [");
                                sb.append(c7571tR2.n.O);
                                sb.append("]\n");
                                c6823qR02 = c6823qR04;
                                i2 = i14;
                            }
                            int i16 = i2;
                            ArrayList arrayList14 = new ArrayList();
                            for (Object obj4 : arrayList2) {
                                if (((C7571tR) obj4).o <= 0) {
                                    arrayList14.add(obj4);
                                }
                            }
                            if (!arrayList14.isEmpty()) {
                                sb.append("## Unplanned\n");
                                Iterator it11 = arrayList14.iterator();
                                while (it11.hasNext()) {
                                    C7571tR c7571tR3 = (C7571tR) it11.next();
                                    sb.append("- ");
                                    sb.append(c7571tR3.d.O);
                                    sb.append(' ');
                                    sb.append(c7571tR3.c.O.toLowerCase(Locale.ROOT));
                                    sb.append(" - ");
                                    sb.append(N03.c(c7571tR3.b()));
                                    sb.append(" [");
                                    sb.append(c7571tR3.n.O);
                                    sb.append("]\n");
                                }
                            }
                            sb.append("---\n## Note\n- Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.\n");
                            String sb2 = sb.toString();
                            boolean z = arrayList2.size() >= i16;
                            if (z) {
                                g = i16 + " din ka content calendar ban gaya - " + arrayList2.size() + " items Calendar tab me hain, abhi sirf idea aur hook hain. Jis din ka poora content chahiye wo bolo, likh dungi. Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.";
                            } else {
                                g = AbstractC6454oy.g(AbstractC5894mj.p(i16, arrayList2.size(), "Calendar adhoora bana: ", " me se ", " din plan hue, baaki pe model ne saath nahi diya"), AbstractC2396Xa2.p(str3) ? str9 : AbstractC1815Rl1.g(" (", str3, ")"), ". Jo bane hain wo Calendar tab me save hain - baaki ke liye dobara bol do.");
                            }
                            String str20 = g;
                            boolean z2 = !z;
                            ArrayList arrayList15 = new ArrayList(UK.t(arrayList2, 10));
                            Iterator it12 = arrayList2.iterator();
                            while (it12.hasNext()) {
                                arrayList15.add(new Long(((C7571tR) it12.next()).a));
                            }
                            return new C8072vR0(c6823qR04, true, z2, str20, sb2, arrayList15, false);
                        }
                        MR mr = new MR(null, c6823qR02.c, str12);
                        NR nr = NR.O;
                        int i17 = c5438ku3.c;
                        c3819eR02.Q = c6323oR0;
                        c3819eR02.R = c6823qR02;
                        c3819eR02.S = c8683xt2;
                        c3819eR02.T = str4;
                        c3819eR02.U = arrayList;
                        c3819eR02.V = arrayList2;
                        c3819eR02.W = str3;
                        c3819eR02.X = it8;
                        c3819eR02.Y = c5438ku3;
                        c3819eR02.Z = null;
                        c3819eR02.a0 = null;
                        c3819eR02.b0 = i10;
                        c3819eR02.c0 = j5;
                        C6823qR0 c6823qR07 = c6823qR02;
                        c3819eR02.f0 = 1;
                        obj2 = c(c6323oR0, u, mr, nr, i17, false, c3819eR02, 16);
                        enumC7579tT = enumC7579tT4;
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str8 = str3;
                        c8683xt3 = c8683xt2;
                        c3819eR0 = c3819eR02;
                        it2 = it8;
                        C6323oR0 c6323oR05 = c6323oR0;
                        str7 = str4;
                        c6323oR02 = c6323oR05;
                        ArrayList arrayList16 = arrayList;
                        c5438ku = c5438ku3;
                        c6823qR03 = c6823qR07;
                        arrayList3 = arrayList16;
                        i3 = i10;
                        j2 = j5;
                        pr = (PR) obj2;
                        if (pr != null) {
                            String str21 = c6323oR02.o;
                            str3 = AbstractC2396Xa2.p(str21) ? str6 : str21;
                            c6823qR02 = c6823qR03;
                            i2 = i3;
                            str9 = str12;
                            str10 = str5;
                            if (arrayList2.isEmpty()) {
                            }
                        } else {
                            str17 = str12;
                            List l0 = SK.l0(pr.b, c5438ku.c);
                            EnumC7579tT enumC7579tT5 = enumC7579tT;
                            int i18 = i3;
                            ArrayList arrayList17 = new ArrayList(UK.t(l0, 10));
                            for (Iterator it13 = l0.iterator(); it13.hasNext(); it13 = it13) {
                                arrayList17.add(new Integer(((OR) it13.next()).d));
                            }
                            int i19 = c5438ku.b;
                            C9204zy0 v = BU2.v(i19, c5438ku.c + i19);
                            HashSet hashSet = new HashSet();
                            C5438ku c5438ku4 = c5438ku;
                            int size = arrayList17.size();
                            Iterator it14 = it2;
                            int[] iArr = new int[size];
                            String str22 = str8;
                            for (int i20 = 0; i20 < size; i20++) {
                                iArr[i20] = 0;
                            }
                            Iterator it15 = arrayList17.iterator();
                            int i21 = 0;
                            ArrayList arrayList18 = arrayList3;
                            while (it15.hasNext()) {
                                int i22 = i21 + 1;
                                Iterator it16 = it15;
                                int intValue = ((Number) it15.next()).intValue();
                                ArrayList arrayList19 = arrayList2;
                                int i23 = v.N;
                                ArrayList arrayList20 = arrayList18;
                                if (intValue <= v.O && i23 <= intValue && hashSet.add(Integer.valueOf(intValue))) {
                                    iArr[i21] = intValue;
                                }
                                it15 = it16;
                                i21 = i22;
                                arrayList2 = arrayList19;
                                arrayList18 = arrayList20;
                            }
                            ArrayList arrayList21 = arrayList2;
                            ArrayList arrayList22 = arrayList18;
                            int size2 = arrayList17.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                if (iArr[i24] == 0) {
                                    C8954yy0 it17 = v.iterator();
                                    while (true) {
                                        if (!it17.P) {
                                            obj = null;
                                            break;
                                        }
                                        obj = it17.next();
                                        if (!hashSet.contains(Integer.valueOf(((Number) obj).intValue()))) {
                                            break;
                                        }
                                    }
                                    Integer num = (Integer) obj;
                                    if (num == null) {
                                        break;
                                    }
                                    int intValue2 = num.intValue();
                                    hashSet.add(num);
                                    iArr[i24] = intValue2;
                                }
                            }
                            List J = AbstractC6140ni.J(iArr);
                            ArrayList arrayList23 = new ArrayList();
                            Iterator it18 = l0.iterator();
                            int i25 = 0;
                            while (it18.hasNext()) {
                                Object next = it18.next();
                                int i26 = i25 + 1;
                                if (i25 < 0) {
                                    break;
                                }
                                OR or = (OR) next;
                                int intValue3 = ((Number) J.get(i25)).intValue();
                                if (intValue3 == 0) {
                                    it3 = it18;
                                    c3819eR03 = c3819eR0;
                                    list = J;
                                    r = null;
                                } else {
                                    long j7 = c8683xt3 != null ? c8683xt3.a : 0L;
                                    int ordinal = or.a.ordinal();
                                    it3 = it18;
                                    if (ordinal == 1) {
                                        list = J;
                                        c3988f62 = new C3988f62(19, 0);
                                    } else if (ordinal == 2) {
                                        list = J;
                                        c3988f62 = new C3988f62(12, 30);
                                    } else if (ordinal == 3) {
                                        list = J;
                                        c3988f62 = new C3988f62(9, 30);
                                    } else if (ordinal != 5) {
                                        list = J;
                                        c3988f62 = new C3988f62(18, 0);
                                    } else {
                                        list = J;
                                        c3988f62 = new C3988f62(10, 30);
                                    }
                                    Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
                                    calendar2.setTimeInMillis(j2);
                                    int i27 = intValue3 - 1;
                                    if (i27 < 0) {
                                        i27 = 0;
                                    }
                                    calendar2.add(6, i27);
                                    calendar2.set(11, c3988f62.a);
                                    calendar2.set(12, c3988f62.b);
                                    calendar2.set(13, 0);
                                    calendar2.set(14, 0);
                                    c3819eR03 = c3819eR0;
                                    long timeInMillis2 = calendar2.getTimeInMillis();
                                    c6323oR02.getClass();
                                    r = r(or, j7, timeInMillis2);
                                }
                                if (r != null) {
                                    arrayList23.add(r);
                                }
                                it18 = it3;
                                J = list;
                                i25 = i26;
                                c3819eR0 = c3819eR03;
                            }
                            C3572dS c3572dS = c6323oR02.d;
                            c3819eR0.Q = c6323oR02;
                            c3819eR0.R = c6823qR03;
                            c3819eR0.S = c8683xt3;
                            c3819eR0.T = str7;
                            arrayList11 = arrayList22;
                            c3819eR0.U = arrayList11;
                            c3819eR0.V = arrayList21;
                            c3819eR0.W = str22;
                            c3819eR0.X = it14;
                            c5438ku2 = c5438ku4;
                            c3819eR0.Y = c5438ku2;
                            c3819eR0.Z = arrayList23;
                            c3819eR0.a0 = arrayList21;
                            c3819eR0.b0 = i18;
                            c3819eR0.c0 = j2;
                            c3819eR0.f0 = 2;
                            c3572dS.getClass();
                            C6323oR0 c6323oR06 = c6323oR02;
                            str16 = str22;
                            obj2 = KX2.h(AbstractC7349sY.b, new VR(arrayList23, c3572dS, null), c3819eR0);
                            enumC7579tT2 = enumC7579tT5;
                            if (obj2 == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            c6323oR04 = c6323oR06;
                            arrayList10 = arrayList23;
                            c3819eR02 = c3819eR0;
                            c8683xt5 = c8683xt3;
                            it7 = it14;
                            arrayList9 = arrayList21;
                            j = j2;
                            i2 = i18;
                            arrayList2 = arrayList9;
                            YK.w((Iterable) obj2, arrayList9);
                            EnumC7579tT enumC7579tT32 = enumC7579tT2;
                            String str182 = str5;
                            c6323oR04.e.c(str7, AbstractC6454oy.e(c5438ku2.a + 1, arrayList10.size(), "Hafta ", str182, " din plan hue"));
                            c8683xt2 = c8683xt5;
                            str11 = str182;
                            c6823qR02 = c6823qR03;
                            arrayList = arrayList11;
                            str4 = str7;
                            it = it7;
                            c6323oR0 = c6323oR04;
                            str12 = str17;
                            str3 = str16;
                            str2 = str6;
                            enumC7579tT = enumC7579tT32;
                            if (it.hasNext()) {
                                str6 = str2;
                                str10 = str11;
                                str9 = str12;
                                if (arrayList2.isEmpty()) {
                                }
                            }
                        }
                    }
                }
            }
        }
        c3819eR0 = new C3819eR0(this, cs);
        Object obj22 = c3819eR0.d0;
        EnumC7579tT enumC7579tT6 = EnumC7579tT.N;
        i = c3819eR0.f0;
        String str112 = ": ";
        String str122 = "";
        if (i != 0) {
        }
    }

    public final synchronized void f() {
        try {
            F82 f82 = this.k;
            if (f82 != null) {
                f82.g(null);
            }
            this.k = null;
            String str = this.l;
            if (str != null) {
                this.e.d(str, "cancelled", "User ne cancel kiya.");
            }
            this.l = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(C6823qR0 c6823qR0, C8683xt c8683xt, CS cs) {
        C4070fR0 c4070fR0;
        int i;
        C8683xt c8683xt2;
        C6323oR0 c6323oR0;
        C7571tR c7571tR;
        C6823qR0 c6823qR02;
        C7571tR c7571tR2;
        PR pr;
        C7571tR c7571tR3;
        C6823qR0 c6823qR03;
        C6323oR0 c6323oR02;
        C6823qR0 c6823qR04 = c6823qR0;
        if (cs instanceof C4070fR0) {
            c4070fR0 = (C4070fR0) cs;
            int i2 = c4070fR0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4070fR0.V = i2 - Integer.MIN_VALUE;
                Object obj = c4070fR0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4070fR0.V;
                if (i != 0) {
                    LX2.c(obj);
                    C3572dS c3572dS = this.d;
                    long j = c6823qR04.i;
                    c4070fR0.Q = this;
                    c4070fR0.R = c6823qR04;
                    c8683xt2 = c8683xt;
                    c4070fR0.S = c8683xt2;
                    c4070fR0.V = 1;
                    c3572dS.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C2820aS(c3572dS, j, null), c4070fR0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6323oR0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c7571tR3 = (C7571tR) c4070fR0.S;
                            C6823qR0 c6823qR05 = c4070fR0.R;
                            c6323oR02 = c4070fR0.Q;
                            LX2.c(obj);
                            c6823qR03 = c6823qR05;
                            c6323oR02.getClass();
                            return new C8072vR0(c6823qR03, true, false, q(c7571tR3), N03.e(c7571tR3.b(), Collections.singletonList(c7571tR3)), Collections.singletonList(new Long(c7571tR3.a)), false);
                        }
                        c7571tR2 = (C7571tR) c4070fR0.S;
                        c6823qR02 = c4070fR0.R;
                        C6323oR0 c6323oR03 = c4070fR0.Q;
                        LX2.c(obj);
                        c6323oR0 = c6323oR03;
                        pr = (PR) obj;
                        if (pr != null) {
                            String str = c6323oR0.o;
                            if (AbstractC2396Xa2.p(str)) {
                                str = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
                            }
                            return h(c6823qR02, str);
                        }
                        OR or = (OR) SK.K(pr.b);
                        String str2 = c7571tR2.e;
                        if (AbstractC2396Xa2.p(str2)) {
                            str2 = or.e;
                        }
                        String str3 = str2;
                        String str4 = or.f;
                        if (AbstractC2396Xa2.p(str4)) {
                            str4 = c7571tR2.f;
                        }
                        String str5 = str4;
                        String str6 = or.g;
                        List list = or.h;
                        String str7 = or.i;
                        String str8 = or.j;
                        List list2 = or.k;
                        List list3 = or.l;
                        C1779Rc1 c1779Rc1 = UR.P;
                        UR ur = c7571tR2.n;
                        c1779Rc1.getClass();
                        C7571tR a = C7571tR.a(c7571tR2, 0L, str3, str5, str6, list, str7, str8, list2, list3, (ur == UR.S || ur == UR.T) ? UR.R : ur, 0L, 0L, System.currentTimeMillis(), 0L, 0L, null, 970767);
                        if (!a.c()) {
                            String str9 = "Model ne " + c7571tR2.c.O + " ka poora content nahi diya - dobara try karo.";
                            c6323oR0.getClass();
                            return h(c6823qR02, str9);
                        }
                        C3572dS c3572dS2 = c6323oR0.d;
                        c4070fR0.Q = c6323oR0;
                        c4070fR0.R = c6823qR02;
                        c4070fR0.S = a;
                        c4070fR0.V = 3;
                        if (c3572dS2.h(a, c4070fR0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7571tR3 = a;
                        c6823qR03 = c6823qR02;
                        c6323oR02 = c6323oR0;
                        c6323oR02.getClass();
                        return new C8072vR0(c6823qR03, true, false, q(c7571tR3), N03.e(c7571tR3.b(), Collections.singletonList(c7571tR3)), Collections.singletonList(new Long(c7571tR3.a)), false);
                    }
                    C8683xt c8683xt3 = (C8683xt) c4070fR0.S;
                    C6823qR0 c6823qR06 = c4070fR0.R;
                    C6323oR0 c6323oR04 = c4070fR0.Q;
                    LX2.c(obj);
                    c6323oR0 = c6323oR04;
                    c8683xt2 = c8683xt3;
                    c6823qR04 = c6823qR06;
                }
                c7571tR = (C7571tR) obj;
                if (c7571tR != null) {
                    c6323oR0.getClass();
                    return h(c6823qR04, "Wo item ab list me nahi hai.");
                }
                YK1.e("\"", AbstractC1564Pa2.p0(40, c7571tR.b()), "\" ka content likh rahi hoon…", c6323oR0.i);
                ER E = UG.E(c6823qR04, c8683xt2, c7571tR);
                if (E == null) {
                    return h(c6823qR04, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
                }
                MR mr = new MR(c7571tR.c, c7571tR.d, c7571tR.m);
                NR nr = NR.N;
                c4070fR0.Q = c6323oR0;
                c4070fR0.R = c6823qR04;
                c4070fR0.S = c7571tR;
                c4070fR0.V = 2;
                Object c = c(c6323oR0, E, mr, nr, 0, false, c4070fR0, 24);
                if (c == enumC7579tT) {
                    return enumC7579tT;
                }
                c6823qR02 = c6823qR04;
                c7571tR2 = c7571tR;
                obj = c;
                pr = (PR) obj;
                if (pr != null) {
                }
            }
        }
        c4070fR0 = new C4070fR0(this, cs);
        Object obj2 = c4070fR0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4070fR0.V;
        if (i != 0) {
        }
        c7571tR = (C7571tR) obj2;
        if (c7571tR != null) {
        }
    }

    public final boolean j() {
        F82 f82 = this.k;
        return f82 != null && f82.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090 A[LOOP:0: B:16:0x008a->B:18:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(C6823qR0 c6823qR0, C8683xt c8683xt, CS cs) {
        C4321gR0 c4321gR0;
        int i;
        String str;
        C6823qR0 c6823qR02;
        String str2;
        C5615lb2 c5615lb2;
        Object r;
        String str3;
        Iterator it;
        Iterator it2;
        H30 h30;
        C6823qR0 c6823qR03 = c6823qR0;
        if (cs instanceof C4321gR0) {
            c4321gR0 = (C4321gR0) cs;
            int i2 = c4321gR0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4321gR0.U = i2 - Integer.MIN_VALUE;
                Object obj = c4321gR0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4321gR0.U;
                if (i != 0) {
                    LX2.c(obj);
                    this.i.l("Numbers padh rahi hoon…");
                    str = c6823qR03.h;
                    ER E = UG.E(c6823qR03, c8683xt, null);
                    if (E == null) {
                        c6823qR02 = c6823qR03;
                        str2 = str;
                        c5615lb2 = null;
                        str3 = c5615lb2 != null ? c5615lb2.a : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        List S = AbstractC1564Pa2.S(str3);
                        ArrayList arrayList = new ArrayList(UK.t(S, 10));
                        it = S.iterator();
                        while (it.hasNext()) {
                            AbstractC8195vw.w((String) it.next(), arrayList);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            String str4 = (String) next;
                            if (str4.length() > 0 && !AbstractC2396Xa2.u(str4, "#", false) && !AbstractC2396Xa2.u(str4, "```", false)) {
                                arrayList2.add(next);
                            }
                        }
                        List l0 = SK.l0(arrayList2, 14);
                        h30 = H30.N;
                        if (c5615lb2 == null && c5615lb2.a() && !l0.isEmpty()) {
                            return new C8072vR0(c6823qR02, true, false, "Marketing numbers board pe hain. Numbers tumhare bataye hue data se hain (source aur dates ke saath); neeche 'AI reading' sirf andaaza hai ki kya badla aur kya check karna chahiye.", AbstractC2628Zg2.l(AbstractC1564Pa2.u0(str2).toString(), "\n---\n## AI reading (suggestion - measured nahi)\n", SK.R(l0, "\n", null, null, YG0.q0, 30), "\n"), h30, false);
                        }
                        return new C8072vR0(c6823qR02, true, true, "Numbers board pe hain (tumhare bataye hue data se). AI ka analysis nahi ban paaya - sirf measured numbers dikha rahi hoon.", str2, h30, false);
                    }
                    c4321gR0.Q = c6823qR03;
                    c4321gR0.R = str;
                    c4321gR0.U = 1;
                    r = C9114zb2.r(this.b, E.a, E.b, c4321gR0);
                    if (r == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str5 = c4321gR0.R;
                    C6823qR0 c6823qR04 = c4321gR0.Q;
                    LX2.c(obj);
                    str = str5;
                    c6823qR03 = c6823qR04;
                    r = obj;
                }
                c5615lb2 = (C5615lb2) r;
                c6823qR02 = c6823qR03;
                str2 = str;
                if (c5615lb2 != null) {
                }
                if (str3 == null) {
                }
                List S2 = AbstractC1564Pa2.S(str3);
                ArrayList arrayList3 = new ArrayList(UK.t(S2, 10));
                it = S2.iterator();
                while (it.hasNext()) {
                }
                ArrayList arrayList22 = new ArrayList();
                it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                }
                List l02 = SK.l0(arrayList22, 14);
                h30 = H30.N;
                if (c5615lb2 == null) {
                }
                return new C8072vR0(c6823qR02, true, true, "Numbers board pe hain (tumhare bataye hue data se). AI ka analysis nahi ban paaya - sirf measured numbers dikha rahi hoon.", str2, h30, false);
            }
        }
        c4321gR0 = new C4321gR0(this, cs);
        Object obj2 = c4321gR0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4321gR0.U;
        if (i != 0) {
        }
        c5615lb2 = (C5615lb2) r;
        c6823qR02 = c6823qR03;
        str2 = str;
        if (c5615lb2 != null) {
        }
        if (str3 == null) {
        }
        List S22 = AbstractC1564Pa2.S(str3);
        ArrayList arrayList32 = new ArrayList(UK.t(S22, 10));
        it = S22.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList222 = new ArrayList();
        it2 = arrayList32.iterator();
        while (it2.hasNext()) {
        }
        List l022 = SK.l0(arrayList222, 14);
        h30 = H30.N;
        if (c5615lb2 == null) {
        }
        return new C8072vR0(c6823qR02, true, true, "Numbers board pe hain (tumhare bataye hue data se). AI ka analysis nahi ban paaya - sirf measured numbers dikha rahi hoon.", str2, h30, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0273, code lost:
    
        r25 = r2;
        r26 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0277, code lost:
    
        if (r19 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0279, code lost:
    
        r0 = new defpackage.C8625xe1("no trigger node (webhook, schedule, form or an app trigger) - nothing would ever start it");
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0280, code lost:
    
        r27 = r4;
        r19 = r5;
        r29 = r6;
        r24 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x028a, code lost:
    
        r2 = r3.optJSONObject("connections");
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0290, code lost:
    
        if (r2 != null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0292, code lost:
    
        r0 = new defpackage.C8625xe1("no \"connections\" object");
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x029a, code lost:
    
        r8 = new java.util.HashSet();
        r12 = r2.keys();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02a3, code lost:
    
        r19 = r5;
        r24 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02af, code lost:
    
        if (r12.hasNext() == false) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02b1, code lost:
    
        r13 = r12.next();
        r28 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02bf, code lost:
    
        if (r10.contains(r13) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02d2, code lost:
    
        r27 = r4;
        r4 = r2.optJSONObject(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02d8, code lost:
    
        if (r4 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02da, code lost:
    
        r4 = r4.optJSONArray("main");
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02e0, code lost:
    
        if (r4 != null) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02eb, code lost:
    
        r9 = r4.length();
        r29 = r6;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02f2, code lost:
    
        if (r6 >= r9) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02f4, code lost:
    
        r30 = r9;
        r9 = r4.optJSONArray(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02fa, code lost:
    
        if (r9 != null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02fc, code lost:
    
        r32 = r1;
        r31 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0353, code lost:
    
        r6 = r6 + 1;
        r9 = r30;
        r4 = r31;
        r1 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0302, code lost:
    
        r31 = r4;
        r4 = r9.length();
        r32 = r1;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x030b, code lost:
    
        if (r1 >= r4) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x030d, code lost:
    
        r33 = r4;
        r4 = r9.optJSONObject(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0313, code lost:
    
        if (r4 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0315, code lost:
    
        r4 = r4.optString("node");
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x031b, code lost:
    
        if (r4 != null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x031d, code lost:
    
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x031f, code lost:
    
        r35 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0327, code lost:
    
        if (r4.length() != 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x033a, code lost:
    
        if (r10.contains(r4) != false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0349, code lost:
    
        r8.add(r4);
        r1 = r1 + 1;
        r4 = r33;
        r9 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x033c, code lost:
    
        r0 = new defpackage.C8625xe1(defpackage.AT0.i("\"", r13, "\" connects to \"", r4, "\", which is not a node"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0329, code lost:
    
        r0 = new defpackage.C8625xe1(defpackage.AbstractC1815Rl1.g("\"", r13, "\" has a connection with no target node"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x031a, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x035b, code lost:
    
        r5 = r19;
        r9 = r24;
        r4 = r27;
        r12 = r28;
        r6 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02e2, code lost:
    
        r5 = r19;
        r9 = r24;
        r4 = r27;
        r12 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02df, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02c1, code lost:
    
        r0 = new defpackage.C8625xe1(defpackage.AbstractC1815Rl1.g("connections mention \"", r13, "\", which is not a node"));
        r27 = r4;
        r29 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0367, code lost:
    
        r32 = r1;
        r27 = r4;
        r29 = r6;
        r1 = r0.length();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0372, code lost:
    
        if (r4 >= r1) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0374, code lost:
    
        r6 = r0.getJSONObject(r4);
        r10 = r6.getString("name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0384, code lost:
    
        if (defpackage.AbstractC0020Ae1.b(r6.getString("type")) != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x038a, code lost:
    
        if (r8.contains(r10) != false) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x039d, code lost:
    
        if (defpackage.AbstractC2396Xa2.m(r6.getString("type").toLowerCase(java.util.Locale.ROOT), ".stickynote", false) != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x039f, code lost:
    
        r0 = new defpackage.C8625xe1(defpackage.AbstractC1815Rl1.g("node \"", r10, "\" is not connected to anything - it would never run"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03ac, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03af, code lost:
    
        r1 = defpackage.AbstractC8195vw.k("name", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03b7, code lost:
    
        if (r1.length() != 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03b9, code lost:
    
        r1 = defpackage.AbstractC1564Pa2.p0(80, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03bf, code lost:
    
        r3.put("name", r1);
        r3.put("active", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03ce, code lost:
    
        if (r3.optJSONObject("settings") != null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03d0, code lost:
    
        r3.put("settings", new org.json.JSONObject());
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03d8, code lost:
    
        r3 = r3.toString(2);
        r7 = 0;
        r6 = defpackage.BU2.v(0, r0.length());
        r8 = new java.util.ArrayList(defpackage.UK.t(r6, 10));
        r6 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03f9, code lost:
    
        if (r6.P == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03fb, code lost:
    
        r8.add(r0.getJSONObject(r6.a()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0407, code lost:
    
        r0 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x040f, code lost:
    
        if (r0.hasNext() == false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0411, code lost:
    
        r6 = r0.next();
        r12 = defpackage.AbstractC0020Ae1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0422, code lost:
    
        if (defpackage.AbstractC0020Ae1.b(((org.json.JSONObject) r6).getString("type")) == false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0426, code lost:
    
        r6 = (org.json.JSONObject) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0428, code lost:
    
        if (r6 == null) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x042a, code lost:
    
        r0 = r6.getString("name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0430, code lost:
    
        if (r0 != null) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0432, code lost:
    
        r0 = new java.util.ArrayList(defpackage.UK.t(r8, 10));
        r2 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0443, code lost:
    
        if (r2.hasNext() == false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0445, code lost:
    
        r0.add(((org.json.JSONObject) r2.next()).getString("name"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x04cb, code lost:
    
        r0 = new defpackage.C8875ye1(r3, r1, r0, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0457, code lost:
    
        r6 = new java.util.LinkedHashSet();
        r8 = new defpackage.C3886ei(java.util.Collections.singletonList(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x046b, code lost:
    
        if ((!r8.isEmpty()) == false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0473, code lost:
    
        if (r6.size() >= 40) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0475, code lost:
    
        r0 = (java.lang.String) r8.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x047f, code lost:
    
        if (r6.add(r0) == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0481, code lost:
    
        r0 = r2.optJSONObject(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0485, code lost:
    
        if (r0 == null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0487, code lost:
    
        r0 = r0.optJSONArray("main");
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x048d, code lost:
    
        if (r0 != null) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0490, code lost:
    
        r11 = r0.length();
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0495, code lost:
    
        if (r13 >= r11) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0497, code lost:
    
        r12 = r0.optJSONArray(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x049b, code lost:
    
        if (r12 != null) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x04c3, code lost:
    
        r13 = r13 + 1;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x049f, code lost:
    
        r14 = r12.length();
        r15 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x04a4, code lost:
    
        if (r15 >= r14) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x04a6, code lost:
    
        r7 = r12.optJSONObject(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x04aa, code lost:
    
        if (r7 == null) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x04ac, code lost:
    
        r7 = r7.optString("node");
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x04b0, code lost:
    
        if (r7 == null) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x04b6, code lost:
    
        if (r7.length() <= 0) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x04b9, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x04ba, code lost:
    
        if (r7 == null) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x04bc, code lost:
    
        r8.h(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x04bf, code lost:
    
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x048c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04c6, code lost:
    
        r0 = defpackage.SK.q0(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x042f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0425, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r8v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x00ba -> B:29:0x00bc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(C6823qR0 c6823qR0, C8683xt c8683xt, CS cs) {
        C4572hR0 c4572hR0;
        int i;
        ER er;
        UG1 ug1;
        int i2;
        UG1 ug12;
        int i3;
        C6323oR0 c6323oR0;
        int i4;
        C4572hR0 c4572hR02;
        EnumC7579tT enumC7579tT;
        C6323oR0 c6323oR02;
        C6823qR0 c6823qR02;
        int i5;
        int i6;
        UG1 ug13;
        UG1 ug14;
        ER er2;
        AbstractC9125ze1 c8625xe1;
        UG1 ug15;
        C6323oR0 c6323oR03;
        C6823qR0 c6823qR03;
        C6823qR0 c6823qR04 = c6823qR0;
        int i7 = 1;
        if (cs instanceof C4572hR0) {
            c4572hR0 = (C4572hR0) cs;
            int i8 = c4572hR0.a0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c4572hR0.a0 = i8 - Integer.MIN_VALUE;
                Object obj = c4572hR0.Y;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c4572hR0.a0;
                boolean z = false;
                ?? r8 = 0;
                String str = "";
                if (i != 0) {
                    LX2.c(obj);
                    this.i.l("n8n workflow bana rahi hoon…");
                    ER E = UG.E(c6823qR04, c8683xt, null);
                    if (E == null) {
                        return h(c6823qR04, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
                    }
                    ?? obj2 = new Object();
                    obj2.N = E;
                    ?? obj3 = new Object();
                    obj3.N = "";
                    er = E;
                    ug1 = obj2;
                    i2 = 0;
                    ug12 = obj3;
                    i3 = 2;
                    c6323oR0 = this;
                    if (i2 < i3) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c8625xe1 = (AbstractC9125ze1) c4572hR0.S;
                        C6823qR0 c6823qR05 = c4572hR0.R;
                        c6323oR03 = c4572hR0.Q;
                        LX2.c(obj);
                        c6823qR03 = c6823qR05;
                        if (((Boolean) obj).booleanValue()) {
                            c6323oR03.getClass();
                            return h(c6823qR03, "Workflow ban gaya tha par file save nahi ho payi - storage check karke dobara bolo.");
                        }
                        StringBuilder sb = new StringBuilder();
                        C8875ye1 c8875ye1 = (C8875ye1) c8625xe1;
                        AbstractC1815Rl1.k("# n8n workflow: ", c8875ye1.b, "\n## Steps\n", sb);
                        List list = c8875ye1.c;
                        int i9 = 0;
                        for (Object obj4 : list) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                TK.s();
                                throw null;
                            }
                            sb.append(AbstractC8195vw.i("- ", i10, ". ", (String) obj4, "\n"));
                            i9 = i10;
                        }
                        sb.append("## Import kaise karein\n");
                        c6323oR03.getClass();
                        String str2 = c8875ye1.b;
                        sb.append("- Maya -> Documents me \"" + i(str2) + ".json\" hai - share karke computer pe lo\n");
                        sb.append("- n8n me: Workflows -> Import from File\n- Har node kholo aur apne credentials connect karo (Sheets, Gmail, WhatsApp...) - maine koi key nahi daali\n- Pehle 'Test workflow' chalao, phir Active karo (import OFF hoga)\n---\n## Note\n- Structure check ho chuka hai (trigger, unique names, connections). Node ke andar ki settings n8n me khol ke confirm karna - wo main verify nahi kar sakti.\n");
                        return new C8072vR0(c6823qR03, true, false, AbstractC6454oy.g(AbstractC5894mj.q("n8n workflow ban gaya: \"", list.size(), str2, "\" - ", " steps: "), AbstractC1564Pa2.p0(300, SK.R(c8875ye1.c, " -> ", null, null, null, 62)), ". JSON file Documents me save hai, n8n me 'Import from File' se daalo. Credentials tumhe connect karne honge, aur node settings ek baar khol ke dekh lena - structure maine check kiya hai, andar ki settings nahi."), sb.toString(), H30.N, false);
                    }
                    int i11 = c4572hR0.X;
                    int i12 = c4572hR0.W;
                    i3 = c4572hR0.V;
                    ug12 = c4572hR0.U;
                    ug1 = c4572hR0.T;
                    er = (ER) c4572hR0.S;
                    C6823qR0 c6823qR06 = c4572hR0.R;
                    C6323oR0 c6323oR04 = c4572hR0.Q;
                    LX2.c(obj);
                    Object f = obj;
                    i2 = i11;
                    int i13 = i12;
                    c6323oR0 = c6323oR04;
                    C5615lb2 c5615lb2 = (C5615lb2) f;
                    if (c5615lb2.a()) {
                        c6323oR0.getClass();
                        return h(c6823qR06, s(c5615lb2));
                    }
                    Map map = AbstractC0020Ae1.a;
                    String str3 = c5615lb2.a;
                    if (str3 == null) {
                        str3 = str;
                    }
                    String str4 = c6823qR06.b;
                    if (AbstractC2396Xa2.p(str4)) {
                        str4 = "Maya workflow";
                    }
                    int K = AbstractC1564Pa2.K(str3, '{', r8, r8, 6);
                    String str5 = str;
                    int P = AbstractC1564Pa2.P(str3, '}', r8, 6);
                    String substring = (K < 0 || P <= K) ? null : str3.substring(K, P + 1);
                    if (substring == null) {
                        c8625xe1 = new C8625xe1("no JSON object in the reply");
                    } else {
                        try {
                        } catch (Exception e) {
                            i4 = i2;
                            c4572hR02 = c4572hR0;
                            enumC7579tT = enumC7579tT2;
                            c6323oR02 = c6323oR0;
                            c6823qR02 = c6823qR06;
                            i5 = i13;
                            i6 = i3;
                            ug13 = ug12;
                            ug14 = ug1;
                            er2 = er;
                            String message = e.getMessage();
                            c8625xe1 = new C8625xe1(AbstractC1815Rl1.g("not valid JSON (", message != null ? AbstractC1564Pa2.p0(80, message) : null, ")"));
                        }
                        JSONObject jSONObject = new JSONObject(substring);
                        JSONArray optJSONArray = jSONObject.optJSONArray("nodes");
                        if (optJSONArray == null) {
                            c8625xe1 = new C8625xe1("no \"nodes\" array");
                        } else if (optJSONArray.length() < 2) {
                            c8625xe1 = new C8625xe1("a workflow needs a trigger and at least one more node");
                        } else if (optJSONArray.length() > 40) {
                            c8625xe1 = new C8625xe1("more than 40 nodes");
                        } else {
                            ArrayList arrayList = new ArrayList();
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            int length = optJSONArray.length();
                            i5 = i13;
                            i6 = i3;
                            int i14 = 0;
                            boolean z2 = false;
                            while (true) {
                                ug14 = ug1;
                                er2 = er;
                                if (i14 >= length) {
                                    break;
                                }
                                int i15 = length;
                                JSONObject optJSONObject = optJSONArray.optJSONObject(i14);
                                i4 = i2;
                                if (optJSONObject == null) {
                                    c8625xe1 = new C8625xe1(AbstractC5894mj.i("node ", i14 + 1, " is not an object"));
                                    break;
                                }
                                String k = AbstractC8195vw.k("name", optJSONObject);
                                String k2 = AbstractC8195vw.k("type", optJSONObject);
                                if (k.length() == 0) {
                                    c8625xe1 = new C8625xe1(AbstractC5894mj.i("node ", i14 + 1, " has no name"));
                                    break;
                                }
                                if (k2.length() == 0) {
                                    c8625xe1 = new C8625xe1(AbstractC1815Rl1.g("node \"", k, "\" has no type"));
                                    break;
                                }
                                if (!linkedHashSet.add(k)) {
                                    c8625xe1 = new C8625xe1(AbstractC1815Rl1.g("two nodes are both called \"", k, "\" - n8n wires nodes by name"));
                                    break;
                                }
                                if (AbstractC0020Ae1.b(k2)) {
                                    z2 = true;
                                }
                                if (optJSONObject.optJSONObject("parameters") == null) {
                                    optJSONObject.put("parameters", new JSONObject());
                                    arrayList.add(k.concat(": parameters"));
                                }
                                if (!optJSONObject.has("typeVersion")) {
                                    optJSONObject.put("typeVersion", 1);
                                    arrayList.add(k.concat(": typeVersion"));
                                }
                                if (AbstractC2396Xa2.p(optJSONObject.optString("id"))) {
                                    optJSONObject.put("id", UUID.randomUUID().toString());
                                }
                                JSONArray optJSONArray2 = optJSONObject.optJSONArray("position");
                                if (optJSONArray2 == null || optJSONArray2.length() != 2) {
                                    ug15 = ug12;
                                    optJSONObject.put("position", new JSONArray().put(((i14 % 5) * 220) + 240).put(((i14 / 5) * 180) + 300));
                                    arrayList.add(k.concat(": position"));
                                } else {
                                    ug15 = ug12;
                                }
                                i14++;
                                ug1 = ug14;
                                er = er2;
                                length = i15;
                                i2 = i4;
                                ug12 = ug15;
                            }
                            c4572hR02 = c4572hR0;
                            enumC7579tT = enumC7579tT2;
                            c6323oR02 = c6323oR0;
                            c6823qR02 = c6823qR06;
                            ug13 = ug12;
                            if (c8625xe1 instanceof C8875ye1) {
                                EnumC7579tT enumC7579tT3 = enumC7579tT;
                                C6823qR0 c6823qR07 = c6823qR02;
                                c4572hR0 = c4572hR02;
                                c6323oR0 = c6323oR02;
                                if (c8625xe1 instanceof C8625xe1) {
                                    String str6 = ((C8625xe1) c8625xe1).a;
                                    ug12 = ug13;
                                    ug12.N = str6;
                                    File file = W5.a;
                                    W5.c("  MARKETING n8n invalid (attempt " + (i4 + 1) + "): " + ((Object) str6));
                                    er = er2;
                                    ug1 = ug14;
                                    ug1.N = new ER(er.a, er.b + "\n\nYour previous JSON was rejected: " + ug12.N + ". Fix exactly that and reply with the full corrected JSON object only.");
                                } else {
                                    ug1 = ug14;
                                    er = er2;
                                    ug12 = ug13;
                                }
                                i7 = 1;
                                enumC7579tT2 = enumC7579tT3;
                                str = str5;
                                i3 = i6;
                                z = false;
                                i2 = i5 + 1;
                                c6823qR04 = c6823qR07;
                                if (i2 < i3) {
                                    String str7 = "Workflow ka JSON sahi nahi ban paaya (" + ug12.N + ") - toota hua file save nahi kiya. Thoda simple shabdon me bata ke dobara try karo.";
                                    c6323oR0.getClass();
                                    return h(c6823qR04, str7);
                                }
                                AbstractC3599dY2.d(c4572hR0.O);
                                C9114zb2 c9114zb2 = c6323oR0.b;
                                ER er3 = (ER) ug1.N;
                                String str8 = er3.a;
                                String str9 = er3.b;
                                c4572hR0.Q = c6323oR0;
                                c4572hR0.R = c6823qR04;
                                c4572hR0.S = er;
                                c4572hR0.T = ug1;
                                c4572hR0.U = ug12;
                                c4572hR0.V = i3;
                                c4572hR0.W = i2;
                                c4572hR0.X = i2;
                                c4572hR0.a0 = i7;
                                f = C9114zb2.f(c9114zb2, str8, str9, c4572hR0);
                                if (f == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                c6823qR06 = c6823qR04;
                                i13 = i2;
                                r8 = z;
                                C5615lb2 c5615lb22 = (C5615lb2) f;
                                if (c5615lb22.a()) {
                                }
                            } else {
                                C6323oR0 c6323oR05 = c6323oR02;
                                InterfaceC1167Lf0 interfaceC1167Lf0 = c6323oR05.h;
                                C8875ye1 c8875ye12 = (C8875ye1) c8625xe1;
                                String i16 = i(c8875ye12.b);
                                C4572hR0 c4572hR03 = c4572hR02;
                                c4572hR03.Q = c6323oR05;
                                C6823qR0 c6823qR08 = c6823qR02;
                                c4572hR03.R = c6823qR08;
                                c4572hR03.S = c8625xe1;
                                c4572hR03.T = null;
                                c4572hR03.U = null;
                                c4572hR03.a0 = 2;
                                obj = interfaceC1167Lf0.q(i16, "json", c8875ye12.a, c4572hR03);
                                EnumC7579tT enumC7579tT4 = enumC7579tT;
                                if (obj == enumC7579tT4) {
                                    return enumC7579tT4;
                                }
                                c6323oR03 = c6323oR05;
                                c6823qR03 = c6823qR08;
                                if (((Boolean) obj).booleanValue()) {
                                }
                            }
                        }
                    }
                    i4 = i2;
                    c4572hR02 = c4572hR0;
                    enumC7579tT = enumC7579tT2;
                    c6323oR02 = c6323oR0;
                    c6823qR02 = c6823qR06;
                    i5 = i13;
                    i6 = i3;
                    ug13 = ug12;
                    ug14 = ug1;
                    er2 = er;
                    if (c8625xe1 instanceof C8875ye1) {
                    }
                }
            }
        }
        c4572hR0 = new C4572hR0(this, cs);
        Object obj5 = c4572hR0.Y;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c4572hR0.a0;
        boolean z3 = false;
        ?? r82 = 0;
        String str10 = "";
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01c3 A[LOOP:0: B:25:0x01bd->B:27:0x01c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C6823qR0 c6823qR0, C8683xt c8683xt, CS cs) {
        C4823iR0 c4823iR0;
        int i;
        int i2;
        int i3;
        C6323oR0 c6323oR0;
        C6823qR0 c6823qR02;
        C8683xt c8683xt2;
        PR pr;
        PR pr2;
        String q;
        Iterator it;
        if (cs instanceof C4823iR0) {
            c4823iR0 = (C4823iR0) cs;
            int i4 = c4823iR0.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4823iR0.V = i4 - Integer.MIN_VALUE;
                C4823iR0 c4823iR02 = c4823iR0;
                Object obj = c4823iR02.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4823iR02.V;
                if (i != 0) {
                    LX2.c(obj);
                    this.i.l(AbstractC3637di0.e(c6823qR0.a).concat(" likh rahi hoon…"));
                    int C = AbstractC8195vw.C(c6823qR0.a);
                    MR mr = new MR(C != 1 ? C != 2 ? C != 3 ? C != 7 ? null : EnumC7821uR.U : EnumC7821uR.S : EnumC7821uR.R : c6823qR0.d, c6823qR0.c, c6823qR0.e);
                    ER E = UG.E(c6823qR0, c8683xt, null);
                    if (E == null) {
                        return h(c6823qR0, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
                    }
                    NR nr = NR.N;
                    boolean z = c6823qR0.a == 5;
                    c4823iR02.Q = this;
                    c4823iR02.R = c6823qR0;
                    c4823iR02.S = c8683xt;
                    c4823iR02.V = 1;
                    i2 = 1;
                    i3 = 5;
                    obj = c(this, E, mr, nr, 0, z, c4823iR02, 8);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6323oR0 = this;
                    c6823qR02 = c6823qR0;
                    c8683xt2 = c8683xt;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        pr2 = (PR) c4823iR02.S;
                        c6823qR02 = c4823iR02.R;
                        c6323oR0 = c4823iR02.Q;
                        LX2.c(obj);
                        i3 = 5;
                        List list = (List) obj;
                        String e = N03.e(c6823qR02.a(), list);
                        if (c6823qR02.a != i3) {
                            String R = SK.R(VS2.n(new C3007bC(2, list)).entrySet(), ", ", null, null, YG0.r0, 30);
                            List list2 = pr2.c;
                            c6323oR0.getClass();
                            q = AT0.i("Repurpose ho gaya: ", R, " bane, sab Content tab me Draft me hain.", list2.isEmpty() ? "" : AbstractC5894mj.i(" ", list2.size(), " items adhoore the, wo chhod diye."), " Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.");
                        } else {
                            C7571tR c7571tR = (C7571tR) SK.K(list);
                            c6323oR0.getClass();
                            q = q(c7571tR);
                        }
                        String str = q;
                        boolean z2 = !(pr2.c.isEmpty() ^ true) && c6823qR02.a == i3;
                        ArrayList arrayList = new ArrayList(UK.t(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new Long(((C7571tR) it.next()).a));
                        }
                        return new C8072vR0(c6823qR02, true, z2, str, e, arrayList, false);
                    }
                    c8683xt2 = (C8683xt) c4823iR02.S;
                    c6823qR02 = c4823iR02.R;
                    c6323oR0 = c4823iR02.Q;
                    LX2.c(obj);
                    i2 = 1;
                    i3 = 5;
                }
                pr = (PR) obj;
                if (pr != null) {
                    String str2 = c6323oR0.o;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
                    }
                    return h(c6823qR02, str2);
                }
                List l0 = c6823qR02.a == i3 ? pr.b : SK.l0(pr.b, i2);
                C3572dS c3572dS = c6323oR0.d;
                ArrayList arrayList2 = new ArrayList(UK.t(l0, 10));
                Iterator it2 = l0.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(r((OR) it2.next(), c8683xt2 != null ? c8683xt2.a : 0L, 0L));
                }
                c4823iR02.Q = c6323oR0;
                c4823iR02.R = c6823qR02;
                c4823iR02.S = pr;
                c4823iR02.V = 2;
                c3572dS.getClass();
                Object h = KX2.h(AbstractC7349sY.b, new VR(arrayList2, c3572dS, null), c4823iR02);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                pr2 = pr;
                obj = h;
                List list3 = (List) obj;
                String e2 = N03.e(c6823qR02.a(), list3);
                if (c6823qR02.a != i3) {
                }
                String str3 = q;
                if (pr2.c.isEmpty() ^ true) {
                }
                ArrayList arrayList3 = new ArrayList(UK.t(list3, 10));
                it = list3.iterator();
                while (it.hasNext()) {
                }
                return new C8072vR0(c6823qR02, true, z2, str3, e2, arrayList3, false);
            }
        }
        c4823iR0 = new C4823iR0(this, cs);
        C4823iR0 c4823iR022 = c4823iR0;
        Object obj2 = c4823iR022.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4823iR022.V;
        if (i != 0) {
        }
        pr = (PR) obj2;
        if (pr != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(C6823qR0 c6823qR0, C8683xt c8683xt, CS cs) {
        C5072jR0 c5072jR0;
        int i;
        C6323oR0 c6323oR0;
        String obj;
        String s;
        C6823qR0 c6823qR02 = c6823qR0;
        if (cs instanceof C5072jR0) {
            c5072jR0 = (C5072jR0) cs;
            int i2 = c5072jR0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5072jR0.U = i2 - Integer.MIN_VALUE;
                Object obj2 = c5072jR0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5072jR0.U;
                if (i != 0) {
                    LX2.c(obj2);
                    this.i.l(c6823qR02.a == 13 ? "Review ka jawab likh rahi hoon…" : "Reviews padh rahi hoon…");
                    ER E = UG.E(c6823qR02, c8683xt, null);
                    if (E == null) {
                        return h(c6823qR02, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
                    }
                    c5072jR0.Q = this;
                    c5072jR0.R = c6823qR02;
                    c5072jR0.U = 1;
                    obj2 = C9114zb2.r(this.b, E.a, E.b, c5072jR0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6323oR0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6823qR02 = c5072jR0.R;
                    c6323oR0 = c5072jR0.Q;
                    LX2.c(obj2);
                }
                C6823qR0 c6823qR03 = c6823qR02;
                C5615lb2 c5615lb2 = (C5615lb2) obj2;
                String str = c5615lb2.a;
                obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
                if (obj == null) {
                    obj = "";
                }
                if (obj.length() >= 20) {
                    if (c5615lb2.a()) {
                        s = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
                    } else {
                        c6323oR0.getClass();
                        s = s(c5615lb2);
                    }
                    c6323oR0.getClass();
                    return h(c6823qR03, s);
                }
                int i3 = c6823qR03.a;
                H30 h30 = H30.N;
                if (i3 != 13) {
                    String str2 = (String) SK.M(AbstractC1564Pa2.S(obj));
                    if (str2 == null || !AbstractC2396Xa2.u(str2, "# ", false)) {
                        obj = "# Review themes\n".concat(obj);
                    }
                    return new C8072vR0(c6823qR03, true, false, "Reviews ka saar board pe hai. Ye sirf unhi reviews se bana hai jo diye gaye the - AI summary hai, measured data nahi.", AbstractC5894mj.j(obj, "\n---\n## Note\n- Sirf diye gaye reviews ka AI summary - counts model ne gine hain, khud ek baar mila lo.\n"), h30, false);
                }
                String str3 = c6823qR03.o;
                if (AbstractC2396Xa2.p(str3)) {
                    str3 = "neutral";
                }
                return new C8072vR0(c6823qR03, true, false, "Review ka reply draft (" + ((Object) str3) + "):\n" + AbstractC1564Pa2.p0(900, obj) + "\nYe draft hai - padh ke suna do, aur post user khud karega (Google/platform pe main post nahi kar sakti).", "", h30, false);
            }
        }
        c5072jR0 = new C5072jR0(this, cs);
        Object obj22 = c5072jR0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5072jR0.U;
        if (i != 0) {
        }
        C6823qR0 c6823qR032 = c6823qR02;
        C5615lb2 c5615lb22 = (C5615lb2) obj22;
        String str4 = c5615lb22.a;
        if (str4 != null) {
        }
        if (obj == null) {
        }
        if (obj.length() >= 20) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(C6823qR0 c6823qR0, C8683xt c8683xt, CS cs) {
        C5323kR0 c5323kR0;
        int i;
        C6323oR0 c6323oR0;
        String obj;
        List S;
        int i2;
        String s;
        C6823qR0 c6823qR02 = c6823qR0;
        if (cs instanceof C5323kR0) {
            c5323kR0 = (C5323kR0) cs;
            int i3 = c5323kR0.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5323kR0.U = i3 - Integer.MIN_VALUE;
                Object obj2 = c5323kR0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5323kR0.U;
                if (i != 0) {
                    LX2.c(obj2);
                    this.i.l(AbstractC3637di0.e(c6823qR02.a).concat(" bana rahi hoon…"));
                    ER E = UG.E(c6823qR02, c8683xt, null);
                    if (E == null) {
                        return h(c6823qR02, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
                    }
                    c5323kR0.Q = this;
                    c5323kR0.R = c6823qR02;
                    c5323kR0.U = 1;
                    obj2 = C9114zb2.r(this.b, E.a, E.b, c5323kR0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6323oR0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6823qR02 = c5323kR0.R;
                    c6323oR0 = c5323kR0.Q;
                    LX2.c(obj2);
                }
                C6823qR0 c6823qR03 = c6823qR02;
                C5615lb2 c5615lb2 = (C5615lb2) obj2;
                String str = c5615lb2.a;
                obj = str == null ? AbstractC1564Pa2.s0(str).toString() : null;
                if (obj == null) {
                    obj = "";
                }
                S = AbstractC1564Pa2.S(obj);
                if (S.isEmpty()) {
                    Iterator it = S.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (AbstractC2396Xa2.u(AbstractC1564Pa2.w0((String) it.next()).toString(), "- ", false) && (i2 = i2 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                } else {
                    i2 = 0;
                }
                if (i2 >= 6) {
                    if (c5615lb2.a()) {
                        s = "Model ne plan ka format nahi diya - dobara try karo.";
                    } else {
                        c6323oR0.getClass();
                        s = s(c5615lb2);
                    }
                    c6323oR0.getClass();
                    return h(c6823qR03, s);
                }
                String str2 = (String) SK.M(AbstractC1564Pa2.S(obj));
                if (!(str2 != null && AbstractC2396Xa2.u(str2, "# ", false))) {
                    obj = AbstractC3830eU.k("# ", c6823qR03.a(), "\n", obj);
                }
                if (!AbstractC1564Pa2.x(obj, "Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.", false)) {
                    obj = obj.concat("\n---\n## Note\n- Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.\n");
                }
                String str3 = obj;
                int C = AbstractC8195vw.C(c6823qR03.a);
                return new C8072vR0(c6823qR03, true, false, AbstractC3830eU.l(AbstractC3637di0.e(c6823qR03.a), " ban gaya: \"", AbstractC1564Pa2.p0(60, c6823qR03.b), "\". Board pe hai aur Documents me PDF save hai. ", C != 14 ? C != 15 ? "Isme jo numbers hain wo andaaze hain, measured data nahi." : "Ye page ka brief hai. Bolo to isi se website bana du (create_website) - testimonials aur numbers tumse lene honge, maine koi banaya nahi." : "Isme jo CPL ya lead numbers hain wo andaaze hain. Ads main nahi banati, badalti ya pay karti - wo tum Ads Manager me karoge."), str3, H30.N, false);
            }
        }
        c5323kR0 = new C5323kR0(this, cs);
        Object obj22 = c5323kR0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5323kR0.U;
        if (i != 0) {
        }
        C6823qR0 c6823qR032 = c6823qR02;
        C5615lb2 c5615lb22 = (C5615lb2) obj22;
        String str4 = c5615lb22.a;
        if (str4 == null) {
        }
        if (obj == null) {
        }
        S = AbstractC1564Pa2.S(obj);
        if (S.isEmpty()) {
        }
        if (i2 >= 6) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x0089. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(C6823qR0 c6823qR0, C8683xt c8683xt, String str, CS cs) {
        C5573lR0 c5573lR0;
        int i;
        C6323oR0 c6323oR0;
        TP0 tp0;
        C6823qR0 c6823qR02;
        TP0 tp02;
        if (cs instanceof C5573lR0) {
            c5573lR0 = (C5573lR0) cs;
            int i2 = c5573lR0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5573lR0.V = i2 - Integer.MIN_VALUE;
                Object obj = c5573lR0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5573lR0.V;
                if (i != 0) {
                    LX2.c(obj);
                    C5068jQ0 c5068jQ0 = new C5068jQ0(this.b, this.f, new C80(16, this, str));
                    int C = AbstractC8195vw.C(c6823qR0.a);
                    String str2 = c6823qR0.b;
                    switch (C) {
                        case 8:
                            c5573lR0.Q = c6823qR0;
                            c5573lR0.V = 1;
                            obj = c5068jQ0.e(str2, c8683xt, c5573lR0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            tp0 = (TP0) obj;
                            return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                        case 9:
                            String str3 = c6823qR0.l;
                            if (AbstractC2396Xa2.p(str3)) {
                                String str4 = c8683xt != null ? c8683xt.d : null;
                                str3 = str4 == null ? "" : str4;
                            }
                            c5573lR0.Q = c6823qR0;
                            c5573lR0.V = 2;
                            obj = c5068jQ0.c(str2, str3, c8683xt, c5573lR0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            tp0 = (TP0) obj;
                            return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                        case 10:
                            c5573lR0.Q = c6823qR0;
                            c5573lR0.V = 3;
                            obj = c5068jQ0.a(c6823qR0.m, c8683xt, c5573lR0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            tp0 = (TP0) obj;
                            return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                        default:
                            if (c8683xt == null) {
                                return h(c6823qR0, "Trends ke liye pehle business profile chahiye.");
                            }
                            c5573lR0.Q = this;
                            c5573lR0.R = c6823qR0;
                            c5573lR0.S = c8683xt;
                            c5573lR0.V = 4;
                            obj = c5068jQ0.g(c8683xt, c5573lR0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c6323oR0 = this;
                            C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                            tp0 = (TP0) c1727Qp1.N;
                            List list = (List) c1727Qp1.O;
                            if (tp0.a) {
                            }
                            return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                    }
                }
                if (i == 1) {
                    c6823qR0 = (C6823qR0) c5573lR0.Q;
                    LX2.c(obj);
                    tp0 = (TP0) obj;
                    return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                }
                if (i == 2) {
                    c6823qR0 = (C6823qR0) c5573lR0.Q;
                    LX2.c(obj);
                    tp0 = (TP0) obj;
                    return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                }
                if (i == 3) {
                    c6823qR0 = (C6823qR0) c5573lR0.Q;
                    LX2.c(obj);
                    tp0 = (TP0) obj;
                    return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tp02 = (TP0) c5573lR0.R;
                    c6823qR02 = (C6823qR0) c5573lR0.Q;
                    LX2.c(obj);
                    tp0 = tp02;
                    c6823qR0 = c6823qR02;
                    return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
                }
                c8683xt = c5573lR0.S;
                c6823qR0 = (C6823qR0) c5573lR0.R;
                c6323oR0 = (C6323oR0) c5573lR0.Q;
                LX2.c(obj);
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
                tp0 = (TP0) c1727Qp12.N;
                List list2 = (List) c1727Qp12.O;
                if (tp0.a) {
                    C5671lp2 c5671lp2 = c6323oR0.g;
                    long j = c8683xt.a;
                    c5573lR0.Q = c6823qR0;
                    c5573lR0.R = tp0;
                    c5573lR0.S = null;
                    c5573lR0.V = 5;
                    c5671lp2.getClass();
                    if (KX2.h(AbstractC7349sY.b, new C4419gp2(list2, c5671lp2, j, null), c5573lR0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6823qR02 = c6823qR0;
                    tp02 = tp0;
                    tp0 = tp02;
                    c6823qR0 = c6823qR02;
                }
                return new C8072vR0(c6823qR0, tp0.a, tp0.b, tp0.c, tp0.d, H30.N, false);
            }
        }
        c5573lR0 = new C5573lR0(this, cs);
        Object obj2 = c5573lR0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5573lR0.V;
        if (i != 0) {
        }
    }
}

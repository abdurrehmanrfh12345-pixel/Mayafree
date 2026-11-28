package defpackage;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: Hu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0812Hu1 {
    public final Context a;
    public final InterfaceC0543Ff0 b;
    public final C4493h71 c;
    public final C9014zC2 d;
    public final C4625he1 e = SN2.a();
    public volatile C1727Qp1 f;

    public C0812Hu1(Context context, C6343oW0 c6343oW0) {
        this.a = context;
        this.b = c6343oW0;
        this.c = new C4493h71(context);
        this.d = new C9014zC2(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, int i, String str2, boolean z, CS cs) {
        C0292Cu1 c0292Cu1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        C0812Hu1 c0812Hu1;
        int i3;
        String str3;
        boolean z2;
        String str4;
        C4625he1 c4625he1;
        try {
            if (cs instanceof C0292Cu1) {
                c0292Cu1 = (C0292Cu1) cs;
                int i4 = c0292Cu1.Y;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c0292Cu1.Y = i4 - Integer.MIN_VALUE;
                    C0292Cu1 c0292Cu12 = c0292Cu1;
                    obj = c0292Cu12.W;
                    enumC7579tT = EnumC7579tT.N;
                    i2 = c0292Cu12.Y;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c0292Cu12.Q = this;
                        c0292Cu12.R = str;
                        c0292Cu12.S = str2;
                        C4625he1 c4625he12 = this.e;
                        c0292Cu12.T = c4625he12;
                        c0292Cu12.U = i;
                        c0292Cu12.V = z;
                        c0292Cu12.Y = 1;
                        if (c4625he12.d(c0292Cu12, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0812Hu1 = this;
                        i3 = i;
                        str3 = str2;
                        z2 = z;
                        str4 = str;
                        c4625he1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            InterfaceC3872ee1 interfaceC3872ee1 = (InterfaceC3872ee1) c0292Cu12.Q;
                            LX2.c(obj);
                            str = interfaceC3872ee1;
                            return (C0188Bu1) obj;
                        }
                        boolean z3 = c0292Cu12.V;
                        int i5 = c0292Cu12.U;
                        C4625he1 c4625he13 = c0292Cu12.T;
                        String str5 = c0292Cu12.S;
                        String str6 = c0292Cu12.R;
                        C0812Hu1 c0812Hu12 = (C0812Hu1) c0292Cu12.Q;
                        LX2.c(obj);
                        str3 = str5;
                        z2 = z3;
                        i3 = i5;
                        str4 = str6;
                        c0812Hu1 = c0812Hu12;
                        c4625he1 = c4625he13;
                    }
                    c0292Cu12.Q = c4625he1;
                    c0292Cu12.R = null;
                    c0292Cu12.S = null;
                    c0292Cu12.T = null;
                    c0292Cu12.Y = 2;
                    obj = c0812Hu1.b(str4, i3, str3, z2, c0292Cu12);
                    str = c4625he1;
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return (C0188Bu1) obj;
                }
            }
            if (i2 != 0) {
            }
            c0292Cu12.Q = c4625he1;
            c0292Cu12.R = null;
            c0292Cu12.S = null;
            c0292Cu12.T = null;
            c0292Cu12.Y = 2;
            obj = c0812Hu1.b(str4, i3, str3, z2, c0292Cu12);
            str = c4625he1;
            if (obj == enumC7579tT) {
            }
            return (C0188Bu1) obj;
        } finally {
            ((C4625he1) str).f(null);
        }
        c0292Cu1 = new C0292Cu1(this, cs);
        C0292Cu1 c0292Cu122 = c0292Cu1;
        obj = c0292Cu122.W;
        enumC7579tT = EnumC7579tT.N;
        i2 = c0292Cu122.Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0435, code lost:
    
        r1 = r12.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0437, code lost:
    
        r7 = r14.a.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x043b, code lost:
    
        r25 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x043d, code lost:
    
        r4 = r0.b;
        r0 = r0.d;
        r3.Q = r12;
        r3.R = r2;
        r3.S = r13;
        r3.T = r6;
        r3.U = r8;
        r3.V = r15;
        r3.W = r14;
        r3.X = r11;
        r3.Y = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0453, code lost:
    
        r3.Z = r9;
        r3.a0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0457, code lost:
    
        r35 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x045a, code lost:
    
        r3.e0 = 4;
        r0 = r1.O(r7, r4, r0, r2, false, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x046e, code lost:
    
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0470, code lost:
    
        if (r0 != r4) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0472, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0473, code lost:
    
        r1 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x047a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x047b, code lost:
    
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x047d, code lost:
    
        r1 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0480, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0481, code lost:
    
        r35 = r5;
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0487, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0488, code lost:
    
        r35 = r5;
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x048d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x048e, code lost:
    
        r35 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0473 -> B:16:0x0475). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0495 -> B:18:0x049b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x03fe -> B:28:0x0414). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, int i, String str2, boolean z, CS cs) {
        C0396Du1 c0396Du1;
        int i2;
        String str3;
        String str4;
        int i3;
        boolean z2;
        C0812Hu1 c0812Hu1;
        C0812Hu1 c0812Hu12;
        boolean z3;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        List<C0916Iu1> list;
        String str5;
        String R;
        ArrayList arrayList;
        Iterator it;
        LinkedHashMap linkedHashMap3;
        String str6;
        boolean z4;
        boolean z5;
        String str7;
        Iterator it2;
        String k;
        int i4;
        int i5;
        Throwable th;
        Object rk1;
        Throwable a;
        PB2 pb2;
        if (cs instanceof C0396Du1) {
            c0396Du1 = (C0396Du1) cs;
            int i6 = c0396Du1.e0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0396Du1.e0 = i6 - Integer.MIN_VALUE;
                Object obj = c0396Du1.c0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c0396Du1.e0;
                String str8 = "error";
                if (i2 != 0) {
                    LX2.c(obj);
                    Context context = this.a;
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 < 34 ? i7 < 33 ? RQ2.b(context, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(context, "android.permission.READ_MEDIA_IMAGES") != 0 : !(RQ2.b(context, "android.permission.READ_MEDIA_IMAGES") == 0 || RQ2.b(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                        return new C0188Bu1("Gallery ki photos padhne ki permission nahi hai. User ko bolo Settings → Advanced → Permissions me Photos allow kare.", "needs_permission", false);
                    }
                    LV lv = AbstractC7349sY.b;
                    C0500Eu1 c0500Eu1 = new C0500Eu1(this, null);
                    c0396Du1.Q = this;
                    str3 = str;
                    c0396Du1.R = str3;
                    str4 = str2;
                    c0396Du1.S = str4;
                    i3 = i;
                    c0396Du1.Z = i3;
                    z2 = z;
                    c0396Du1.b0 = z2;
                    c0396Du1.e0 = 1;
                    if (KX2.h(lv, c0500Eu1, c0396Du1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0812Hu1 = this;
                } else if (i2 == 1) {
                    boolean z6 = c0396Du1.b0;
                    int i8 = c0396Du1.Z;
                    str4 = (String) c0396Du1.S;
                    String str9 = c0396Du1.R;
                    C0812Hu1 c0812Hu13 = c0396Du1.Q;
                    LX2.c(obj);
                    c0812Hu1 = c0812Hu13;
                    z2 = z6;
                    i3 = i8;
                    str3 = str9;
                } else if (i2 == 2) {
                    z3 = c0396Du1.b0;
                    String str10 = (String) c0396Du1.S;
                    String str11 = c0396Du1.R;
                    c0812Hu12 = c0396Du1.Q;
                    LX2.c(obj);
                    str4 = str10;
                    str3 = str11;
                    linkedHashMap = (LinkedHashMap) obj;
                    if (!linkedHashMap.isEmpty()) {
                        return new C0188Bu1(AbstractC1815Rl1.g("Koi photo nahi mili", AbstractC2396Xa2.p(str3) ? " (gallery khali hai)." : AbstractC1815Rl1.g(": '", str3, "'. Poora path do, jaise /sdcard/Maya/x.jpg."), " Kuch bheja NAHI."), "not_found", false);
                    }
                    RV rv = AbstractC7349sY.a;
                    C0708Gu1 c0708Gu1 = new C0708Gu1(c0812Hu12, linkedHashMap, null);
                    c0396Du1.Q = c0812Hu12;
                    c0396Du1.R = str4;
                    c0396Du1.S = linkedHashMap;
                    c0396Du1.b0 = z3;
                    c0396Du1.e0 = 3;
                    Object h = KX2.h(rv, c0708Gu1, c0396Du1);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    linkedHashMap2 = linkedHashMap;
                    obj = h;
                    list = (List) obj;
                    if (list != null) {
                    }
                } else if (i2 == 3) {
                    z3 = c0396Du1.b0;
                    linkedHashMap2 = (LinkedHashMap) c0396Du1.S;
                    str4 = c0396Du1.R;
                    c0812Hu12 = c0396Du1.Q;
                    LX2.c(obj);
                    list = (List) obj;
                    if (list != null) {
                        return new C0188Bu1("Chehra model is phone pe chal nahi paya — photos pehchan nahi sakti. Kuch bheja NAHI.", "error", false);
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int i9 = 0;
                    for (C0916Iu1 c0916Iu1 : list) {
                        List list2 = c0916Iu1.c;
                        HashSet hashSet = new HashSet();
                        C0396Du1 c0396Du12 = c0396Du1;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list2) {
                            LinkedHashMap linkedHashMap5 = linkedHashMap2;
                            String str12 = str4;
                            if (hashSet.add(((C1227Lu1) obj2).a)) {
                                arrayList2.add(obj2);
                            }
                            linkedHashMap2 = linkedHashMap5;
                            str4 = str12;
                        }
                        LinkedHashMap linkedHashMap6 = linkedHashMap2;
                        String str13 = str4;
                        if (arrayList2.isEmpty()) {
                            i9++;
                        }
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            C1227Lu1 c1227Lu1 = (C1227Lu1) it3.next();
                            if (!c1227Lu1.d) {
                                if (AbstractC2396Xa2.p(c1227Lu1.c)) {
                                    linkedHashSet.add(c1227Lu1.b);
                                } else {
                                    String str14 = c1227Lu1.a;
                                    Object obj3 = linkedHashMap4.get(str14);
                                    if (obj3 == null) {
                                        C1727Qp1 c1727Qp1 = new C1727Qp1(c1227Lu1, new ArrayList());
                                        linkedHashMap4.put(str14, c1727Qp1);
                                        obj3 = c1727Qp1;
                                    }
                                    ((Collection) ((C1727Qp1) obj3).O).add(c0916Iu1);
                                }
                            }
                        }
                        linkedHashMap2 = linkedHashMap6;
                        str4 = str13;
                        c0396Du1 = c0396Du12;
                    }
                    C0396Du1 c0396Du13 = c0396Du1;
                    LinkedHashMap linkedHashMap7 = linkedHashMap2;
                    String str15 = str4;
                    Collection<C1727Qp1> values = linkedHashMap4.values();
                    ArrayList arrayList3 = new ArrayList(UK.t(values, 10));
                    for (C1727Qp1 c1727Qp12 : values) {
                        arrayList3.add(new C1020Ju1((C1227Lu1) c1727Qp12.N, (ArrayList) c1727Qp12.O));
                    }
                    List<C1020Ju1> k0 = SK.k0(arrayList3, new C7107ra(new C8403wl1(8), 20));
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    int i10 = 12;
                    for (C1020Ju1 c1020Ju1 : k0) {
                        if (c1020Ju1.b.size() <= i10) {
                            arrayList4.add(c1020Ju1);
                            i10 -= c1020Ju1.b.size();
                        } else {
                            arrayList5.add(c1020Ju1);
                        }
                    }
                    List q0 = SK.q0(linkedHashSet);
                    Iterator it4 = list.iterator();
                    int i11 = 0;
                    while (it4.hasNext()) {
                        i11 += ((C0916Iu1) it4.next()).e;
                    }
                    Iterator it5 = list.iterator();
                    int i12 = 0;
                    while (it5.hasNext()) {
                        i12 += ((C0916Iu1) it5.next()).d;
                    }
                    int size = list.size();
                    File file = W5.a;
                    int size2 = list.size();
                    int size3 = arrayList4.size();
                    Iterator it6 = arrayList4.iterator();
                    int i13 = 0;
                    while (it6.hasNext()) {
                        i13 += ((C1020Ju1) it6.next()).b.size();
                        str8 = str8;
                    }
                    str5 = str8;
                    int size4 = q0.size();
                    int i14 = i9;
                    StringBuilder p = AbstractC5894mj.p(size2, size3, "FACE share photos=", " recipients=", " sends=");
                    AbstractC8195vw.x(p, i13, " unlinked=", size4, " unknown=");
                    p.append(i11);
                    p.append(" confirmed=");
                    p.append(z3);
                    W5.c(p.toString());
                    if (arrayList4.isEmpty()) {
                        StringBuilder sb = new StringBuilder("Kisi ko bhej nahi sakti — ");
                        sb.append(size == 0 ? "koi photo mili hi nahi." : q0.isEmpty() ^ true ? AbstractC1815Rl1.g("photo me saved log mile (", SK.R(q0, null, null, null, null, 63), ") par kisi ka phone contact link nahi hai. User Settings → Advanced → Faces me us insaan ke contact icon se WhatsApp contact jode, phir dobara bolo.") : (i12 <= 0 || i11 != 0) ? "in photos me koi saved insaan pakka nahi mila." : "chehre 'shayad' wale hain, pakka nahi — pakka hue bina kisi ko nahi bhejti.");
                        if (i11 > 0) {
                            sb.append(AbstractC8195vw.i(" ", i11, " anjaan chehr", i11 == 1 ? "a" : "e", " — unka naam nahi lungi."));
                        }
                        sb.append(" Kisi ek ko bhejna ho to naam leke whatsapp_send_file.");
                        return new C0188Bu1(sb.toString(), "nothing_to_do", false);
                    }
                    R = SK.R(arrayList4, ";", null, null, C5690lu1.U, 30);
                    C1727Qp1 c1727Qp13 = c0812Hu12.f;
                    if (c1727Qp13 != null && TX2.b(c1727Qp13.N, R) && System.currentTimeMillis() - ((Number) c1727Qp13.O).longValue() < 90000) {
                        return new C0188Bu1("Yahi photos inhi logon ko abhi bheji hi thi — dobara nahi bhej rahi (repeat rok diya).");
                    }
                    if (!z3 || !JT1.b("share_photo_with_everyone_in_it", R)) {
                        C5690lu1 c5690lu1 = C5690lu1.S;
                        if (z3 && JT1.a("share_photo_with_everyone_in_it", R)) {
                            return new C0188Bu1(AbstractC1815Rl1.g("Abhi kuch bheja NAHI — user ne 'haan' nahi bola hai. List pehle sunai thi: ", SK.R(arrayList4, ", ", null, null, c5690lu1, 30), ". User ke saaf 'haan' ke baad hi dobara call karo."), "needs_input", false);
                        }
                        JT1.e(JT1.a, "share_photo_with_everyone_in_it", R);
                        StringBuilder sb2 = new StringBuilder();
                        AbstractC8232w42.m("CONFIRM_REQUIRED — abhi kuch bheja NAHI. ", size, " photo", sb2);
                        if (size != 1) {
                            sb2.append("s");
                        }
                        sb2.append(" dekhi: ");
                        sb2.append(SK.R(arrayList4, ", ", null, null, c5690lu1, 30));
                        sb2.append('.');
                        if (!q0.isEmpty()) {
                            AbstractC1815Rl1.k(" Saved par contact link nahi: ", SK.R(q0, null, null, null, null, 63), " — unhe nahi bhejungi; Faces me contact icon se link ho sakta hai.", sb2);
                        }
                        if (i12 > 0) {
                            AbstractC8232w42.m(" ", i12, " chehra 'shayad' hai — use nahi gin rahi.", sb2);
                        }
                        if (i11 > 0) {
                            sb2.append(AbstractC8195vw.i(" ", i11, " anjaan chehr", i11 == 1 ? "a" : "e", " — naam nahi, kuch nahi jayega."));
                        }
                        if (i14 > 0 && size > 1) {
                            AbstractC8232w42.m(" ", i14, " photo me koi saved insaan nahi.", sb2);
                        }
                        if (true ^ arrayList5.isEmpty()) {
                            AbstractC1815Rl1.k(" Is baar nahi (ek baar me 12 ki limit): ", SK.R(arrayList5, ", ", null, null, C5690lu1.V, 30), " — baad me alag se.", sb2);
                        }
                        sb2.append(" User ko ye list EK BAAR sunao aur poochho 'bhejun?'. Saaf 'haan' ke baad YAHI tool dobara call karo — same photos ke saath aur confirmed=true. 'Nahi' bole to kuch mat karo.");
                        if (z3) {
                            sb2.append(" (Pehli hi call me confirmed=true tha — bina user ke 'haan' ke photos nahi jaati, isliye rok diya.)");
                        }
                        return new C0188Bu1(sb2.toString());
                    }
                    arrayList = new ArrayList();
                    it = arrayList4.iterator();
                    linkedHashMap3 = linkedHashMap7;
                    str6 = str15;
                    c0396Du1 = c0396Du13;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i15 = c0396Du1.a0;
                    int i16 = c0396Du1.Z;
                    Iterator it7 = c0396Du1.Y;
                    String str16 = c0396Du1.X;
                    C1020Ju1 c1020Ju12 = c0396Du1.W;
                    Iterator it8 = c0396Du1.V;
                    ArrayList arrayList6 = c0396Du1.U;
                    String str17 = c0396Du1.T;
                    LinkedHashMap linkedHashMap8 = (LinkedHashMap) c0396Du1.S;
                    String str18 = c0396Du1.R;
                    C0812Hu1 c0812Hu14 = c0396Du1.Q;
                    try {
                        LX2.c(obj);
                        i5 = i15;
                        str5 = "error";
                    } catch (Throwable th2) {
                        th = th2;
                        i5 = i15;
                        str5 = "error";
                        rk1 = new RK1(th);
                        a = SK1.a(rk1);
                        if (a != null) {
                        }
                        pb2 = (PB2) rk1;
                        if (pb2 instanceof OB2) {
                        }
                        i4 = i5;
                        while (it7.hasNext()) {
                        }
                        R = str17;
                        arrayList = arrayList6;
                        c0812Hu12 = c0812Hu14;
                        str6 = str18;
                        it = it8;
                        arrayList.add(new C1124Ku1(c1020Ju12.a, i16, i4, str16));
                        File file2 = W5.a;
                        W5.c("FACE share sent ok=" + i16 + " failed=" + i4);
                        linkedHashMap3 = linkedHashMap8;
                        if (it.hasNext()) {
                        }
                    }
                    try {
                    } catch (Throwable th3) {
                        th = th3;
                        rk1 = new RK1(th);
                        a = SK1.a(rk1);
                        if (a != null) {
                        }
                        pb2 = (PB2) rk1;
                        if (pb2 instanceof OB2) {
                        }
                        i4 = i5;
                        while (it7.hasNext()) {
                        }
                        R = str17;
                        arrayList = arrayList6;
                        c0812Hu12 = c0812Hu14;
                        str6 = str18;
                        it = it8;
                        arrayList.add(new C1124Ku1(c1020Ju12.a, i16, i4, str16));
                        File file22 = W5.a;
                        W5.c("FACE share sent ok=" + i16 + " failed=" + i4);
                        linkedHashMap3 = linkedHashMap8;
                        if (it.hasNext()) {
                        }
                    }
                    rk1 = (PB2) obj;
                    a = SK1.a(rk1);
                    if (a != null) {
                        String message = a.getMessage();
                        if (message == null) {
                            message = "send threw";
                        }
                        rk1 = new NB2(message, false, false, false, null, null, 62);
                    }
                    pb2 = (PB2) rk1;
                    if (pb2 instanceof OB2) {
                        i16++;
                    } else if (pb2 instanceof NB2) {
                        i4 = i5 + 1;
                        if (str16.length() == 0) {
                            str16 = ((NB2) pb2).a;
                        }
                        NB2 nb2 = (NB2) pb2;
                        if (nb2.c || nb2.d || nb2.b) {
                            i4 += (c1020Ju12.b.size() - i16) - i4;
                            R = str17;
                            arrayList = arrayList6;
                            c0812Hu12 = c0812Hu14;
                            str6 = str18;
                            it = it8;
                            arrayList.add(new C1124Ku1(c1020Ju12.a, i16, i4, str16));
                            File file222 = W5.a;
                            W5.c("FACE share sent ok=" + i16 + " failed=" + i4);
                            linkedHashMap3 = linkedHashMap8;
                            if (it.hasNext()) {
                                if (!arrayList.isEmpty()) {
                                    Iterator it9 = arrayList.iterator();
                                    while (it9.hasNext()) {
                                        if (((C1124Ku1) it9.next()).b != 0) {
                                            z4 = false;
                                            break;
                                        }
                                    }
                                }
                                z4 = true;
                                if (!z4) {
                                    c0812Hu12.f = new C1727Qp1(R, new Long(System.currentTimeMillis()));
                                }
                                boolean z7 = !z4;
                                ArrayList arrayList7 = new ArrayList(UK.t(arrayList, 10));
                                Iterator it10 = arrayList.iterator();
                                while (it10.hasNext()) {
                                    C1124Ku1 c1124Ku1 = (C1124Ku1) it10.next();
                                    int i17 = c1124Ku1.b;
                                    int i18 = c1124Ku1.c;
                                    int i19 = i17 + i18;
                                    C1227Lu1 c1227Lu12 = c1124Ku1.a;
                                    if (i18 == 0) {
                                        k = c1227Lu12.b + " (" + c1227Lu12.c + ") ko " + i19 + "/" + i19 + " gayi";
                                        it2 = it10;
                                    } else {
                                        String str19 = c1227Lu12.b;
                                        String str20 = c1227Lu12.c;
                                        it2 = it10;
                                        String p0 = AbstractC1564Pa2.p0(90, c1124Ku1.d);
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(str19);
                                        sb3.append(" (");
                                        sb3.append(str20);
                                        sb3.append(") ko ");
                                        sb3.append(i17);
                                        sb3.append("/");
                                        sb3.append(i19);
                                        sb3.append(" gayi, ");
                                        sb3.append(i18);
                                        k = AbstractC5894mj.k(" nahi gayi (", p0, ")", sb3);
                                    }
                                    arrayList7.add(k);
                                    it10 = it2;
                                }
                                if (!arrayList.isEmpty()) {
                                    Iterator it11 = arrayList.iterator();
                                    while (it11.hasNext()) {
                                        if (((C1124Ku1) it11.next()).c > 0) {
                                            z5 = true;
                                            break;
                                        }
                                    }
                                }
                                z5 = false;
                                if (!arrayList.isEmpty()) {
                                    if (!arrayList.isEmpty()) {
                                        Iterator it12 = arrayList.iterator();
                                        while (it12.hasNext()) {
                                            if (((C1124Ku1) it12.next()).b == 0) {
                                            }
                                        }
                                    }
                                    str7 = "Bhej NAHI payi: ";
                                    return new C0188Bu1(AbstractC3830eU.l(str7, SK.R(arrayList7, "; ", null, null, null, 62), ".", z5 ? " Jo nahi gayi, wo user ko saaf batao; chahe to whatsapp_send_file se ek-ek karke try karo." : "", " Jitni gayi utni hi 'bhej di' bolo."), !z4 ? str5 : null, z7);
                                }
                                str7 = "Bheja: ";
                                return new C0188Bu1(AbstractC3830eU.l(str7, SK.R(arrayList7, "; ", null, null, null, 62), ".", z5 ? " Jo nahi gayi, wo user ko saaf batao; chahe to whatsapp_send_file se ek-ek karke try karo." : "", " Jitni gayi utni hi 'bhej di' bolo."), !z4 ? str5 : null, z7);
                            }
                            C1020Ju1 c1020Ju13 = (C1020Ju1) it.next();
                            it7 = c1020Ju13.b.iterator();
                            it8 = it;
                            linkedHashMap8 = linkedHashMap3;
                            str18 = str6;
                            c1020Ju12 = c1020Ju13;
                            c0812Hu14 = c0812Hu12;
                            str16 = "";
                            i4 = 0;
                            i16 = 0;
                            str17 = R;
                            arrayList6 = arrayList;
                        }
                        while (it7.hasNext()) {
                            C4242g71 c4242g71 = (C4242g71) linkedHashMap8.get(((C0916Iu1) it7.next()).b);
                            if (c4242g71 == null) {
                                i4++;
                                if (str16.length() == 0) {
                                    str16 = "file nahi mili";
                                }
                            } else {
                                try {
                                    break;
                                } catch (Throwable th4) {
                                    th = th4;
                                    int i20 = i4;
                                }
                            }
                        }
                        R = str17;
                        arrayList = arrayList6;
                        c0812Hu12 = c0812Hu14;
                        str6 = str18;
                        it = it8;
                        arrayList.add(new C1124Ku1(c1020Ju12.a, i16, i4, str16));
                        File file2222 = W5.a;
                        W5.c("FACE share sent ok=" + i16 + " failed=" + i4);
                        linkedHashMap3 = linkedHashMap8;
                        if (it.hasNext()) {
                        }
                    }
                    i4 = i5;
                    while (it7.hasNext()) {
                    }
                    R = str17;
                    arrayList = arrayList6;
                    c0812Hu12 = c0812Hu14;
                    str6 = str18;
                    it = it8;
                    arrayList.add(new C1124Ku1(c1020Ju12.a, i16, i4, str16));
                    File file22222 = W5.a;
                    W5.c("FACE share sent ok=" + i16 + " failed=" + i4);
                    linkedHashMap3 = linkedHashMap8;
                    if (it.hasNext()) {
                    }
                }
                C5751m90 c5751m90 = C5751m90.a;
                if (!C5751m90.f()) {
                    return new C0188Bu1("Koi chehra save nahi hai, isliye photo me kisi ko pehchan ke bhej nahi sakti. Pehle 'mera chehra save karo', phir '<naam> ka chehra save karo' aur Faces me unka contact link karo.", "needs_input", false);
                }
                P80 p80 = Y80.a;
                if (!Y80.g(c0812Hu1.a)) {
                    Y80.c(c0812Hu1.a);
                    return new C0188Bu1("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                }
                LV lv2 = AbstractC7349sY.b;
                C0604Fu1 c0604Fu1 = new C0604Fu1(c0812Hu1, str3, i3, null);
                c0396Du1.Q = c0812Hu1;
                c0396Du1.R = str3;
                c0396Du1.S = str4;
                c0396Du1.b0 = z2;
                c0396Du1.e0 = 2;
                Object h2 = KX2.h(lv2, c0604Fu1, c0396Du1);
                if (h2 == enumC7579tT) {
                    return enumC7579tT;
                }
                c0812Hu12 = c0812Hu1;
                obj = h2;
                z3 = z2;
                linkedHashMap = (LinkedHashMap) obj;
                if (!linkedHashMap.isEmpty()) {
                }
            }
        }
        c0396Du1 = new C0396Du1(this, cs);
        Object obj4 = c0396Du1.c0;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c0396Du1.e0;
        String str82 = "error";
        if (i2 != 0) {
        }
        C5751m90 c5751m902 = C5751m90.a;
        if (!C5751m90.f()) {
        }
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.getmaya.android.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Mm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1297Mm extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C6906qm U;
    public final /* synthetic */ InterfaceC0543Ff0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1297Mm(Context context, C6906qm c6906qm, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c6906qm;
        this.V = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1297Mm) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1297Mm c1297Mm = new C1297Mm(this.T, this.U, this.V, cs);
        c1297Mm.S = obj;
        return c1297Mm;
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x04ea, code lost:
    
        if (r12 == 0) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x04ec, code lost:
    
        r1 = r12.y();
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x04f4, code lost:
    
        if (r1 != null) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x04f6, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04f8, code lost:
    
        r0 = new org.json.JSONObject(r1).optString(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x04f3, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x097e, code lost:
    
        if (r9 == null) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0980, code lost:
    
        r2 = r9.y();
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x0988, code lost:
    
        if (r2 != null) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x098a, code lost:
    
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x098c, code lost:
    
        r0 = new org.json.JSONObject(r2).optString("need");
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x0987, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0681, code lost:
    
        r2 = r28;
        defpackage.AbstractC0570Fm.a.clear();
        r1 = defpackage.W5.a;
        r5 = r48;
        r1 = r5.b;
        r4 = r5.c;
        r5 = r5.d;
        r10 = r0.length();
        r0 = new java.lang.StringBuilder();
        r0.append(r12);
        r0.append(r7);
        r0.append(" result=Done copy=");
        r0.append(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x06ab, code lost:
    
        r0.append(r27);
        r0.append(r1);
        r8 = r26;
        r0.append(r8);
        r0.append(r4);
        r0.append("@");
        r0.append(r5);
        r0.append(" bytes=");
        r0.append(r10);
        r0.append(" screen=");
        r0.append(r46);
        r0.append(r8);
        r0.append(r39);
        r0.append(" lowRam=");
        r0.append(r40);
        defpackage.W5.c(r0.toString());
        r0 = new defpackage.C0778Hm(1);
        r14.l(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0807  */
    /* JADX WARN: Type inference failed for: r0v116, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [YE1] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r15v12, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r1v128, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v27, types: [qm] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object obj2;
        Object c0986Jm;
        List list;
        File file;
        Object obj3;
        Throwable th;
        Object rk1;
        C1727Qp1 c1727Qp1;
        String str;
        String str2;
        String str3;
        Object obj4;
        String str4;
        File file2;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        File file3;
        boolean z;
        int i;
        Context context;
        C6906qm c6906qm;
        C4059fO1 c4059fO1;
        Context context2;
        C6906qm c6906qm2;
        Object next;
        C4059fO1 c4059fO12;
        Object next2;
        Object next3;
        Context context3;
        C6906qm c6906qm3;
        List d0;
        Object c0986Jm2;
        ?? r12;
        Context context4;
        C0986Jm c0986Jm3;
        int i2;
        String h;
        int i3;
        String h2;
        JK1 f;
        Throwable th2;
        Object obj5;
        Object rk12;
        Iterator it;
        List list2;
        Object obj6;
        String str5;
        Object obj7;
        Throwable th3;
        int i4;
        C4059fO1 c4059fO13;
        File file4;
        boolean z2;
        String str6;
        byte[] bArr;
        WindowMetrics maximumWindowMetrics;
        Rect bounds;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i5 = this.R;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return obj;
        }
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
        ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
        Context context5 = this.T;
        File file5 = new File(context5.getFilesDir(), "avatar_pack");
        C6906qm c6906qm4 = this.U;
        File file6 = new File(file5, c6906qm4.a);
        if (!file6.isDirectory() && !file6.mkdirs()) {
            return new C0986Jm(AbstractC8320wQ2.h(context5, R.string.shell_avatar_no_storage, new Object[0]), 0);
        }
        boolean z3 = c6906qm4.i;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.V;
        if (z3) {
            C0021Ae2 c0021Ae2 = C1401Nm.a;
            this.R = 1;
            String str7 = "x";
            String str8 = " ";
            String str9 = " copy=";
            C0767Hj0 c0767Hj0 = EnumC7155rm.R;
            EnumC7579tT enumC7579tT2 = enumC7579tT;
            File file7 = new File(file6, "idle.mp4");
            if (!file7.isFile() || file7.length() <= 0) {
                C3057bO1 c3057bO1 = C3057bO1.a;
                Context applicationContext = context5.getApplicationContext();
                WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
                String str10 = "empty body";
                if (Build.VERSION.SDK_INT >= 30) {
                    maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                    bounds = maximumWindowMetrics.getBounds();
                    c1727Qp1 = new C1727Qp1(Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()));
                } else {
                    Point point = new Point();
                    windowManager.getDefaultDisplay().getRealSize(point);
                    c1727Qp1 = new C1727Qp1(Integer.valueOf(point.x), Integer.valueOf(point.y));
                }
                int intValue = ((Number) c1727Qp1.N).intValue();
                int intValue2 = ((Number) c1727Qp1.O).intValue();
                String str11 = "zero bytes";
                if (applicationContext.getResources().getConfiguration().smallestScreenWidthDp < 600 && intValue > intValue2) {
                    intValue2 = intValue;
                    intValue = intValue2;
                }
                boolean a = AbstractC3211c03.a(applicationContext);
                List list3 = c6906qm4.j;
                U9 u9 = new U9(1, c3057bO1, C3057bO1.class, "supports", "supports(Lcom/getmaya/android/ui/avatar/video/SceneVariant;)Z", 0, 2);
                String str12 = "could not install";
                if (list3.isEmpty()) {
                    str = " copy=";
                    str2 = "x";
                    z = a;
                    i = intValue2;
                    obj4 = "licensed";
                    str4 = "need";
                    str3 = " ";
                    file3 = file6;
                    file2 = file7;
                    interfaceC0543Ff0 = interfaceC0543Ff02;
                    c4059fO12 = null;
                    c6906qm3 = c6906qm4;
                    context3 = context5;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj8 : list3) {
                        String str13 = str7;
                        String str14 = str8;
                        C4059fO1 c4059fO14 = (C4059fO1) obj8;
                        String str15 = str9;
                        if ((c4059fO14.c >= c4059fO14.b) == (intValue2 >= intValue)) {
                            arrayList.add(obj8);
                        }
                        str7 = str13;
                        str8 = str14;
                        str9 = str15;
                    }
                    str = str9;
                    str2 = str7;
                    str3 = str8;
                    boolean isEmpty = arrayList.isEmpty();
                    List list4 = arrayList;
                    if (isEmpty) {
                        list4 = list3;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj9 : list4) {
                        if (((Boolean) u9.l(obj9)).booleanValue()) {
                            arrayList2.add(obj9);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        if (it2.hasNext()) {
                            next3 = it2.next();
                            if (it2.hasNext()) {
                                C4059fO1 c4059fO15 = (C4059fO1) next3;
                                obj4 = "licensed";
                                str4 = "need";
                                long a2 = c4059fO15.a() * c4059fO15.d;
                                while (true) {
                                    Object next4 = it2.next();
                                    C4059fO1 c4059fO16 = (C4059fO1) next4;
                                    file2 = file7;
                                    interfaceC0543Ff0 = interfaceC0543Ff02;
                                    long a3 = c4059fO16.a() * c4059fO16.d;
                                    if (a2 > a3) {
                                        next3 = next4;
                                        a2 = a3;
                                    }
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    interfaceC0543Ff02 = interfaceC0543Ff0;
                                    file7 = file2;
                                }
                            } else {
                                obj4 = "licensed";
                                str4 = "need";
                                file2 = file7;
                                interfaceC0543Ff0 = interfaceC0543Ff02;
                            }
                        } else {
                            obj4 = "licensed";
                            str4 = "need";
                            file2 = file7;
                            interfaceC0543Ff0 = interfaceC0543Ff02;
                            next3 = null;
                        }
                        c4059fO12 = (C4059fO1) next3;
                        z = a;
                        i = intValue2;
                        file3 = file6;
                        c6906qm3 = c6906qm4;
                        context3 = context5;
                    } else {
                        obj4 = "licensed";
                        str4 = "need";
                        file2 = file7;
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        Collection collection = arrayList2;
                        if (a) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                Object next5 = it3.next();
                                if (((C4059fO1) next5).a() <= 1700) {
                                    arrayList3.add(next5);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                Iterator it4 = arrayList2.iterator();
                                if (!it4.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                Object next6 = it4.next();
                                if (it4.hasNext()) {
                                    int a4 = ((C4059fO1) next6).a();
                                    do {
                                        Object next7 = it4.next();
                                        int a5 = ((C4059fO1) next7).a();
                                        if (a4 > a5) {
                                            next6 = next7;
                                            a4 = a5;
                                        }
                                    } while (it4.hasNext());
                                }
                                collection = Collections.singletonList(next6);
                            } else {
                                collection = arrayList3;
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj10 : collection) {
                            C4059fO1 c4059fO17 = (C4059fO1) obj10;
                            if (c4059fO17.b >= intValue * 0.9d && c4059fO17.c >= intValue2 * 0.9d) {
                                arrayList4.add(obj10);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            Iterator it5 = arrayList4.iterator();
                            if (!it5.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            Object next8 = it5.next();
                            if (it5.hasNext()) {
                                long b = ((C4059fO1) next8).b();
                                do {
                                    Object next9 = it5.next();
                                    long b2 = ((C4059fO1) next9).b();
                                    if (b > b2) {
                                        next8 = next9;
                                        b = b2;
                                    }
                                } while (it5.hasNext());
                            }
                            c4059fO1 = (C4059fO1) next8;
                            z = a;
                            i = intValue2;
                            file3 = file6;
                            c6906qm2 = c6906qm4;
                            context2 = context5;
                        } else {
                            Iterator it6 = collection.iterator();
                            if (!it6.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            Object next10 = it6.next();
                            if (it6.hasNext()) {
                                C4059fO1 c4059fO18 = (C4059fO1) next10;
                                double d = intValue;
                                file3 = file6;
                                double d2 = intValue2;
                                Object obj11 = next10;
                                double max = Math.max(d / c4059fO18.b, d2 / c4059fO18.c);
                                C6906qm c6906qm5 = c6906qm4;
                                Context context6 = context5;
                                while (true) {
                                    Object next11 = it6.next();
                                    C4059fO1 c4059fO19 = (C4059fO1) next11;
                                    z = a;
                                    i = intValue2;
                                    double max2 = Math.max(d / c4059fO19.b, d2 / c4059fO19.c);
                                    if (Double.compare(max, max2) > 0) {
                                        max = max2;
                                        obj11 = next11;
                                    }
                                    if (!it6.hasNext()) {
                                        break;
                                    }
                                    int i6 = intValue;
                                    max = max;
                                    obj4 = obj4;
                                    intValue2 = i;
                                    a = z;
                                    str11 = str11;
                                    file3 = file3;
                                    c6906qm5 = c6906qm5;
                                    str4 = str4;
                                    intValue = i6;
                                    str10 = str10;
                                    it6 = it6;
                                    context6 = context6;
                                    list3 = list3;
                                    str2 = str2;
                                    str3 = str3;
                                }
                                next10 = obj11;
                                c6906qm = c6906qm5;
                                context = context6;
                            } else {
                                z = a;
                                i = intValue2;
                                file3 = file6;
                                c6906qm = c6906qm4;
                                context = context5;
                            }
                            c4059fO1 = (C4059fO1) next10;
                            c6906qm2 = c6906qm;
                            context2 = context;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj12 : collection) {
                            C4059fO1 c4059fO110 = (C4059fO1) obj12;
                            if (c4059fO110.b == c4059fO1.b && c4059fO110.c == c4059fO1.c) {
                                arrayList5.add(obj12);
                            }
                        }
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it7 = arrayList5.iterator();
                        while (it7.hasNext()) {
                            Object next12 = it7.next();
                            if (((C4059fO1) next12).d <= 60) {
                                arrayList6.add(next12);
                            }
                        }
                        Iterator it8 = arrayList6.iterator();
                        if (it8.hasNext()) {
                            next = it8.next();
                            if (it8.hasNext()) {
                                int i7 = ((C4059fO1) next).d;
                                while (true) {
                                    Object next13 = it8.next();
                                    int i8 = ((C4059fO1) next13).d;
                                    if (i7 < i8) {
                                        next = next13;
                                        i7 = i8;
                                    }
                                    if (!it8.hasNext()) {
                                        break;
                                    }
                                    enumC7579tT2 = enumC7579tT2;
                                    it8 = it8;
                                    obj4 = obj4;
                                    intValue = intValue;
                                    str12 = str12;
                                    next = next;
                                }
                            }
                        } else {
                            next = null;
                        }
                        c4059fO12 = (C4059fO1) next;
                        c6906qm3 = c6906qm2;
                        context3 = context2;
                        if (c4059fO12 == null) {
                            Iterator it9 = arrayList5.iterator();
                            if (it9.hasNext()) {
                                next2 = it9.next();
                                if (it9.hasNext()) {
                                    int i9 = ((C4059fO1) next2).d;
                                    do {
                                        Object next14 = it9.next();
                                        int i10 = ((C4059fO1) next14).d;
                                        if (i9 > i10) {
                                            next2 = next14;
                                            i9 = i10;
                                        }
                                    } while (it9.hasNext());
                                }
                            } else {
                                next2 = null;
                            }
                            c4059fO12 = (C4059fO1) next2;
                            c6906qm3 = c6906qm2;
                            context3 = context2;
                        }
                    }
                }
                if (c4059fO12 == null) {
                    d0 = H30.N;
                } else {
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj13 : list3) {
                        C4059fO1 c4059fO111 = (C4059fO1) obj13;
                        if (!TX2.b(c4059fO111, c4059fO12)) {
                            if ((c4059fO111.c >= c4059fO111.b) == (c4059fO12.c >= c4059fO12.b) && c4059fO111.b() <= c4059fO12.b()) {
                                arrayList7.add(obj13);
                            }
                        }
                    }
                    d0 = SK.d0(SK.k0(arrayList7, new C7107ra(new C8403wl1(19), 29)), Collections.singletonList(c4059fO12));
                }
                File file8 = new File(file3, "idle.part");
                Iterator it10 = d0.iterator();
                ?? r2 = c6906qm3;
                Context context7 = context3;
                while (true) {
                    boolean hasNext = it10.hasNext();
                    String str16 = "AVATAR scene ";
                    String str17 = r2.a;
                    if (!hasNext) {
                        File file9 = W5.a;
                        W5.c("AVATAR scene " + str17 + " result=Failed no copy on the server tried=" + d0.size());
                        c0986Jm2 = new C0986Jm(AbstractC8320wQ2.h(context7, R.string.shell_avatar_wallpaper_unavailable, new Object[0]), 0);
                        interfaceC0543Ff0.l(c0986Jm2);
                        break;
                    }
                    C4059fO1 c4059fO112 = (C4059fO1) it10.next();
                    AbstractC3599dY2.d(h());
                    String str18 = c4059fO112.a;
                    String str19 = c4059fO112.f;
                    InterfaceC0543Ff0 interfaceC0543Ff03 = interfaceC0543Ff0;
                    interfaceC0543Ff03.l(new C0882Im(0, 1, 0, str18));
                    try {
                        f = ((C0868Ii1) C1401Nm.a.getValue()).b(C1401Nm.a(context7, r2, str18)).f();
                        int i11 = f.Q;
                        r12 = 404;
                        try {
                            if (i11 == 404) {
                                i4 = intValue;
                                list2 = d0;
                                c4059fO13 = c4059fO112;
                                r12 = "AVATAR scene ";
                                context4 = context7;
                                obj7 = obj4;
                                str5 = str4;
                                file4 = file2;
                                z2 = false;
                                obj6 = r2;
                                it = it10;
                            } else {
                                ?? r122 = f.T;
                                try {
                                    if (i11 == 402) {
                                        try {
                                            break;
                                        } catch (Throwable th4) {
                                            rk12 = new RK1(th4);
                                        }
                                    } else {
                                        String str20 = str4;
                                        Object obj14 = obj4;
                                        it = it10;
                                        try {
                                            try {
                                                if (!f.c()) {
                                                    throw new IOException("HTTP " + i11);
                                                }
                                                if (r122 == 0) {
                                                    throw new IOException(str10);
                                                }
                                                list2 = d0;
                                                obj6 = r2;
                                                long j = c4059fO112.e;
                                                long g = j > 0 ? j : r122.g();
                                                str5 = str20;
                                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                obj7 = obj14;
                                                FileOutputStream fileOutputStream = new FileOutputStream(file8);
                                                context4 = context7;
                                                try {
                                                    byte[] bArr2 = new byte[65536];
                                                    InputStream c = r122.c();
                                                    i4 = intValue;
                                                    long j2 = 0;
                                                    int i12 = 0;
                                                    while (true) {
                                                        int read = c.read(bArr2);
                                                        if (read < 0) {
                                                            break;
                                                        }
                                                        InputStream inputStream = c;
                                                        try {
                                                            fileOutputStream.write(bArr2, 0, read);
                                                            messageDigest.update(bArr2, 0, read);
                                                            C4059fO1 c4059fO113 = c4059fO112;
                                                            str6 = str16;
                                                            j2 += read;
                                                            if (g > 0) {
                                                                try {
                                                                    int l = BU2.l((int) ((100 * j2) / g), 0, 100);
                                                                    if (l >= i12 + 2) {
                                                                        AbstractC3599dY2.d(h());
                                                                        bArr = bArr2;
                                                                        interfaceC0543Ff03.l(new C0882Im(0, 1, l, str18));
                                                                        i12 = l;
                                                                        str16 = str6;
                                                                        c = inputStream;
                                                                        c4059fO112 = c4059fO113;
                                                                        bArr2 = bArr;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    th3 = th;
                                                                    context7 = str3;
                                                                    r2 = str;
                                                                    r122 = str6;
                                                                    try {
                                                                        throw th3;
                                                                    } catch (Throwable th6) {
                                                                        PZ2.s(fileOutputStream, th3);
                                                                        throw th6;
                                                                    }
                                                                }
                                                            }
                                                            bArr = bArr2;
                                                            str16 = str6;
                                                            c = inputStream;
                                                            c4059fO112 = c4059fO113;
                                                            bArr2 = bArr;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            str6 = str16;
                                                        }
                                                    }
                                                    c4059fO13 = c4059fO112;
                                                    r122 = str16;
                                                    try {
                                                        PZ2.s(fileOutputStream, null);
                                                        if (file8.length() <= 0) {
                                                            throw new IOException(str11);
                                                        }
                                                        if (j > 0) {
                                                            try {
                                                                if (file8.length() != j) {
                                                                    throw new IOException("size " + file8.length() + " is not " + j);
                                                                }
                                                            } catch (Throwable th8) {
                                                                th2 = th8;
                                                                obj5 = r122;
                                                                context7 = str3;
                                                                r2 = str;
                                                                r12 = obj5;
                                                                try {
                                                                    throw th2;
                                                                } finally {
                                                                    PZ2.s(f, th2);
                                                                }
                                                            }
                                                        }
                                                        if (str19.length() > 0 && !AbstractC6140ni.y(messageDigest.digest(), "", null, null, C2085Ub.r0, 30).equals(str19)) {
                                                            throw new IOException("not the file the catalogue lists");
                                                        }
                                                        file4 = file2;
                                                        if (!file8.renameTo(file4)) {
                                                            throw new IOException(str12);
                                                        }
                                                        z2 = true;
                                                        r12 = r122;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        context7 = str3;
                                                        r2 = str;
                                                        th2 = th;
                                                        r2 = r2;
                                                        r12 = r122;
                                                        context7 = context7;
                                                        throw th2;
                                                    }
                                                } catch (Throwable th10) {
                                                    r122 = str16;
                                                    context7 = str3;
                                                    r2 = str;
                                                    th3 = th10;
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                th2 = th;
                                                r2 = r2;
                                                r12 = r122;
                                                context7 = context7;
                                                throw th2;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            r122 = "AVATAR scene ";
                                            context4 = context7;
                                        }
                                    }
                                } catch (Throwable th13) {
                                    th2 = th13;
                                    obj5 = "AVATAR scene ";
                                    context4 = context7;
                                }
                            }
                        } catch (Throwable th14) {
                            th = th14;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        r12 = "AVATAR scene ";
                        context4 = context7;
                    }
                    try {
                        PZ2.s(f, null);
                        if (z2) {
                            break;
                        }
                        try {
                            File file10 = W5.a;
                            ?? sb = new StringBuilder();
                            sb.append(r12);
                            sb.append(str17);
                            r2 = str;
                            try {
                                sb.append(r2);
                                sb.append(str18);
                                sb.append(" not on the server, trying the next");
                                W5.c(sb.toString());
                                file2 = file4;
                                str = r2;
                                it10 = it;
                                r2 = obj6;
                                d0 = list2;
                                obj4 = obj7;
                                str4 = str5;
                                context7 = context4;
                                intValue = i4;
                                interfaceC0543Ff0 = interfaceC0543Ff03;
                            } catch (Throwable th16) {
                                th = th16;
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            r2 = str;
                        }
                        th = th16;
                        context7 = str3;
                    } catch (Throwable th18) {
                        th = th18;
                        context7 = str3;
                        r2 = str;
                        file8.delete();
                        if (!(th instanceof CancellationException)) {
                        }
                    }
                    file8.delete();
                    if (!(th instanceof CancellationException)) {
                        throw th;
                    }
                    if (th instanceof C0674Gm) {
                        File file11 = W5.a;
                        StringBuilder g2 = AbstractC8232w42.g(r12, str17, " NEEDS_PURCHASE promax=");
                        boolean z4 = th.N;
                        g2.append(z4);
                        W5.c(g2.toString());
                        if (z4) {
                            i3 = 0;
                            h2 = AbstractC8320wQ2.h(context4, R.string.shell_avatar_wallpaper_promax, new Object[0]);
                        } else {
                            i3 = 0;
                            h2 = AbstractC8320wQ2.h(context4, R.string.shell_avatar_wallpaper_full, new Object[0]);
                        }
                        c0986Jm3 = new C0986Jm(h2, i3);
                        interfaceC0543Ff03.l(c0986Jm3);
                    } else {
                        Context context8 = context4;
                        File file12 = W5.a;
                        String simpleName = th.getClass().getSimpleName();
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        String p0 = AbstractC1564Pa2.p0(60, message);
                        ?? o = AbstractC8195vw.o(r12, str17, r2, str18, " failed: ");
                        o.append(simpleName);
                        o.append(context7);
                        o.append(p0);
                        W5.c(o.toString());
                        if (th instanceof IOException) {
                            i2 = 0;
                            h = AbstractC8320wQ2.h(context8, R.string.shell_avatar_download_failed_net, new Object[0]);
                        } else {
                            i2 = 0;
                            h = AbstractC8320wQ2.h(context8, R.string.shell_avatar_download_failed, new Object[0]);
                        }
                        c0986Jm3 = new C0986Jm(h, i2);
                        interfaceC0543Ff03.l(c0986Jm3);
                    }
                    c0986Jm2 = c0986Jm3;
                }
            } else {
                c0986Jm2 = new C0778Hm(1);
                interfaceC0543Ff02.l(c0986Jm2);
            }
            EnumC7579tT enumC7579tT3 = enumC7579tT2;
            return c0986Jm2 == enumC7579tT3 ? enumC7579tT3 : c0986Jm2;
        }
        obj2 = "licensed";
        File file13 = file6;
        String str21 = " NEEDS_PURCHASE promax=";
        String str22 = "HTTP ";
        List singletonList = c6906qm4.h ? Collections.singletonList(EnumC7155rm.Z) : AbstractC1194Lm.a;
        Iterator it11 = singletonList.iterator();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            boolean hasNext2 = it11.hasNext();
            String str23 = str21;
            String str24 = c6906qm4.a;
            if (!hasNext2) {
                if (AbstractC0570Fm.e(AbstractC0570Fm.d(context5, c6906qm4))) {
                    AbstractC0570Fm.a.clear();
                    c0986Jm = new C0778Hm(i14);
                } else {
                    c0986Jm = new C0986Jm(AbstractC8320wQ2.h(context5, R.string.shell_avatar_character_unavailable, new Object[0]), i14);
                }
                File file14 = W5.a;
                StringBuilder o2 = AbstractC8195vw.o("AVATAR download ", str24, " result=", c0986Jm.getClass().getSimpleName(), " installed=");
                AbstractC8195vw.x(o2, i14, " new=", i15, " wp=");
                o2.append(c6906qm4.h);
                W5.c(o2.toString());
                interfaceC0543Ff02.l(c0986Jm);
                return c0986Jm;
            }
            int i16 = i13 + 1;
            Iterator it12 = it11;
            EnumC7155rm enumC7155rm = (EnumC7155rm) it11.next();
            AbstractC3599dY2.d(interfaceC7329sT.i());
            InterfaceC7329sT interfaceC7329sT2 = interfaceC7329sT;
            String str25 = str22;
            File file15 = new File(file13, AbstractC5894mj.j(enumC7155rm.N, ".mp4"));
            if (!file15.isFile() || file15.length() <= 0) {
                int size = singletonList.size();
                String str26 = enumC7155rm.N;
                list = singletonList;
                interfaceC0543Ff02.l(new C0882Im(i13, size, -1, str26));
                File file16 = new File(file13, str26.concat(".part"));
                try {
                    C0021Ae2 c0021Ae22 = C1401Nm.a;
                    JK1 f2 = ((C0868Ii1) C1401Nm.a.getValue()).b(C1401Nm.a(context5, c6906qm4, str26)).f();
                    int i17 = f2.Q;
                    if (i17 == 404) {
                        file = file13;
                        obj3 = obj2;
                        th = null;
                    } else {
                        YE1 ye1 = f2.T;
                        file = file13;
                        if (i17 == 402) {
                            try {
                                break;
                            } catch (Throwable th19) {
                                rk1 = new RK1(th19);
                            }
                        } else {
                            try {
                                obj3 = obj2;
                                if (!f2.c()) {
                                    throw new IOException(str25 + i17);
                                }
                                if (ye1 == null) {
                                    throw new IOException("empty body");
                                }
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file16);
                                try {
                                    TX2.d(ye1.c(), fileOutputStream2);
                                    PZ2.s(fileOutputStream2, null);
                                    if (file16.length() <= 0) {
                                        throw new IOException("zero bytes");
                                    }
                                    if (!file16.renameTo(file15)) {
                                        throw new IOException("could not install");
                                    }
                                    i14++;
                                    i15++;
                                    th = null;
                                } finally {
                                }
                            } catch (Throwable th20) {
                                try {
                                    throw th20;
                                } catch (Throwable th21) {
                                    PZ2.s(f2, th20);
                                    throw th21;
                                }
                            }
                        }
                    }
                } catch (Throwable th22) {
                    file16.delete();
                    if (th22 instanceof CancellationException) {
                        throw th22;
                    }
                    if (!(th22 instanceof C0674Gm)) {
                        File file17 = W5.a;
                        AbstractC8195vw.y(AbstractC8195vw.o("AVATAR download ", str24, " clip=", str26, " failed: "), th22.getClass().getSimpleName());
                        C0986Jm c0986Jm4 = new C0986Jm(th22 instanceof IOException ? AbstractC8320wQ2.h(context5, R.string.shell_avatar_download_failed_net, new Object[0]) : AbstractC8320wQ2.h(context5, R.string.shell_avatar_download_failed, new Object[0]), i14);
                        interfaceC0543Ff02.l(c0986Jm4);
                        return c0986Jm4;
                    }
                    File file18 = W5.a;
                    StringBuilder g3 = AbstractC8232w42.g("AVATAR download ", str24, str23);
                    boolean z5 = th22.N;
                    g3.append(z5);
                    g3.append(" installed=");
                    g3.append(i14);
                    W5.c(g3.toString());
                    C0986Jm c0986Jm5 = new C0986Jm(z5 ? AbstractC8320wQ2.h(context5, R.string.shell_avatar_character_promax, new Object[0]) : AbstractC8320wQ2.h(context5, R.string.shell_avatar_character_full, new Object[0]), i14);
                    interfaceC0543Ff02.l(c0986Jm5);
                    return c0986Jm5;
                }
            } else {
                i14++;
                list = singletonList;
                file = file13;
                obj3 = obj2;
            }
            obj2 = obj3;
            i13 = i16;
            interfaceC7329sT = interfaceC7329sT2;
            it11 = it12;
            singletonList = list;
            str21 = str23;
            str22 = str25;
            file13 = file;
        }
        String str27 = (String) (rk12 instanceof RK1 ? null : rk12);
        if (str27 == null) {
            str27 = "";
        }
        throw new C0674Gm(!str27.equals(obj4));
        String str28 = (String) (rk1 instanceof RK1 ? null : rk1);
        if (str28 == null) {
            str28 = "";
        }
        throw new C0674Gm(!str28.equals(obj2));
    }
}

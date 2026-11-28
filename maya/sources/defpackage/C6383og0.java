package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: og0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6383og0 {
    public static final C6383og0 a = new Object();
    public static final M92 b;
    public static final ME1 c;
    public static final AS d;
    public static volatile F82 e;
    public static final ArrayList f;
    public static final Object g;

    /* JADX WARN: Type inference failed for: r0v0, types: [og0, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(C5132jg0.a);
        b = b2;
        c = new ME1(b2);
        d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
        f = new ArrayList();
        g = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0311 -> B:10:0x0312). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Context context, CS cs) {
        C5883mg0 c5883mg0;
        int i;
        C5883mg0 c5883mg02;
        List list;
        String str;
        List list2;
        Context context2;
        HashMap hashMap;
        D70 d70;
        int i2;
        Iterator it;
        int i3;
        F82 f82;
        Object rk1;
        C1617Po e2;
        int i4;
        if (cs instanceof C5883mg0) {
            C5883mg0 c5883mg03 = (C5883mg0) cs;
            int i5 = c5883mg03.Z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c5883mg03.Z = i5 - Integer.MIN_VALUE;
                c5883mg0 = c5883mg03;
                Object obj = c5883mg0.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5883mg0.Z;
                if (i != 0) {
                    LX2.c(obj);
                    int i6 = Build.VERSION.SDK_INT;
                    if (!(i6 < 34 ? !(i6 < 33 ? RQ2.b(context, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(context, "android.permission.READ_MEDIA_IMAGES") != 0) : RQ2.b(context, "android.permission.READ_MEDIA_IMAGES") == 0 || RQ2.b(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                        return e(EnumC4381gg0.N);
                    }
                    C5751m90 c5751m90 = C5751m90.a;
                    C5751m90.e(context);
                    ArrayList c2 = C5751m90.c();
                    if (c2.isEmpty()) {
                        return e(EnumC4381gg0.P);
                    }
                    D70 b2 = D70.m.b(context);
                    if (b2 == null) {
                        Y80.c(context);
                        return e(EnumC4381gg0.O);
                    }
                    String g2 = HR2.g(c2);
                    C3629dg0 h = QJ2.h(context);
                    if (!TX2.b(h.a, "yunet640-sfacew8-v1")) {
                        h = new C3629dg0("yunet640-sfacew8-v1", I30.N);
                    }
                    ArrayList c3 = JR2.c(context, 1500);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = c3.iterator();
                    C5883mg0 c5883mg04 = c5883mg0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        C4130fg0 c4130fg0 = (C4130fg0) next;
                        C5883mg0 c5883mg05 = c5883mg04;
                        C3879eg0 c3879eg0 = (C3879eg0) h.b.get(new Long(c4130fg0.a));
                        long j = c4130fg0.d;
                        if (c3879eg0 == null || c3879eg0.a != j || !TX2.b(c3879eg0.b, g2)) {
                            arrayList.add(next);
                        }
                        c5883mg04 = c5883mg05;
                    }
                    C5883mg0 c5883mg06 = c5883mg04;
                    HashMap hashMap2 = new HashMap(h.b);
                    ArrayList arrayList2 = new ArrayList(UK.t(c3, 10));
                    Iterator it3 = c3.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new Long(((C4130fg0) it3.next()).a));
                    }
                    hashMap2.keySet().retainAll(SK.o0(arrayList2));
                    File file = W5.a;
                    W5.c("FACE gallery scan start todo=" + arrayList.size() + "/" + c3.size());
                    M92 m92 = b;
                    C5383kg0 c5383kg0 = new C5383kg0(0, arrayList.size());
                    m92.getClass();
                    m92.j(null, c5383kg0);
                    Iterator it4 = arrayList.iterator();
                    c5883mg02 = c5883mg06;
                    list = c2;
                    str = g2;
                    list2 = arrayList;
                    context2 = context;
                    hashMap = hashMap2;
                    d70 = b2;
                    i2 = 0;
                    it = it4;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c5883mg0.X;
                    it = c5883mg0.W;
                    hashMap = c5883mg0.V;
                    list2 = c5883mg0.U;
                    str = c5883mg0.T;
                    d70 = c5883mg0.S;
                    list = c5883mg0.R;
                    Context context3 = c5883mg0.Q;
                    LX2.c(obj);
                    context2 = context3;
                    C5883mg0 c5883mg07 = c5883mg0;
                    c5883mg02 = c5883mg07;
                    if (it.hasNext()) {
                        Object next2 = it.next();
                        int i7 = i2 + 1;
                        if (i2 < 0) {
                            TK.s();
                            throw null;
                        }
                        C4130fg0 c4130fg02 = (C4130fg0) next2;
                        if (!AbstractC5815mP0.d(d) || ((f82 = e) != null && !f82.c())) {
                            C3629dg0 c3629dg0 = new C3629dg0("yunet640-sfacew8-v1", hashMap);
                            synchronized (QJ2.a) {
                                try {
                                    QJ2.b = c3629dg0;
                                    File parentFile = new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json").getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    AbstractC4084fU2.j(new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json"), HR2.f(c3629dg0));
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return new C4882ig0(EnumC4381gg0.R);
                        }
                        if (i2 % 20 == 0 && 1 <= (i4 = (e2 = AbstractC3587dV2.e(context2)).a) && i4 < 20 && !e2.a()) {
                            C3629dg0 c3629dg02 = new C3629dg0("yunet640-sfacew8-v1", hashMap);
                            synchronized (QJ2.a) {
                                try {
                                    QJ2.b = c3629dg02;
                                    File parentFile2 = new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json").getParentFile();
                                    if (parentFile2 != null) {
                                        parentFile2.mkdirs();
                                    }
                                    AbstractC4084fU2.j(new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json"), HR2.f(c3629dg02));
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return e(EnumC4381gg0.Q);
                        }
                        try {
                        } catch (Throwable th3) {
                            rk1 = new RK1(th3);
                        }
                        Bitmap o = C8356wZ2.o(context2, c4130fg02.b, 1024);
                        if (o == null) {
                            rk1 = H30.N;
                        } else {
                            try {
                                ArrayList b3 = D70.b(d70, o, list);
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it5 = b3.iterator();
                                while (it5.hasNext()) {
                                    Object next3 = it5.next();
                                    Iterator it6 = it5;
                                    if (((C70) next3).b.a == M80.N) {
                                        arrayList3.add(next3);
                                    }
                                    it5 = it6;
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it7 = arrayList3.iterator();
                                while (it7.hasNext()) {
                                    N80 n80 = ((C70) it7.next()).b.b;
                                    String str2 = n80 != null ? n80.a : null;
                                    if (str2 != null) {
                                        arrayList4.add(str2);
                                    }
                                }
                                rk1 = SK.E(arrayList4);
                                o.recycle();
                            } catch (Throwable th4) {
                                o.recycle();
                                throw th4;
                            }
                        }
                        Object obj2 = H30.N;
                        if (rk1 instanceof RK1) {
                            rk1 = obj2;
                        }
                        hashMap.put(new Long(c4130fg02.a), new C3879eg0(c4130fg02.d, str, (List) rk1));
                        M92 m922 = b;
                        C5383kg0 c5383kg02 = new C5383kg0(i7, list2.size());
                        m922.getClass();
                        m922.j(null, c5383kg02);
                        if (i7 % 25 == 0) {
                            C3629dg0 c3629dg03 = new C3629dg0("yunet640-sfacew8-v1", hashMap);
                            synchronized (QJ2.a) {
                                try {
                                    QJ2.b = c3629dg03;
                                    File parentFile3 = new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json").getParentFile();
                                    if (parentFile3 != null) {
                                        parentFile3.mkdirs();
                                    }
                                    AbstractC4084fU2.j(new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json"), HR2.f(c3629dg03));
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        }
                        c5883mg02.Q = context2;
                        c5883mg02.R = list;
                        c5883mg02.S = d70;
                        c5883mg02.T = str;
                        c5883mg02.U = list2;
                        c5883mg02.V = hashMap;
                        c5883mg02.W = it;
                        c5883mg02.X = i7;
                        c5883mg02.Z = 1;
                        if (HU2.d(c5883mg02) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i2 = i7;
                        c5883mg07 = c5883mg02;
                        c5883mg02 = c5883mg07;
                        if (it.hasNext()) {
                            C3629dg0 c3629dg04 = new C3629dg0("yunet640-sfacew8-v1", hashMap);
                            synchronized (QJ2.a) {
                                try {
                                    QJ2.b = c3629dg04;
                                    File parentFile4 = new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json").getParentFile();
                                    if (parentFile4 != null) {
                                        parentFile4.mkdirs();
                                    }
                                    AbstractC4084fU2.j(new File(context2.getApplicationContext().getFilesDir(), "faces/gallery_index.json"), HR2.f(c3629dg04));
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                            int size = list2.size();
                            Collection values = hashMap.values();
                            if (values.isEmpty()) {
                                i3 = 0;
                            } else {
                                Iterator it8 = values.iterator();
                                i3 = 0;
                                while (it8.hasNext()) {
                                    if ((!((C3879eg0) it8.next()).c.isEmpty()) && (i3 = i3 + 1) < 0) {
                                        TK.r();
                                        throw null;
                                    }
                                }
                            }
                            C4632hg0 c4632hg0 = new C4632hg0(size, i3);
                            File file2 = W5.a;
                            W5.c("FACE gallery scan done scanned=" + size + " withPeople=" + i3);
                            M92 m923 = b;
                            m923.getClass();
                            m923.j(null, c4632hg0);
                            return c4632hg0;
                        }
                    }
                }
            }
        }
        c5883mg0 = new DS(cs);
        Object obj3 = c5883mg0.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5883mg0.Z;
        if (i != 0) {
        }
    }

    public static void b() {
        F82 f82;
        synchronized (g) {
            f82 = e;
            e = null;
        }
        if (f82 != null) {
            f82.g(null);
        }
        M92 m92 = b;
        if (m92.getValue() instanceof C5383kg0) {
            C4882ig0 c4882ig0 = new C4882ig0(EnumC4381gg0.R);
            m92.getClass();
            m92.j(null, c4882ig0);
            c((InterfaceC5633lg0) m92.getValue());
        }
    }

    public static void c(InterfaceC5633lg0 interfaceC5633lg0) {
        List q0;
        synchronized (g) {
            ArrayList arrayList = f;
            q0 = SK.q0(arrayList);
            arrayList.clear();
        }
        Iterator it = q0.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0543Ff0) it.next()).l(interfaceC5633lg0);
            } catch (Throwable unused) {
            }
        }
    }

    public static int d(Context context) {
        C5751m90 c5751m90 = C5751m90.a;
        ArrayList c2 = C5751m90.c();
        int i = 0;
        if (c2.isEmpty()) {
            return 0;
        }
        String g2 = HR2.g(c2);
        C3629dg0 h = QJ2.h(context);
        ArrayList c3 = JR2.c(context, 1500);
        if (!c3.isEmpty()) {
            Iterator it = c3.iterator();
            while (it.hasNext()) {
                C4130fg0 c4130fg0 = (C4130fg0) it.next();
                C3879eg0 c3879eg0 = (C3879eg0) h.b.get(Long.valueOf(c4130fg0.a));
                if (c3879eg0 == null || c3879eg0.a != c4130fg0.d || !TX2.b(c3879eg0.b, g2) || !TX2.b(h.a, "yunet640-sfacew8-v1")) {
                    i++;
                    if (i < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
        }
        return i;
    }

    public static final C4882ig0 e(EnumC4381gg0 enumC4381gg0) {
        C4882ig0 c4882ig0 = new C4882ig0(enumC4381gg0);
        M92 m92 = b;
        m92.getClass();
        m92.j(null, c4882ig0);
        return c4882ig0;
    }

    public static void f(Context context, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Context applicationContext = context.getApplicationContext();
        synchronized (g) {
            f.add(interfaceC0543Ff0);
            F82 f82 = e;
            if (f82 == null || !f82.c()) {
                e = KX2.d(d, null, 0, new C6133ng0(applicationContext, null), 3);
            }
        }
    }
}

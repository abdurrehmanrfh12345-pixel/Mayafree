package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class VJ2 {
    public static final Object a = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00eb A[Catch: all -> 0x003f, LOOP:0: B:26:0x00e5->B:28:0x00eb, LOOP_END, TryCatch #1 {all -> 0x003f, blocks: (B:4:0x0005, B:8:0x0044, B:9:0x004b, B:11:0x0055, B:18:0x009f, B:21:0x00a6, B:22:0x00ab, B:25:0x00d6, B:26:0x00e5, B:28:0x00eb, B:30:0x00fb, B:31:0x010c, B:33:0x0112, B:35:0x0122, B:36:0x0132, B:38:0x0138, B:39:0x0146, B:41:0x014c, B:45:0x015b, B:48:0x015f, B:51:0x0163, B:56:0x016e, B:67:0x0177, B:72:0x00c7, B:75:0x0099, B:79:0x0019, B:80:0x0025, B:82:0x002b, B:17:0x005e), top: B:3:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0112 A[Catch: all -> 0x003f, LOOP:1: B:31:0x010c->B:33:0x0112, LOOP_END, TryCatch #1 {all -> 0x003f, blocks: (B:4:0x0005, B:8:0x0044, B:9:0x004b, B:11:0x0055, B:18:0x009f, B:21:0x00a6, B:22:0x00ab, B:25:0x00d6, B:26:0x00e5, B:28:0x00eb, B:30:0x00fb, B:31:0x010c, B:33:0x0112, B:35:0x0122, B:36:0x0132, B:38:0x0138, B:39:0x0146, B:41:0x014c, B:45:0x015b, B:48:0x015f, B:51:0x0163, B:56:0x016e, B:67:0x0177, B:72:0x00c7, B:75:0x0099, B:79:0x0019, B:80:0x0025, B:82:0x002b, B:17:0x005e), top: B:3:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0138 A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:4:0x0005, B:8:0x0044, B:9:0x004b, B:11:0x0055, B:18:0x009f, B:21:0x00a6, B:22:0x00ab, B:25:0x00d6, B:26:0x00e5, B:28:0x00eb, B:30:0x00fb, B:31:0x010c, B:33:0x0112, B:35:0x0122, B:36:0x0132, B:38:0x0138, B:39:0x0146, B:41:0x014c, B:45:0x015b, B:48:0x015f, B:51:0x0163, B:56:0x016e, B:67:0x0177, B:72:0x00c7, B:75:0x0099, B:79:0x0019, B:80:0x0025, B:82:0x002b, B:17:0x005e), top: B:3:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7 A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:4:0x0005, B:8:0x0044, B:9:0x004b, B:11:0x0055, B:18:0x009f, B:21:0x00a6, B:22:0x00ab, B:25:0x00d6, B:26:0x00e5, B:28:0x00eb, B:30:0x00fb, B:31:0x010c, B:33:0x0112, B:35:0x0122, B:36:0x0132, B:38:0x0138, B:39:0x0146, B:41:0x014c, B:45:0x015b, B:48:0x015f, B:51:0x0163, B:56:0x016e, B:67:0x0177, B:72:0x00c7, B:75:0x0099, B:79:0x0019, B:80:0x0025, B:82:0x002b, B:17:0x005e), top: B:3:0x0005, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long a(Context context, String str, String str2, String str3, byte[] bArr) {
        Long valueOf;
        long max;
        String str4;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Object obj;
        String str5;
        Object rk1;
        synchronized (a) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                List c = c(context);
                Iterator it4 = c.iterator();
                if (it4.hasNext()) {
                    valueOf = Long.valueOf(((C7958uz0) it4.next()).a);
                    while (it4.hasNext()) {
                        Long valueOf2 = Long.valueOf(((C7958uz0) it4.next()).a);
                        if (valueOf.compareTo(valueOf2) < 0) {
                            valueOf = valueOf2;
                        }
                    }
                } else {
                    valueOf = null;
                }
                max = Math.max(currentTimeMillis, (valueOf != null ? valueOf.longValue() : 0L) + 1);
                if (bArr != null) {
                    if (!(bArr.length == 0)) {
                        try {
                            File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                            file.mkdirs();
                            File file2 = new File(file, "photos");
                            file2.mkdirs();
                            File file3 = new File(file2, max + ".jpg");
                            AbstractC1250Ma0.n(file3, bArr);
                            rk1 = file3.getAbsolutePath();
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = "";
                        }
                        str4 = (String) rk1;
                        ArrayList e0 = SK.e0(new C7958uz0(max, currentTimeMillis, str, str2, str3, str4), c);
                        ArrayList m0 = e0.size() > 60 ? e0 : SK.m0(60, SK.k0(e0, new IT(27)));
                        ArrayList arrayList = new ArrayList(UK.t(c, 10));
                        it = c.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(((C7958uz0) it.next()).a));
                        }
                        Set t0 = SK.t0(arrayList);
                        ArrayList arrayList2 = new ArrayList(UK.t(m0, 10));
                        it2 = m0.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Long.valueOf(((C7958uz0) it2.next()).a));
                        }
                        it3 = AbstractC7835uU1.e(t0, SK.t0(arrayList2)).iterator();
                        while (it3.hasNext()) {
                            long longValue = ((Number) it3.next()).longValue();
                            Iterator it5 = c.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it5.next();
                                if (((C7958uz0) obj).a == longValue) {
                                    break;
                                }
                            }
                            C7958uz0 c7958uz0 = (C7958uz0) obj;
                            if (c7958uz0 != null && (str5 = c7958uz0.f) != null) {
                                if (!(!AbstractC2396Xa2.p(str5))) {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    new File(str5).delete();
                                }
                            }
                        }
                        File file4 = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                        file4.mkdirs();
                        AbstractC4084fU2.j(new File(file4, "attempts.json"), VX2.b(m0));
                        File file5 = W5.a;
                        W5.c("FACELOCK attempt where=" + AbstractC1564Pa2.l0(str, ':', str) + " outcome=" + str3 + " photo=" + (!AbstractC2396Xa2.p(str4)));
                    }
                }
                str4 = "";
                ArrayList e02 = SK.e0(new C7958uz0(max, currentTimeMillis, str, str2, str3, str4), c);
                if (e02.size() > 60) {
                }
                ArrayList arrayList3 = new ArrayList(UK.t(c, 10));
                it = c.iterator();
                while (it.hasNext()) {
                }
                Set t02 = SK.t0(arrayList3);
                ArrayList arrayList22 = new ArrayList(UK.t(m0, 10));
                it2 = m0.iterator();
                while (it2.hasNext()) {
                }
                it3 = AbstractC7835uU1.e(t02, SK.t0(arrayList22)).iterator();
                while (it3.hasNext()) {
                }
                File file42 = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file42.mkdirs();
                AbstractC4084fU2.j(new File(file42, "attempts.json"), VX2.b(m0));
                File file52 = W5.a;
                W5.c("FACELOCK attempt where=" + AbstractC1564Pa2.l0(str, ':', str) + " outcome=" + str3 + " photo=" + (!AbstractC2396Xa2.p(str4)));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return max;
    }

    public static AbstractC3876ef1 b(C4378gf1 c4378gf1) {
        Iterator it = XT1.h(c4378gf1.j(c4378gf1.X, true), C0644Ge1.V).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return (AbstractC3876ef1) next;
    }

    public static List c(Context context) {
        C8208vz0 a2;
        synchronized (a) {
            try {
                File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file.mkdirs();
                String str = AbstractC4084fU2.g(new File(file, "attempts.json"), C0619Fy0.Q).a;
                if (str != null && (a2 = VX2.a(str)) != null) {
                    if (a2.b) {
                        File file2 = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                        file2.mkdirs();
                        AbstractC4084fU2.j(new File(file2, "attempts.json"), VX2.b(a2.a));
                    }
                    return a2.a;
                }
                return H30.N;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean d(long j, Context context) {
        Object obj;
        synchronized (a) {
            try {
                List c = c(context);
                Iterator it = c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((C7958uz0) obj).a == j) {
                        break;
                    }
                }
                C7958uz0 c7958uz0 = (C7958uz0) obj;
                if (c7958uz0 == null) {
                    return false;
                }
                String str = c7958uz0.f;
                String str2 = AbstractC2396Xa2.p(str) ^ true ? str : null;
                if (str2 != null) {
                    new File(str2).delete();
                }
                File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file.mkdirs();
                File file2 = new File(file, "attempts.json");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : c) {
                    if (((C7958uz0) obj2).a != j) {
                        arrayList.add(obj2);
                    }
                }
                AbstractC4084fU2.j(file2, VX2.b(arrayList));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

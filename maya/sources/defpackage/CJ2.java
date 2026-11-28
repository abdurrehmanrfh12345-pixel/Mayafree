package defpackage;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class CJ2 {
    public static ClassLoader a;
    public static Thread b;
    public static final C7562tO2 c = new C7562tO2(27);

    /* JADX WARN: Code restructure failed: missing block: B:87:0x012c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC0710Gv a(String str) {
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return EnumC0710Gv.P;
        }
        Map map = AbstractC5749m82.a;
        String obj2 = AbstractC1564Pa2.s0(obj).toString();
        String str2 = obj2 != null ? obj2 : "";
        if (str2.length() != 0) {
            String g = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str2)), " ");
            for (C1727Qp1 c1727Qp1 : AbstractC5749m82.I) {
                g = AbstractC2396Xa2.s(g, (String) c1727Qp1.N, (String) c1727Qp1.O, false);
            }
            List d0 = AbstractC1564Pa2.d0(g, new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : d0) {
                if (((String) obj3).length() > 0) {
                    arrayList.add(obj3);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                List list = AbstractC5749m82.E;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (AbstractC1564Pa2.x((CharSequence) arrayList.get(i), (String) it.next(), false)) {
                            for (int max = Math.max(0, i - 6); max < i; max++) {
                                String str3 = (String) arrayList.get(max);
                                if (AbstractC5749m82.G.contains(str3) || (i - max <= 3 && AbstractC5749m82.F.contains(str3))) {
                                    Iterable v = BU2.v(max + 1, i);
                                    if (!(v instanceof Collection) || !((Collection) v).isEmpty()) {
                                        C8954yy0 it2 = v.iterator();
                                        while (it2.P) {
                                            int a2 = it2.a();
                                            List list2 = AbstractC5749m82.H;
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it3 = list2.iterator();
                                                while (it3.hasNext()) {
                                                    if (AbstractC2396Xa2.u((String) arrayList.get(a2), (String) it3.next(), false)) {
                                                        return EnumC0710Gv.O;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return AbstractC0814Hv.a(obj).a;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return i | (i2 << 6) | (i3 << 12) | (i4 << 15);
    }

    public static void c(Status status, Object obj, C5885mg2 c5885mg2) {
        if (status.N <= 0) {
            c5885mg2.a.j(obj);
        } else {
            c5885mg2.a(status.P != null ? new C5874me(status) : new C5874me(status));
        }
    }

    public static String d(int i) {
        int i2 = (i >> 12) & 7;
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i & 7) + 97));
        sb.append((char) (((i & 63) >> 3) + 49));
        String sb2 = sb.toString();
        int i3 = i >> 6;
        StringBuilder sb3 = new StringBuilder();
        sb3.append((char) ((i3 & 7) + 97));
        sb3.append((char) (((i3 & 63) >> 3) + 49));
        return AbstractC3830eU.j(sb2, sb3.toString(), i2 != 0 ? String.valueOf(" pnbrqk".charAt(i2)) : "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x008c, code lost:
    
        if (r1 == null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ClassLoader e() {
        ClassLoader classLoader;
        SecurityException e;
        Thread thread;
        ThreadGroup threadGroup;
        C0242Ci c0242Ci;
        synchronized (CJ2.class) {
            if (a == null) {
                Thread thread2 = b;
                ClassLoader classLoader2 = null;
                if (thread2 == null) {
                    ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                    if (threadGroup2 == null) {
                        thread2 = null;
                    } else {
                        synchronized (Void.class) {
                            try {
                                try {
                                    int activeGroupCount = threadGroup2.activeGroupCount();
                                    ThreadGroup[] threadGroupArr = new ThreadGroup[activeGroupCount];
                                    threadGroup2.enumerate(threadGroupArr);
                                    int i = 0;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= activeGroupCount) {
                                            threadGroup = null;
                                            break;
                                        }
                                        threadGroup = threadGroupArr[i2];
                                        if ("dynamiteLoader".equals(threadGroup.getName())) {
                                            break;
                                        }
                                        i2++;
                                    }
                                    if (threadGroup == null) {
                                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                    }
                                    int activeCount = threadGroup.activeCount();
                                    Thread[] threadArr = new Thread[activeCount];
                                    threadGroup.enumerate(threadArr);
                                    while (true) {
                                        if (i >= activeCount) {
                                            thread = null;
                                            break;
                                        }
                                        thread = threadArr[i];
                                        if ("GmsDynamite".equals(thread.getName())) {
                                            break;
                                        }
                                        i++;
                                    }
                                    if (thread == null) {
                                        try {
                                            c0242Ci = new C0242Ci(threadGroup, "GmsDynamite");
                                        } catch (SecurityException e2) {
                                            e = e2;
                                        }
                                        try {
                                            c0242Ci.setContextClassLoader(null);
                                            c0242Ci.start();
                                            thread = c0242Ci;
                                        } catch (SecurityException e3) {
                                            e = e3;
                                            thread = c0242Ci;
                                            e.getMessage();
                                            thread2 = thread;
                                            b = thread2;
                                        }
                                    }
                                } catch (SecurityException e4) {
                                    e = e4;
                                    thread = null;
                                }
                            } finally {
                            }
                        }
                        thread2 = thread;
                    }
                    b = thread2;
                }
                synchronized (thread2) {
                    try {
                        classLoader2 = b.getContextClassLoader();
                    } catch (SecurityException e5) {
                        e5.getMessage();
                    }
                }
                a = classLoader2;
            }
            classLoader = a;
        }
        return classLoader;
    }
}

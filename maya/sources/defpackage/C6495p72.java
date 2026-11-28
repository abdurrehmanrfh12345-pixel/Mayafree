package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: p72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6495p72 {
    public final List a;
    public final long b;
    public int c;
    public float d = Float.NaN;
    public float e = Float.NaN;

    public C6495p72(long j, ArrayList arrayList) {
        this.a = arrayList;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0019 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2130Um0 a(C6495p72 c6495p72, boolean z, boolean z2) {
        float f;
        C2026Tm0 c2026Tm0;
        c6495p72.getClass();
        long nanoTime = System.nanoTime() + 150000000;
        ArrayList arrayList = new ArrayList();
        c6495p72.c = 0;
        for (Future future : c6495p72.a) {
            long nanoTime2 = nanoTime - System.nanoTime();
            C2338Wm0 c2338Wm0 = null;
            if (nanoTime2 <= 0) {
                if (!future.isDone()) {
                    if (c2338Wm0 == null && !future.isDone()) {
                        c6495p72.c++;
                    }
                    if (c2338Wm0 == null) {
                        arrayList.add(c2338Wm0);
                    }
                }
            }
            c2338Wm0 = (C2338Wm0) future.get(Math.max(0L, nanoTime2), TimeUnit.NANOSECONDS);
            if (c2338Wm0 == null) {
                c6495p72.c++;
            }
            if (c2338Wm0 == null) {
            }
        }
        float f2 = Float.NaN;
        if (arrayList.isEmpty()) {
            f = Float.NaN;
        } else {
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            f = ((C2338Wm0) it.next()).b;
            while (it.hasNext()) {
                f = Math.max(f, ((C2338Wm0) it.next()).b);
            }
        }
        c6495p72.d = f;
        if (!arrayList.isEmpty() && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (!Float.isNaN(((C2338Wm0) it2.next()).f)) {
                    Iterator it3 = arrayList.iterator();
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    C2338Wm0 c2338Wm02 = (C2338Wm0) it3.next();
                    f2 = Float.isNaN(c2338Wm02.f) ? 0.0f : c2338Wm02.f;
                    while (it3.hasNext()) {
                        C2338Wm0 c2338Wm03 = (C2338Wm0) it3.next();
                        f2 = Math.max(f2, Float.isNaN(c2338Wm03.f) ? 0.0f : c2338Wm03.f);
                    }
                }
            }
        }
        c6495p72.e = f2;
        InterfaceC0543Ff0 interfaceC0543Ff0 = AbstractC2442Xm0.a;
        C6745q72 c6745q72 = C6745q72.a;
        AD0 ad0 = C6745q72.g;
        if (ad0 == null || (c2026Tm0 = ad0.g) == null) {
            c2026Tm0 = AbstractC2442Xm0.b;
        }
        return AbstractC2442Xm0.a(arrayList, z, z2, c2026Tm0);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: xD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8518xD2 {
    public final InterfaceC0439Ef0 a;
    public final InterfaceC0439Ef0 b;
    public long h;
    public final long c = 45000;
    public final long d = 300;
    public final long e = 1200;
    public final ArrayList f = new ArrayList();
    public int g = 1;
    public final C3886ei i = new C3886ei();

    public C8518xD2(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02) {
        this.a = interfaceC0439Ef0;
        this.b = interfaceC0439Ef02;
    }

    public final boolean a(int i, C7018rD2 c7018rD2, boolean z, float f, Float f2) {
        Object obj;
        if (z || c7018rD2.b == null || Float.isNaN(f)) {
            return false;
        }
        ArrayList arrayList = this.f;
        C7018rD2 c7018rD22 = (C7018rD2) SK.N(i - 1, arrayList);
        if (c7018rD22 == null || c7018rD22.g == 1) {
            return false;
        }
        List subList = arrayList.subList(0, i);
        ListIterator listIterator = subList.listIterator(subList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((C7018rD2) obj).g == 2) {
                break;
            }
        }
        C7018rD2 c7018rD23 = (C7018rD2) obj;
        if (c7018rD23 == null || c7018rD2.c - c7018rD22.d > ((Number) this.b.a()).longValue()) {
            return false;
        }
        float f3 = c7018rD23.i;
        Float valueOf = Float.isNaN(f3) ? null : Float.valueOf(f3);
        if (valueOf == null && f2 == null) {
            return false;
        }
        if (valueOf == null || f >= valueOf.floatValue() - 14.0f) {
            return f2 == null || f >= f2.floatValue() - 14.0f;
        }
        return false;
    }

    public final synchronized void b(int i) {
        try {
            Iterator it = this.f.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((C7018rD2) it.next()).a != i) {
                    i2++;
                }
            }
            if (i2 >= 0) {
                this.h = this.h - (((C7018rD2) this.f.remove(i2)).b != null ? r6.length : 0);
            }
        } finally {
        }
    }

    public final synchronized int c(byte[] bArr, long j, long j2, long j3, long j4) {
        try {
            if (!((Boolean) this.a.a()).booleanValue()) {
                this.f.clear();
                this.h = 0L;
                return 0;
            }
            int i = this.g;
            this.g = i + 1;
            C7018rD2 c7018rD2 = new C7018rD2(i, bArr, j, j2, BU2.f(j3, 0L), BU2.f(j4, 0L));
            this.f.add(c7018rD2);
            long length = this.h + bArr.length;
            this.h = length;
            if (length > this.c * 32) {
                Iterator it = this.f.iterator();
                while (it.hasNext()) {
                    ((C7018rD2) it.next()).b = null;
                }
                this.h = 0L;
            }
            return c7018rD2.a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long d(long j) {
        if (this.i.isEmpty()) {
            return 0L;
        }
        double d = j;
        return Math.round(((d / 60000.0d) + 1.0d) * ((Number) SK.j0(this.i).get(this.i.d() / 2)).doubleValue() * d);
    }

    public final synchronized void e(int i, String str, float f) {
        Object obj;
        try {
            Iterator it = this.f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((C7018rD2) obj).a == i) {
                        break;
                    }
                }
            }
            C7018rD2 c7018rD2 = (C7018rD2) obj;
            if (c7018rD2 == null) {
                return;
            }
            c7018rD2.g = 2;
            c7018rD2.h = AbstractC1564Pa2.s0(str).toString();
            c7018rD2.i = f;
        } catch (Throwable th) {
            throw th;
        }
    }
}

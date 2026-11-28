package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* renamed from: ze2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9126ze2 implements InterfaceC2607Zb1, InterfaceC8721y2, InterfaceC7376se2, InterfaceC8119vd, InterfaceC2310Wf0, MI1, InterfaceC0568Fl1, InterfaceC0152Bl1, InterfaceC5896mj1, InterfaceC4663ho {
    public final /* synthetic */ int N;
    public Object O;

    public /* synthetic */ C9126ze2(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.InterfaceC2607Zb1
    public void a() {
    }

    @Override // defpackage.InterfaceC2607Zb1
    public boolean b(long j, XR1 xr1) {
        C7032rH0 c7032rH0;
        C8900yk2 c8900yk2 = (C8900yk2) this.O;
        if (!c8900yk2.j() || c8900yk2.l().a.N.length() == 0 || (c7032rH0 = c8900yk2.d) == null || c7032rH0.d() == null) {
            return false;
        }
        C1466Oc0 c1466Oc0 = c8900yk2.j;
        if (c1466Oc0 != null) {
            c1466Oc0.b();
        }
        c8900yk2.m = j;
        c8900yk2.r = -1;
        c8900yk2.h(true);
        q(c8900yk2.l(), c8900yk2.m, true, xr1);
        return true;
    }

    @Override // defpackage.InterfaceC7376se2
    public Object c() {
        SQLiteDatabase c;
        switch (this.N) {
            case 4:
                IM1 im1 = (IM1) ((D50) this.O);
                long a = im1.O.a() - im1.Q.d;
                c = im1.c();
                c.beginTransaction();
                try {
                    int delete = c.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(a)});
                    c.setTransactionSuccessful();
                    c.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
            default:
                TE2 te2 = (TE2) this.O;
                c = ((IM1) te2.b).c();
                c.beginTransaction();
                try {
                    List list = (List) IM1.y(c.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), C0767Hj0.i0);
                    c.setTransactionSuccessful();
                    c.endTransaction();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        te2.c.a((C2125Ul) it.next(), 1, false);
                    }
                    return null;
                } finally {
                }
        }
    }

    @Override // defpackage.InterfaceC5896mj1
    public void d() {
        ((CountDownLatch) this.O).countDown();
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        switch (this.N) {
            case 7:
                return;
            default:
                ((CountDownLatch) this.O).countDown();
                return;
        }
    }

    @Override // defpackage.InterfaceC2607Zb1
    public boolean f(long j, XR1 xr1) {
        C7032rH0 c7032rH0;
        C8900yk2 c8900yk2 = (C8900yk2) this.O;
        if (!c8900yk2.j() || c8900yk2.l().a.N.length() == 0 || (c7032rH0 = c8900yk2.d) == null || c7032rH0.d() == null) {
            return false;
        }
        q(c8900yk2.l(), j, false, xr1);
        return true;
    }

    @Override // defpackage.MI1
    public void g(Object obj, Object obj2) {
        C5885mg2 c5885mg2 = (C5885mg2) obj2;
        QH2 qh2 = (QH2) ((WH2) obj).q();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(qh2.c);
        AbstractC8534xH2.c(obtain, (C0133Bg2) this.O);
        try {
            qh2.b.transact(1, obtain, null, 1);
            obtain.recycle();
            c5885mg2.a.h(null);
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.InterfaceC8119vd
    public InterfaceC0215Cb0 get(int i) {
        return (InterfaceC0215Cb0) this.O;
    }

    @Override // defpackage.InterfaceC4663ho
    public int h() {
        return ((E13) this.O).N;
    }

    @Override // defpackage.InterfaceC4663ho
    public Rect i() {
        Point[] pointArr = ((E13) this.O).R;
        if (pointArr == null) {
            return null;
        }
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (Point point : pointArr) {
            i2 = Math.min(i2, point.x);
            i = Math.max(i, point.x);
            i3 = Math.min(i3, point.y);
            i4 = Math.max(i4, point.y);
        }
        return new Rect(i2, i3, i, i4);
    }

    @Override // defpackage.InterfaceC4663ho
    public String j() {
        return ((E13) this.O).P;
    }

    @Override // defpackage.InterfaceC4663ho
    public int k() {
        return ((E13) this.O).S;
    }

    @Override // defpackage.InterfaceC4663ho
    public Point[] l() {
        return ((E13) this.O).R;
    }

    @Override // defpackage.InterfaceC0152Bl1
    public void m(Exception exc) {
        ((CountDownLatch) this.O).countDown();
    }

    public boolean n(C5777mF2 c5777mF2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : (List) this.O) {
            BQ bq = (BQ) obj;
            if (bq.b(c5777mF2) && bq.c(bq.a.a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            C7363sb1 m = C7363sb1.m();
            int i = KE2.a;
            SK.R(arrayList, null, null, null, C4514hC2.e0, 31);
            m.getClass();
        }
        return arrayList.isEmpty();
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        ((C1017Jt2) this.O).i();
    }

    public C2966b13 p(Object obj) {
        ((LP2) this.O).getClass();
        C2966b13 c2966b13 = new C2966b13();
        c2966b13.h((List) obj);
        return c2966b13;
    }

    public void q(C0669Gk2 c0669Gk2, long j, boolean z, XR1 xr1) {
        ((C8900yk2) this.O).r(C4904il2.b(C8900yk2.c((C8900yk2) this.O, c0669Gk2, j, z, false, xr1, false)) ? EnumC2438Xl0.P : EnumC2438Xl0.O);
    }

    public void r(JL2 jl2) {
        if (!jl2.j()) {
            if (!(jl2 instanceof CO2)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(jl2.getClass())));
            }
            CO2 co2 = (CO2) jl2;
            r(co2.Q);
            r(co2.R);
            return;
        }
        int binarySearch = Arrays.binarySearch(CO2.U, jl2.g());
        if (binarySearch < 0) {
            binarySearch = (-(binarySearch + 1)) - 1;
        }
        ArrayDeque arrayDeque = (ArrayDeque) this.O;
        int v = CO2.v(binarySearch + 1);
        if (arrayDeque.isEmpty() || ((JL2) arrayDeque.peek()).g() >= v) {
            arrayDeque.push(jl2);
            return;
        }
        int v2 = CO2.v(binarySearch);
        JL2 jl22 = (JL2) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((JL2) arrayDeque.peek()).g() < v2) {
            jl22 = new CO2((JL2) arrayDeque.pop(), jl22);
        }
        CO2 co22 = new CO2(jl22, jl2);
        while (!arrayDeque.isEmpty()) {
            int binarySearch2 = Arrays.binarySearch(CO2.U, co22.P);
            if (binarySearch2 < 0) {
                binarySearch2 = (-(binarySearch2 + 1)) - 1;
            }
            if (((JL2) arrayDeque.peek()).g() >= CO2.v(binarySearch2 + 1)) {
                break;
            } else {
                co22 = new CO2((JL2) arrayDeque.pop(), co22);
            }
        }
        arrayDeque.push(co22);
    }

    public /* synthetic */ C9126ze2(LP2 lp2, int i, int i2) {
        this.N = 15;
        this.O = lp2;
    }

    public C9126ze2(int i, byte b) {
        this.N = i;
        switch (i) {
            case TYPE_ENUM_VALUE:
                this.O = new C2966b13();
                return;
            case 15:
            case TYPE_SINT32_VALUE:
            default:
                this.O = new CountDownLatch(1);
                return;
            case 16:
                this.O = new ArrayDeque();
                return;
            case TYPE_SINT64_VALUE:
                return;
        }
    }

    public C9126ze2(C2032Tn2 c2032Tn2) {
        this.N = 8;
        C1202Lo c1202Lo = new C1202Lo(c2032Tn2.a, 0);
        C1202Lo c1202Lo2 = new C1202Lo(c2032Tn2.b, 1);
        C1202Lo c1202Lo3 = new C1202Lo(c2032Tn2.d, 4);
        EQ eq = c2032Tn2.c;
        this.O = TK.m(c1202Lo, c1202Lo2, c1202Lo3, new C1202Lo(eq, 2), new C1202Lo(eq, 3), new BQ(eq), new BQ(eq));
    }

    public C9126ze2(int i) {
        this.N = 2;
        this.O = new C3164bp0(i);
    }
}

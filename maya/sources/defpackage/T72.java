package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class T72 implements GM1, InterfaceC0152Bl1 {
    public static final U72 P = new U72(0, false, false, "", 0.0f);
    public long N;
    public final Object O;

    public T72(long j, C2125Ul c2125Ul) {
        this.N = j;
        this.O = c2125Ul;
    }

    public C7891ui1 a(OA1 oa1, float f) {
        float abs;
        long a;
        long i = C7891ui1.i(this.N, C7891ui1.h(oa1.c, oa1.g));
        this.N = i;
        EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
        EnumC2135Un1 enumC2135Un12 = (EnumC2135Un1) this.O;
        if (enumC2135Un12 == null) {
            abs = C7891ui1.d(i);
        } else {
            abs = Math.abs(enumC2135Un12 == enumC2135Un1 ? C7891ui1.e(i) : C7891ui1.f(i));
        }
        if (abs < f) {
            return null;
        }
        if (enumC2135Un12 == null) {
            long j = this.N;
            a = C7891ui1.h(this.N, C7891ui1.j(f, C7891ui1.b(C7891ui1.d(j), j)));
        } else {
            long j2 = this.N;
            float e = enumC2135Un12 == enumC2135Un1 ? C7891ui1.e(j2) : C7891ui1.f(j2);
            long j3 = this.N;
            float signum = e - (Math.signum(enumC2135Un12 == enumC2135Un1 ? C7891ui1.e(j3) : C7891ui1.f(j3)) * f);
            long j4 = this.N;
            float f2 = enumC2135Un12 == enumC2135Un1 ? C7891ui1.f(j4) : C7891ui1.e(j4);
            a = enumC2135Un12 == enumC2135Un1 ? HO2.a(signum, f2) : HO2.a(f2, signum);
        }
        return new C7891ui1(a);
    }

    @Override // defpackage.GM1
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C7230s40 c7230s40 = IM1.R;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.N));
        C2125Ul c2125Ul = (C2125Ul) this.O;
        String str = c2125Ul.a;
        EnumC7763uC1 enumC7763uC1 = c2125Ul.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC8013vC1.a(enumC7763uC1))}) < 1) {
            contentValues.put("backend_name", c2125Ul.a);
            contentValues.put("priority", Integer.valueOf(AbstractC8013vC1.a(enumC7763uC1)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public int b() {
        if (!((C8695xw) this.O).c()) {
            return 700;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.N == -1) {
            this.N = uptimeMillis;
        }
        long j = uptimeMillis - this.N;
        if (j <= 120000) {
            return 1000;
        }
        return j <= 300000 ? 2000 : 4000;
    }

    public C0675Gm0 c() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String a0 = ((InterfaceC5434kt) this.O).a0(this.N);
            this.N -= a0.length();
            if (a0.length() == 0) {
                return new C0675Gm0((String[]) arrayList.toArray(new String[0]));
            }
            int K = AbstractC1564Pa2.K(a0, ':', 1, false, 4);
            if (K != -1) {
                String substring = a0.substring(0, K);
                String substring2 = a0.substring(K + 1);
                arrayList.add(substring);
                arrayList.add(AbstractC1564Pa2.s0(substring2).toString());
            } else if (a0.charAt(0) == ':') {
                String substring3 = a0.substring(1);
                arrayList.add("");
                arrayList.add(AbstractC1564Pa2.s0(substring3).toString());
            } else {
                arrayList.add("");
                arrayList.add(AbstractC1564Pa2.s0(a0).toString());
            }
        }
    }

    @Override // defpackage.InterfaceC0152Bl1
    public void m(Exception exc) {
        ((AtomicLong) ((C6510pB1) this.O).P).set(this.N);
    }

    public /* synthetic */ T72(long j, Object obj) {
        this.O = obj;
        this.N = j;
    }

    public T72(InterfaceC5434kt interfaceC5434kt) {
        this.O = interfaceC5434kt;
        this.N = 262144L;
    }

    public T72() {
        this.O = new ArrayList();
        this.N = 1L;
    }

    public T72(EnumC2135Un1 enumC2135Un1) {
        this.O = enumC2135Un1;
        this.N = 0L;
    }

    public T72(C8695xw c8695xw) {
        this.O = c8695xw;
        this.N = -1L;
    }
}

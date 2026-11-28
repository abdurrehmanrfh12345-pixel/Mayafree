package defpackage;

import android.database.sqlite.SQLiteException;
import androidx.work.impl.WorkDatabase;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: Ez0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0519Ez0 {
    public static final String[] m = {"UPDATE", "DELETE", "INSERT"};
    public final WorkDatabase a;
    public final Map b;
    public final LinkedHashMap c;
    public final String[] d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public volatile boolean f;
    public volatile C0747He0 g;
    public final C0311Cz0 h;
    public final XM1 i;
    public final Object j;
    public final Object k;
    public final RunnableC3353ca l;

    public C0519Ez0(WorkDatabase workDatabase, HashMap hashMap, HashMap hashMap2, String... strArr) {
        this.a = workDatabase;
        this.b = hashMap;
        this.h = new C0311Cz0(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap());
        this.i = new XM1();
        this.j = new Object();
        this.k = new Object();
        this.c = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.c.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            String lowerCase2 = str2 != null ? str2.toLowerCase(locale) : null;
            if (lowerCase2 != null) {
                lowerCase = lowerCase2;
            }
            strArr2[i] = lowerCase;
        }
        this.d = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase3 = str3.toLowerCase(locale2);
            if (this.c.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                LinkedHashMap linkedHashMap = this.c;
                linkedHashMap.put(lowerCase4, CP0.c(lowerCase3, linkedHashMap));
            }
        }
        this.l = new RunnableC3353ca(this, 7);
    }

    public final boolean a() {
        if (!this.a.l()) {
            return false;
        }
        if (!this.f) {
            this.a.h().l0();
        }
        return this.f;
    }

    public final void b(C0019Ae0 c0019Ae0, int i) {
        c0019Ae0.w("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.d[i];
        String[] strArr = m;
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = strArr[i2];
            StringBuilder sb = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ");
            AbstractC3637di0.o(sb, "`room_table_modification_trigger_" + str + '_' + str2 + '`', " AFTER ", str2, " ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            sb.append(i);
            sb.append(" AND invalidated = 0; END");
            c0019Ae0.w(sb.toString());
        }
    }

    public final void c(C0019Ae0 c0019Ae0) {
        if (c0019Ae0.z()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock readLock = this.a.h.readLock();
            readLock.lock();
            try {
                synchronized (this.j) {
                    int[] e = this.h.e();
                    if (e == null) {
                        return;
                    }
                    if (c0019Ae0.D()) {
                        c0019Ae0.d();
                    } else {
                        c0019Ae0.c();
                    }
                    try {
                        int length = e.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = e[i];
                            int i4 = i2 + 1;
                            if (i3 == 1) {
                                b(c0019Ae0, i2);
                            } else if (i3 == 2) {
                                String str = this.d[i2];
                                String[] strArr = m;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    String str2 = strArr[i5];
                                    StringBuilder sb = new StringBuilder("DROP TRIGGER IF EXISTS ");
                                    sb.append("`room_table_modification_trigger_" + str + '_' + str2 + '`');
                                    c0019Ae0.w(sb.toString());
                                }
                            }
                            i++;
                            i2 = i4;
                        }
                        c0019Ae0.P();
                        c0019Ae0.m();
                    } catch (Throwable th) {
                        c0019Ae0.m();
                        throw th;
                    }
                }
            } finally {
                readLock.unlock();
            }
        } catch (SQLiteException | IllegalStateException unused) {
        }
    }
}

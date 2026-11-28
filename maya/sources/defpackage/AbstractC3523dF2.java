package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.getmaya.android.R;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: dF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3523dF2 {
    public static final Object a = new Object();

    public static Set a(Context context) {
        String g = AbstractC8195vw.g(context, "maya_message_alerts", 0, "announce_apps", null);
        if (g == null) {
            return AbstractC1681Qe.b;
        }
        List d0 = AbstractC1564Pa2.d0(g, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return SK.t0(arrayList2);
    }

    public static final C3022bF2 b(Context context, C7063rP c7063rP) {
        ML1 ml1;
        int i;
        boolean z;
        C3773eF2 c3773eF2 = new C3773eF2(c7063rP.b);
        Context applicationContext = context.getApplicationContext();
        if (context.getResources().getBoolean(R.bool.workmanager_test_configuration)) {
            ml1 = new ML1(applicationContext, null);
            ml1.j = true;
        } else {
            if (!(!AbstractC2396Xa2.p("androidx.work.workdb"))) {
                throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
            }
            ML1 ml12 = new ML1(applicationContext, "androidx.work.workdb");
            ml12.i = new C0805Hs2(applicationContext);
            ml1 = ml12;
        }
        ml1.g = c3773eF2.a;
        JG jg = new JG(c7063rP.c);
        ArrayList arrayList = ml1.d;
        arrayList.add(jg);
        ml1.a(U91.h);
        ml1.a(new XJ1(applicationContext, 2, 3));
        ml1.a(U91.i);
        ml1.a(U91.j);
        ml1.a(new XJ1(applicationContext, 5, 6));
        ml1.a(U91.k);
        ml1.a(U91.l);
        ml1.a(U91.m);
        ml1.a(new XJ1(applicationContext));
        ml1.a(new XJ1(applicationContext, 10, 11));
        ml1.a(U91.d);
        ml1.a(U91.e);
        ml1.a(U91.f);
        ml1.a(U91.g);
        ml1.l = false;
        ml1.m = true;
        Executor executor = ml1.g;
        if (executor == null && ml1.h == null) {
            ExecutorC2109Uh executorC2109Uh = C2213Vh.d;
            ml1.h = executorC2109Uh;
            ml1.g = executorC2109Uh;
        } else if (executor != null && ml1.h == null) {
            ml1.h = executor;
        } else if (executor == null) {
            ml1.g = ml1.h;
        }
        HashSet hashSet = ml1.q;
        LinkedHashSet linkedHashSet = ml1.p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (!(!linkedHashSet.contains(Integer.valueOf(intValue)))) {
                    throw new IllegalArgumentException(AbstractC4244g8.j("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ", intValue).toString());
                }
            }
        }
        InterfaceC7368sc2 interfaceC7368sc2 = ml1.i;
        if (interfaceC7368sc2 == null) {
            interfaceC7368sc2 = new C1779Rc1(29);
        }
        InterfaceC7368sc2 interfaceC7368sc22 = interfaceC7368sc2;
        if (ml1.n > 0) {
            if (ml1.c != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.".toString());
        }
        boolean z2 = ml1.j;
        int i2 = ml1.k;
        if (i2 == 0) {
            throw null;
        }
        Context context2 = ml1.a;
        int i3 = i2 != 1 ? i2 : !((ActivityManager) context2.getSystemService("activity")).isLowRamDevice() ? 3 : 2;
        Executor executor2 = ml1.g;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Executor executor3 = ml1.h;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        C5087jV c5087jV = new C5087jV(context2, ml1.c, interfaceC7368sc22, ml1.o, arrayList, z2, i3, executor2, executor3, ml1.l, ml1.m, linkedHashSet, ml1.e, ml1.f);
        Class cls = ml1.b;
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String concat = canonicalName.replace('.', '_').concat("_Impl");
        try {
            WorkDatabase workDatabase = (WorkDatabase) Class.forName(name.length() == 0 ? concat : name + '.' + concat, true, cls.getClassLoader()).newInstance();
            workDatabase.c = workDatabase.e(c5087jV);
            Set i4 = workDatabase.i();
            BitSet bitSet = new BitSet();
            Iterator it2 = i4.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                LinkedHashMap linkedHashMap = workDatabase.g;
                List list = c5087jV.m;
                if (hasNext) {
                    Class cls2 = (Class) it2.next();
                    int size = list.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i5 = size - 1;
                            if (cls2.isAssignableFrom(list.get(size).getClass())) {
                                bitSet.set(size);
                                break;
                            }
                            if (i5 < 0) {
                                break;
                            }
                            size = i5;
                        }
                    }
                    size = -1;
                    if (size < 0) {
                        throw new IllegalArgumentException(("A required auto migration spec (" + cls2.getCanonicalName() + ") is missing in the database configuration.").toString());
                    }
                    linkedHashMap.put(cls2, list.get(size));
                } else {
                    int size2 = list.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i6 = size2 - 1;
                            if (!bitSet.get(size2)) {
                                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                            }
                            if (i6 < 0) {
                                break;
                            }
                            size2 = i6;
                        }
                    }
                    for (T91 t91 : workDatabase.g()) {
                        int i7 = t91.a;
                        C0123Be0 c0123Be0 = c5087jV.d;
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) c0123Be0.O;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i7))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i7));
                            if (map == null) {
                                map = I30.N;
                            }
                            z = map.containsKey(Integer.valueOf(t91.b));
                        } else {
                            z = false;
                        }
                        if (!z) {
                            c0123Be0.b(t91);
                        }
                    }
                    workDatabase.h().setWriteAheadLoggingEnabled(c5087jV.g == 3);
                    workDatabase.f = c5087jV.e;
                    workDatabase.b = c5087jV.h;
                    new ArrayDeque();
                    workDatabase.e = c5087jV.f;
                    Map j = workDatabase.j();
                    BitSet bitSet2 = new BitSet();
                    Iterator it3 = j.entrySet().iterator();
                    while (true) {
                        boolean hasNext2 = it3.hasNext();
                        List list2 = c5087jV.l;
                        if (!hasNext2) {
                            int size3 = list2.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i8 = size3 - 1;
                                    if (!bitSet2.get(size3)) {
                                        throw new IllegalArgumentException("Unexpected type converter " + list2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    }
                                    if (i8 < 0) {
                                        break;
                                    }
                                    size3 = i8;
                                }
                            }
                            C2032Tn2 c2032Tn2 = new C2032Tn2(context.getApplicationContext(), c3773eF2);
                            PC1 pc1 = new PC1(context.getApplicationContext(), c7063rP, c3773eF2, workDatabase);
                            return new C3022bF2(context.getApplicationContext(), c7063rP, c3773eF2, workDatabase, (List) C3272cF2.V.g(context, c7063rP, c3773eF2, workDatabase, c2032Tn2, pc1), pc1, c2032Tn2);
                        }
                        Map.Entry entry = (Map.Entry) it3.next();
                        Class cls3 = (Class) entry.getKey();
                        for (Class cls4 : (List) entry.getValue()) {
                            int size4 = list2.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i9 = size4 - 1;
                                    if (cls4.isAssignableFrom(list2.get(size4).getClass())) {
                                        bitSet2.set(size4);
                                        i = size4;
                                        break;
                                    }
                                    if (i9 < 0) {
                                        break;
                                    }
                                    size4 = i9;
                                }
                            }
                            i = -1;
                            if (!(i >= 0)) {
                                throw new IllegalArgumentException(("A required type converter (" + cls4 + ") for " + cls3.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            workDatabase.j.put(cls4, list2.get(i));
                        }
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + concat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls + ".canonicalName");
        }
    }

    public static void c(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                Iterator it2 = hashMap.values().iterator();
                while (it2.hasNext()) {
                    for (C8083vU c8083vU : (Set) it2.next()) {
                        for (SW sw : c8083vU.a.b) {
                            if (sw.c == 0) {
                                Set<C8083vU> set = (Set) hashMap.get(new C8333wU(sw.a, sw.b == 2));
                                if (set != null) {
                                    for (C8083vU c8083vU2 : set) {
                                        c8083vU.b.add(c8083vU2);
                                        c8083vU2.c.add(c8083vU);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = hashMap.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    C8083vU c8083vU3 = (C8083vU) it4.next();
                    if (c8083vU3.c.isEmpty()) {
                        hashSet2.add(c8083vU3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    C8083vU c8083vU4 = (C8083vU) hashSet2.iterator().next();
                    hashSet2.remove(c8083vU4);
                    i++;
                    Iterator it5 = c8083vU4.b.iterator();
                    while (it5.hasNext()) {
                        C8083vU c8083vU5 = (C8083vU) it5.next();
                        c8083vU5.c.remove(c8083vU4);
                        if (c8083vU5.c.isEmpty()) {
                            hashSet2.add(c8083vU5);
                        }
                    }
                }
                if (i == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it6 = hashSet.iterator();
                while (it6.hasNext()) {
                    C8083vU c8083vU6 = (C8083vU) it6.next();
                    if (!c8083vU6.c.isEmpty() && !c8083vU6.b.isEmpty()) {
                        arrayList2.add(c8083vU6.a);
                    }
                }
                throw new UW(arrayList2);
            }
            VL vl = (VL) it.next();
            C8083vU c8083vU7 = new C8083vU(vl);
            for (Class cls : vl.a) {
                boolean z = !(vl.d == 0);
                C8333wU c8333wU = new C8333wU(cls, z);
                if (!hashMap.containsKey(c8333wU)) {
                    hashMap.put(c8333wU, new HashSet());
                }
                Set set2 = (Set) hashMap.get(c8333wU);
                if (!set2.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + cls + ".");
                }
                set2.add(c8083vU7);
            }
        }
    }

    public static C0641Gd2 d(EnumC0537Fd2 enumC0537Fd2, int i, int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        int ordinal = enumC0537Fd2.ordinal() + (i < 0 ? 0 : i);
        int length = EnumC0537Fd2.values().length - 1;
        if (ordinal > length) {
            ordinal = length;
        }
        EnumC0537Fd2 enumC0537Fd22 = EnumC0537Fd2.values()[ordinal];
        float f = i2;
        int i4 = i < 0 ? 0 : i;
        float f2 = f * (i4 != 0 ? i4 != 1 ? 0.28f : 0.72f : 0.5f);
        float f3 = i3;
        return new C0641Gd2(f2, f3 * enumC0537Fd22.P, f2, f3 * enumC0537Fd22.Q, BU2.m(((i >= 0 ? i : 0) * 170) + AbstractC4078fT0.e(((r4 - r2) / 0.46f) * 380), 240L, 900L));
    }
}

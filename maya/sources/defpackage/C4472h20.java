package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* renamed from: h20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4472h20 {
    public static Boolean d = null;
    public static String e = null;
    public static boolean f = false;
    public static int g = -1;
    public static Boolean h;
    public static C2847aY2 l;
    public static C8102vY2 m;
    public final Context a;
    public static final ThreadLocal i = new ThreadLocal();
    public static final C6866qc j = new C6866qc(7);
    public static final C0779Hm0 k = new Object();
    public static final C2566Yr0 b = new Object();
    public static final C0779Hm0 c = new Object();

    public C4472h20(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> loadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (AbstractC8312wO2.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String.valueOf(declaredField.get(null));
            return 0;
        } catch (ClassNotFoundException unused) {
            return 0;
        } catch (Exception e2) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage()));
            return 0;
        }
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x01b8: MOVE (r7 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:153:0x01b8 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x020c: MOVE (r7 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:164:0x020c */
    public static defpackage.C4472h20 c(android.content.Context r20, defpackage.InterfaceC4221g20 r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4472h20.c(android.content.Context, g20, java.lang.String):h20");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x014d, code lost:
    
        if (r2 != false) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b5 A[Catch: all -> 0x00d4, TryCatch #8 {all -> 0x00d4, blocks: (B:3:0x0002, B:9:0x00c9, B:77:0x00cf, B:11:0x00dc, B:42:0x0153, B:26:0x0162, B:60:0x01b5, B:61:0x01b8, B:54:0x01ae, B:81:0x00d8, B:139:0x01ba, B:5:0x0003, B:84:0x000a, B:85:0x0026, B:92:0x00c6, B:97:0x004a, B:114:0x00a0, B:122:0x00a3, B:133:0x00bb, B:8:0x00c8, B:136:0x00c1), top: B:2:0x0002, inners: #4, #13 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(Context context, String str, boolean z) {
        Field declaredField;
        Throwable th;
        RemoteException e2;
        int readInt;
        Cursor cursor;
        try {
            synchronized (C4472h20.class) {
                Boolean bool = d;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        e3.toString();
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                f(classLoader);
                            } catch (C3719e20 unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!g(context)) {
                                return 0;
                            }
                            if (!f) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int e4 = e(context, str, z, true);
                                        String str2 = e;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader e5 = CJ2.e();
                                            if (e5 == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    AbstractC3469d20.b();
                                                    String str3 = e;
                                                    AbstractC8082vT2.k(str3);
                                                    e5 = AbstractC3469d20.a(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = e;
                                                    AbstractC8082vT2.k(str4);
                                                    e5 = new PathClassLoader(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            f(e5);
                                            declaredField.set(null, e5);
                                            d = bool2;
                                            return e4;
                                        }
                                        return e4;
                                    } catch (C3719e20 unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        d = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(context, str, z, false);
                    } catch (C3719e20 e6) {
                        e6.getMessage();
                        return 0;
                    }
                }
                C2847aY2 h2 = h(context);
                if (h2 == null) {
                    return 0;
                }
                try {
                    Parcel b2 = h2.b(h2.c(), 6);
                    int readInt2 = b2.readInt();
                    b2.recycle();
                    if (readInt2 >= 3) {
                        ThreadLocal threadLocal = i;
                        C5094jW2 c5094jW2 = (C5094jW2) threadLocal.get();
                        if (c5094jW2 != null && (cursor = c5094jW2.a) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) BinderC3387ci1.i(h2.k(new BinderC3387ci1(context), str, z, ((Long) j.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    readInt = cursor3.getInt(0);
                                    if (readInt > 0) {
                                        C5094jW2 c5094jW22 = (C5094jW2) threadLocal.get();
                                        if (c5094jW22 == null || c5094jW22.a != null) {
                                            z2 = false;
                                        } else {
                                            c5094jW22.a = cursor3;
                                        }
                                    }
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                }
                            } catch (RemoteException e7) {
                                e2 = e7;
                                cursor2 = cursor3;
                                try {
                                    e2.getMessage();
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                }
                                throw th;
                            }
                        }
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    }
                    if (readInt2 == 2) {
                        BinderC3387ci1 binderC3387ci1 = new BinderC3387ci1(context);
                        Parcel c2 = h2.c();
                        BK2.c(c2, binderC3387ci1);
                        c2.writeString(str);
                        c2.writeInt(z ? 1 : 0);
                        Parcel b3 = h2.b(c2, 5);
                        readInt = b3.readInt();
                        b3.recycle();
                    } else {
                        BinderC3387ci1 binderC3387ci12 = new BinderC3387ci1(context);
                        Parcel c3 = h2.c();
                        BK2.c(c3, binderC3387ci12);
                        c3.writeString(str);
                        c3.writeInt(z ? 1 : 0);
                        Parcel b4 = h2.b(c3, 3);
                        readInt = b4.readInt();
                        b4.recycle();
                    }
                    return readInt;
                } catch (RemoteException e8) {
                    e2 = e8;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                AbstractC8082vT2.k(context);
            } catch (Exception unused3) {
            }
            throw th5;
        }
    }

    public static int e(Context context, String str, boolean z, boolean z2) {
        boolean z3;
        try {
            try {
                boolean z4 = true;
                Cursor query = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) j.get()).longValue())).build(), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            boolean z5 = false;
                            int i2 = query.getInt(0);
                            if (i2 > 0) {
                                synchronized (C4472h20.class) {
                                    try {
                                        e = query.getString(2);
                                        int columnIndex = query.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            g = query.getInt(columnIndex);
                                        }
                                        int columnIndex2 = query.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = query.getInt(columnIndex2) != 0;
                                            f = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                C5094jW2 c5094jW2 = (C5094jW2) i.get();
                                if (c5094jW2 == null || c5094jW2.a != null) {
                                    z4 = false;
                                } else {
                                    c5094jW2.a = query;
                                }
                                r0 = z4 ? null : query;
                                z5 = z3;
                            } else {
                                r0 = query;
                            }
                            if (z2 && z5) {
                                throw new Exception("forcing fallback to container DynamiteLoader impl");
                            }
                            if (r0 != null) {
                                r0.close();
                            }
                            return i2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        if (e instanceof C3719e20) {
                            throw e;
                        }
                        throw new Exception("V2 version check failed: " + e.getMessage(), e);
                    } catch (Throwable th2) {
                        r0 = query;
                        th = th2;
                        if (r0 != null) {
                            r0.close();
                        }
                        throw th;
                    }
                }
                throw new Exception("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [mH2] */
    public static void f(ClassLoader classLoader) {
        try {
            C8102vY2 c8102vY2 = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                c8102vY2 = queryLocalInterface instanceof C8102vY2 ? (C8102vY2) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
            }
            m = c8102vY2;
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (InstantiationException e4) {
            e = e4;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (NoSuchMethodException e5) {
            e = e5;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (InvocationTargetException e6) {
            e = e6;
            throw new Exception("Failed to instantiate dynamite loader", e);
        }
    }

    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(h)) {
            return true;
        }
        boolean z = false;
        if (h == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (C0247Cj0.b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z = true;
            }
            h = Boolean.valueOf(z);
            if (z && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f = true;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2847aY2 h(Context context) {
        C2847aY2 c2847aY2;
        synchronized (C4472h20.class) {
            C2847aY2 c2847aY22 = l;
            if (c2847aY22 != null) {
                return c2847aY22;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    c2847aY2 = 0;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    c2847aY2 = queryLocalInterface instanceof C2847aY2 ? (C2847aY2) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (c2847aY2 != 0) {
                    l = c2847aY2;
                    return c2847aY2;
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new Exception("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}

package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: Rp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1832Rp2 extends AbstractC6571pQ2 {
    public static Class h = null;
    public static Constructor i = null;
    public static Method j = null;
    public static Method k = null;
    public static boolean l = false;
    public final Class a;
    public final Constructor b;
    public final Method c;
    public final Method d;
    public final Method e;
    public final Method f;
    public final Method g;

    public C1832Rp2() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = u(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = v(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.a = cls;
        this.b = constructor;
        this.c = method2;
        this.d = method3;
        this.e = method4;
        this.f = method5;
        this.g = method;
    }

    public static boolean o(Object obj, String str, int i2, boolean z) {
        s();
        try {
            return ((Boolean) j.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static void s() {
        Method method;
        Class<?> cls;
        Method method2;
        if (l) {
            return;
        }
        l = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        i = constructor;
        h = cls;
        j = method2;
        k = method;
    }

    public static Method u(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    @Override // defpackage.AbstractC6571pQ2
    public final Typeface e(Context context, C1886Sd0 c1886Sd0, Resources resources, int i2) {
        if (this.c == null) {
            return q(context, c1886Sd0, resources, i2);
        }
        Object t = t();
        if (t == null) {
            return null;
        }
        for (C1990Td0 c1990Td0 : c1886Sd0.a) {
            if (!n(context, t, c1990Td0.a, c1990Td0.e, c1990Td0.b, c1990Td0.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c1990Td0.d))) {
                m(t);
                return null;
            }
        }
        if (r(t)) {
            return p(t);
        }
        return null;
    }

    @Override // defpackage.AbstractC6571pQ2
    public final Typeface f(Context context, C3871ee0[] c3871ee0Arr, int i2) {
        Typeface p;
        boolean z;
        if (c3871ee0Arr.length < 1) {
            return null;
        }
        if (this.c == null) {
            C3871ee0 i3 = i(c3871ee0Arr, i2);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(i3.a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(i3.c).setItalic(i3.d).build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap hashMap = new HashMap();
        for (C3871ee0 c3871ee0 : c3871ee0Arr) {
            if (c3871ee0.e == 0) {
                Uri uri = c3871ee0.a;
                if (!hashMap.containsKey(uri)) {
                    hashMap.put(uri, AbstractC7070rQ2.l(context, uri));
                }
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
        Object t = t();
        if (t == null) {
            return null;
        }
        int length = c3871ee0Arr.length;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < length) {
            C3871ee0 c3871ee02 = c3871ee0Arr[i4];
            ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(c3871ee02.a);
            if (byteBuffer != null) {
                try {
                    z = ((Boolean) this.d.invoke(t, byteBuffer, Integer.valueOf(c3871ee02.b), null, Integer.valueOf(c3871ee02.c), Integer.valueOf(c3871ee02.d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    z = false;
                }
                if (!z) {
                    m(t);
                    return null;
                }
                z2 = true;
            }
            i4++;
            z2 = z2;
        }
        if (!z2) {
            m(t);
            return null;
        }
        if (r(t) && (p = p(t)) != null) {
            return Typeface.create(p, i2);
        }
        return null;
    }

    @Override // defpackage.AbstractC6571pQ2
    public final Typeface g(Context context, Resources resources, int i2, String str, int i3) {
        if (this.c == null) {
            return super.g(context, resources, i2, str, i3);
        }
        Object t = t();
        if (t == null) {
            return null;
        }
        if (!n(context, t, str, 0, -1, -1, null)) {
            m(t);
            return null;
        }
        if (r(t)) {
            return p(t);
        }
        return null;
    }

    public final void m(Object obj) {
        try {
            this.f.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean n(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.c.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface p(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.g.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final Typeface q(Context context, C1886Sd0 c1886Sd0, Resources resources, int i2) {
        s();
        try {
            Object newInstance = i.newInstance(null);
            for (C1990Td0 c1990Td0 : c1886Sd0.a) {
                File k2 = AbstractC7070rQ2.k(context);
                if (k2 == null) {
                    return null;
                }
                try {
                    if (!AbstractC7070rQ2.g(k2, resources, c1990Td0.f)) {
                        return null;
                    }
                    if (!o(newInstance, k2.getPath(), c1990Td0.b, c1990Td0.c)) {
                        return null;
                    }
                    k2.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    k2.delete();
                }
            }
            s();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) h, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) k.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final boolean r(Object obj) {
        try {
            return ((Boolean) this.e.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object t() {
        try {
            return this.b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method v(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}

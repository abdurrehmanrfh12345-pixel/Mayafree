package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* renamed from: bc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3114bc2 {
    public CharSequence A;
    public final /* synthetic */ C3364cc2 D;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public CharSequence z;
    public ColorStateList B = null;
    public PorterDuff.Mode C = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public C3114bc2(C3364cc2 c3364cc2, Menu menu) {
        this.D = c3364cc2;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.D.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [ac2, android.view.MenuItem$OnMenuItemClickListener, java.lang.Object] */
    public final void b(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.y;
        C3364cc2 c3364cc2 = this.D;
        if (str != null) {
            if (c3364cc2.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c3364cc2.d == null) {
                c3364cc2.d = C3364cc2.a(c3364cc2.c);
            }
            Object obj = c3364cc2.d;
            String str2 = this.y;
            ?? obj2 = new Object();
            obj2.a = obj;
            Class<?> cls = obj.getClass();
            try {
                obj2.b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC2863ac2.c);
                menuItem.setOnMenuItemClickListener(obj2);
            } catch (Exception e) {
                StringBuilder g = AbstractC8232w42.g("Couldn't resolve menu item onClick handler ", str2, " in class ");
                g.append(cls.getName());
                InflateException inflateException = new InflateException(g.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2 && (menuItem instanceof U81)) {
            U81 u81 = (U81) menuItem;
            u81.x = (u81.x & (-5)) | 4;
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, C3364cc2.e, c3364cc2.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0 && !z) {
            menuItem.setActionView(i2);
        }
        CharSequence charSequence = this.z;
        boolean z2 = menuItem instanceof U81;
        if (z2) {
            ((U81) menuItem).e(charSequence);
        } else {
            S81.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.A;
        if (z2) {
            ((U81) menuItem).g(charSequence2);
        } else {
            S81.m(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((U81) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            S81.g(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((U81) menuItem).setNumericShortcut(c2, i4);
        } else {
            S81.k(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.C;
        if (mode != null) {
            if (z2) {
                ((U81) menuItem).setIconTintMode(mode);
            } else {
                S81.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.B;
        if (colorStateList != null) {
            if (z2) {
                ((U81) menuItem).setIconTintList(colorStateList);
            } else {
                S81.i(menuItem, colorStateList);
            }
        }
    }
}

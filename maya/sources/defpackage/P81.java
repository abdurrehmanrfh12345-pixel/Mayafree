package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class P81 implements Menu {
    public static final int[] u = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public N81 e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence l;
    public U81 s;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public final ArrayList q = new ArrayList();
    public final CopyOnWriteArrayList r = new CopyOnWriteArrayList();
    public boolean t = false;

    public P81(Context context) {
        boolean z;
        boolean z2 = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                z = AbstractC5695lv2.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                z = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z) {
                z2 = true;
            }
        }
        this.d = z2;
    }

    public final U81 a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i6 = (u[i5] << 16) | (65535 & i3);
        U81 u81 = new U81(this, i, i2, i3, i6, charSequence);
        ArrayList arrayList = this.f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i4 = 0;
                break;
            }
            if (((U81) arrayList.get(size)).d <= i6) {
                i4 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i4, u81);
        o(true);
        return u81;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            U81 a = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            a.setIcon(resolveInfo.loadIcon(packageManager));
            a.g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(InterfaceC5001j91 interfaceC5001j91, Context context) {
        this.r.add(new WeakReference(interfaceC5001j91));
        interfaceC5001j91.h(context, this);
        this.k = true;
    }

    public final void c(boolean z) {
        if (this.p) {
            return;
        }
        this.p = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.r;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC5001j91 interfaceC5001j91 = (InterfaceC5001j91) weakReference.get();
            if (interfaceC5001j91 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC5001j91.g(this, z);
            }
        }
        this.p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        U81 u81 = this.s;
        if (u81 != null) {
            d(u81);
        }
        this.f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(U81 u81) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.r;
        boolean z = false;
        if (!copyOnWriteArrayList.isEmpty() && this.s == u81) {
            s();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC5001j91 interfaceC5001j91 = (InterfaceC5001j91) weakReference.get();
                if (interfaceC5001j91 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z = interfaceC5001j91.b(u81);
                    if (z) {
                        break;
                    }
                }
            }
            r();
            if (z) {
                this.s = null;
            }
        }
        return z;
    }

    public boolean e(P81 p81, MenuItem menuItem) {
        N81 n81 = this.e;
        if (n81 == null) {
            return false;
        }
        n81.h(menuItem);
        return false;
    }

    public boolean f(U81 u81) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.r;
        boolean z = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC5001j91 interfaceC5001j91 = (InterfaceC5001j91) weakReference.get();
            if (interfaceC5001j91 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z = interfaceC5001j91.d(u81);
                if (z) {
                    break;
                }
            }
        }
        r();
        if (z) {
            this.s = u81;
        }
        return z;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem findItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            U81 u81 = (U81) arrayList.get(i2);
            if (u81.a == i) {
                return u81;
            }
            if (u81.hasSubMenu() && (findItem = u81.o.findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final U81 g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.q;
        arrayList.clear();
        h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (U81) arrayList.get(0);
        }
        boolean m = m();
        for (int i2 = 0; i2 < size; i2++) {
            U81 u81 = (U81) arrayList.get(i2);
            char c = m ? u81.j : u81.h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (m && c == '\b' && i == 67))) {
                return u81;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f.get(i);
    }

    public final void h(List list, int i, KeyEvent keyEvent) {
        int i2;
        boolean m = m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            for (0; i2 < size; i2 + 1) {
                U81 u81 = (U81) arrayList.get(i2);
                if (u81.hasSubMenu()) {
                    u81.o.h(list, i, keyEvent);
                }
                char c = m ? u81.j : u81.h;
                if ((modifiers & 69647) == ((m ? u81.k : u81.i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if (c != cArr[0] && c != cArr[2]) {
                        if (m && c == '\b') {
                            i2 = i != 67 ? i2 + 1 : 0;
                        }
                    }
                    if (u81.isEnabled()) {
                        list.add(u81);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((U81) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList k = k();
        if (this.k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.r;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC5001j91 interfaceC5001j91 = (InterfaceC5001j91) weakReference.get();
                if (interfaceC5001j91 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z |= interfaceC5001j91.j();
                }
            }
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = this.j;
            if (z) {
                arrayList.clear();
                arrayList2.clear();
                int size = k.size();
                for (int i = 0; i < size; i++) {
                    U81 u81 = (U81) k.get(i);
                    if (u81.d()) {
                        arrayList.add(u81);
                    } else {
                        arrayList2.add(u81);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(k());
            }
            this.k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return g(i, keyEvent) != null;
    }

    public P81 j() {
        return this;
    }

    public final ArrayList k() {
        boolean z = this.h;
        ArrayList arrayList = this.g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            U81 u81 = (U81) arrayList2.get(i);
            if (u81.isVisible()) {
                arrayList.add(u81);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList;
    }

    public boolean l() {
        return this.t;
    }

    public boolean m() {
        return this.c;
    }

    public boolean n() {
        return this.d;
    }

    public final void o(boolean z) {
        if (this.m) {
            this.n = true;
            if (z) {
                this.o = true;
                return;
            }
            return;
        }
        if (z) {
            this.h = true;
            this.k = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.r;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        s();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC5001j91 interfaceC5001j91 = (InterfaceC5001j91) weakReference.get();
            if (interfaceC5001j91 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC5001j91.e();
            }
        }
        r();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(MenuItem menuItem, InterfaceC5001j91 interfaceC5001j91, int i) {
        boolean z;
        U81 u81 = (U81) menuItem;
        if (u81 == null || !u81.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = u81.p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(u81)) {
            P81 p81 = u81.n;
            if (!p81.e(p81, u81)) {
                Intent intent = u81.g;
                if (intent != null) {
                    try {
                        p81.a.startActivity(intent);
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                z = false;
                if (!u81.c()) {
                    z |= u81.expandActionView();
                    if (z) {
                        c(true);
                    }
                } else if (u81.hasSubMenu()) {
                    if ((i & 4) == 0) {
                        c(false);
                    }
                    if (!u81.hasSubMenu()) {
                        SubMenuC0633Gb2 subMenuC0633Gb2 = new SubMenuC0633Gb2(this.a, this, u81);
                        u81.o = subMenuC0633Gb2;
                        subMenuC0633Gb2.setHeaderTitle(u81.e);
                    }
                    SubMenuC0633Gb2 subMenuC0633Gb22 = u81.o;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.r;
                    if (!copyOnWriteArrayList.isEmpty()) {
                        r0 = interfaceC5001j91 != null ? interfaceC5001j91.i(subMenuC0633Gb22) : false;
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            WeakReference weakReference = (WeakReference) it.next();
                            InterfaceC5001j91 interfaceC5001j912 = (InterfaceC5001j91) weakReference.get();
                            if (interfaceC5001j912 == null) {
                                copyOnWriteArrayList.remove(weakReference);
                            } else if (!r0) {
                                r0 = interfaceC5001j912.i(subMenuC0633Gb22);
                            }
                        }
                    }
                    z |= r0;
                    if (!z) {
                        c(true);
                    }
                } else if ((i & 1) == 0) {
                    c(true);
                }
                return z;
            }
        }
        z = true;
        if (!u81.c()) {
        }
        return z;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return p(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        U81 g = g(i, keyEvent);
        boolean p = g != null ? p(g, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return p;
    }

    public final void q(int i, CharSequence charSequence, int i2, View view) {
        if (view != null) {
            this.l = null;
        } else {
            if (i > 0) {
                this.l = this.b.getText(i);
            } else if (charSequence != null) {
                this.l = charSequence;
            }
            if (i2 > 0) {
                AbstractC4324gS.b(this.a, i2);
            }
        }
        o(false);
    }

    public final void r() {
        this.m = false;
        if (this.n) {
            this.n = false;
            o(this.o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((U81) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((U81) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = this.f;
                    if (i3 < arrayList2.size()) {
                        arrayList2.remove(i3);
                    }
                }
                i2 = i4;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((U81) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i2);
            o(true);
        }
    }

    public final void s() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.n = false;
        this.o = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            U81 u81 = (U81) arrayList.get(i2);
            if (u81.b == i) {
                u81.x = (u81.x & (-5)) | (z2 ? 4 : 0);
                u81.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.t = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            U81 u81 = (U81) arrayList.get(i2);
            if (u81.b == i) {
                u81.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            U81 u81 = (U81) arrayList.get(i2);
            if (u81.b == i) {
                int i3 = u81.x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                u81.x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        U81 a = a(i, i2, i3, charSequence);
        SubMenuC0633Gb2 subMenuC0633Gb2 = new SubMenuC0633Gb2(this.a, this, a);
        a.o = subMenuC0633Gb2;
        subMenuC0633Gb2.setHeaderTitle(a.e);
        return subMenuC0633Gb2;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }
}

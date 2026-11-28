package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: in1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4911in1 {
    public static final C0779Hm0 g = new Object();
    public static volatile C4911in1 h;
    public Object a;
    public Object b = new Object();
    public Object c = new ConcurrentLinkedQueue();
    public Object d = new AtomicInteger(0);
    public Object e = new AtomicBoolean(false);
    public Object f;

    public C4911in1(Context context) {
        this.a = new File(context.getFilesDir(), "ops_spool.jsonl");
        C2192Vb2 a = AbstractC5565lP0.a();
        AbstractC7349sY.b.getClass();
        this.f = AbstractC5815mP0.a(AbstractC6588pV.c(a, C0901Iq2.O.v0(1)));
    }

    public static void b(int i, Menu menu) {
        int i2;
        int C = AbstractC8195vw.C(i);
        int C2 = AbstractC8195vw.C(i);
        if (C2 == 0) {
            i2 = R.string.copy;
        } else if (C2 == 1) {
            i2 = R.string.paste;
        } else if (C2 == 2) {
            i2 = R.string.cut;
        } else {
            if (C2 != 3) {
                throw new RuntimeException();
            }
            i2 = R.string.selectAll;
        }
        menu.add(0, C, AbstractC8195vw.C(i), i2).setShowAsAction(1);
    }

    public static void d(Menu menu, int i, InterfaceC0439Ef0 interfaceC0439Ef0) {
        if (interfaceC0439Ef0 != null && menu.findItem(AbstractC8195vw.C(i)) == null) {
            b(i, menu);
        } else {
            if (interfaceC0439Ef0 != null || menu.findItem(AbstractC8195vw.C(i)) == null) {
                return;
            }
            menu.removeItem(AbstractC8195vw.C(i));
        }
    }

    public static boolean e(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList h(Context context, int i) {
        int c = AbstractC0153Bl2.c(context, com.getmaya.android.R.attr.colorControlHighlight);
        int b = AbstractC0153Bl2.b(context, com.getmaya.android.R.attr.colorButtonNormal);
        int[] iArr = AbstractC0153Bl2.b;
        int[] iArr2 = AbstractC0153Bl2.d;
        int b2 = AbstractC6798qL.b(c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC0153Bl2.c, AbstractC0153Bl2.f}, new int[]{b, b2, AbstractC6798qL.b(c, i), i});
    }

    public static LayerDrawable k(C7795uK1 c7795uK1, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable e = c7795uK1.e(context, com.getmaya.android.R.drawable.abc_star_black_48dp);
        Drawable e2 = c7795uK1.e(context, com.getmaya.android.R.drawable.abc_star_half_black_48dp);
        if ((e instanceof BitmapDrawable) && e.getIntrinsicWidth() == dimensionPixelSize && e.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) e;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            e.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            e.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((e2 instanceof BitmapDrawable) && e2.getIntrinsicWidth() == dimensionPixelSize && e2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) e2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            e2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            e2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    public static List q(C4911in1 c4911in1) {
        H30 h30;
        synchronized (c4911in1.b) {
            try {
            } catch (Exception unused) {
                h30 = H30.N;
            }
            if (((File) c4911in1.a).exists()) {
                File file = (File) c4911in1.a;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), GC.a), 8192);
                try {
                    ?? m = XT1.m(XT1.l(XT1.f(new C8817yQ(new C6390oi(bufferedReader, 2)), C0644Ge1.q0), 500));
                    PZ2.s(bufferedReader, null);
                    h30 = m;
                } finally {
                }
            } else {
                h30 = H30.N;
            }
        }
        return h30;
    }

    public static void r(Drawable drawable, int i) {
        PorterDuffColorFilter g2;
        PorterDuff.Mode mode = C3123bf.b;
        int[] iArr = AbstractC4216g10.a;
        Drawable mutate = drawable.mutate();
        synchronized (C3123bf.class) {
            g2 = C7795uK1.g(i, mode);
        }
        mutate.setColorFilter(g2);
    }

    public void a(C3658dn1 c3658dn1) {
        String a = AbstractC8816yP2.a(c3658dn1);
        if (AbstractC2396Xa2.p(a)) {
            return;
        }
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        if (atomicInteger.get() >= 4000) {
            return;
        }
        ((ConcurrentLinkedQueue) this.c).add(a);
        atomicInteger.incrementAndGet();
        i();
    }

    public void c(String str, String str2) {
        Map map = (Map) this.f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public C4400gl f() {
        String str = ((String) this.a) == null ? " transportName" : "";
        if (((R30) this.c) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            str = AbstractC5894mj.j(str, " eventMillis");
        }
        if (((Long) this.e) == null) {
            str = AbstractC5894mj.j(str, " uptimeMillis");
        }
        if (((Map) this.f) == null) {
            str = AbstractC5894mj.j(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new C4400gl((String) this.a, (Integer) this.b, (R30) this.c, ((Long) this.d).longValue(), ((Long) this.e).longValue(), (Map) this.f);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void g() {
        AbstractC2811aP2.a();
        C6484p5 c6484p5 = (C6484p5) this.c;
        c6484p5.getClass();
        AbstractC2811aP2.a();
        C2329Wk c2329Wk = (C2329Wk) c6484p5.f;
        Objects.requireNonNull(c2329Wk);
        NM1 nm1 = (NM1) c6484p5.d;
        Objects.requireNonNull(nm1);
        C5447kw0 c5447kw0 = c2329Wk.b;
        Objects.requireNonNull(c5447kw0);
        c5447kw0.a();
        C5447kw0 c5447kw02 = c2329Wk.b;
        Objects.requireNonNull(c5447kw02);
        OJ2.g(c5447kw02.e).a(new WB1(nm1, 21), AbstractC7102rY2.n());
        ((WW) this.d).getClass();
        ((LC1) this.e).getClass();
    }

    public void i() {
        if (((AtomicBoolean) this.e).compareAndSet(false, true)) {
            KX2.d((AS) this.f, null, 0, new C4661hn1(this, null), 3);
        }
    }

    public void j(int i) {
        if (i <= 0) {
            return;
        }
        synchronized (this.b) {
            try {
            } catch (Exception unused) {
            } catch (Throwable th) {
                throw th;
            }
            if (((File) this.a).exists()) {
                ArrayList j = AbstractC1250Ma0.j((File) this.a);
                ArrayList arrayList = new ArrayList();
                Iterator it = j.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String str = (String) next;
                    if ((!AbstractC2396Xa2.p(str)) && EP2.b(str)) {
                        arrayList.add(next);
                    }
                }
                List F = SK.F(arrayList, i);
                if (F.isEmpty()) {
                    AbstractC1250Ma0.o((File) this.a, "");
                } else {
                    AbstractC1250Ma0.o((File) this.a, SK.R(F, "\n", null, "\n", null, 58));
                }
            }
        }
    }

    public ArrayList l() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        synchronized (this.b) {
            arrayList = new ArrayList();
            synchronized (this.b) {
                arrayList2 = new ArrayList((LinkedHashSet) this.c);
            }
            arrayList.addAll(arrayList2);
            synchronized (this.b) {
                arrayList3 = new ArrayList((LinkedHashSet) this.e);
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    public ColorStateList m(Context context, int i) {
        if (i == com.getmaya.android.R.drawable.abc_edit_text_material) {
            return AbstractC9082zT2.i(context, com.getmaya.android.R.color.abc_tint_edittext);
        }
        if (i == com.getmaya.android.R.drawable.abc_switch_track_mtrl_alpha) {
            return AbstractC9082zT2.i(context, com.getmaya.android.R.color.abc_tint_switch_track);
        }
        if (i != com.getmaya.android.R.drawable.abc_switch_thumb_material) {
            if (i == com.getmaya.android.R.drawable.abc_btn_default_mtrl_shape) {
                return h(context, AbstractC0153Bl2.c(context, com.getmaya.android.R.attr.colorButtonNormal));
            }
            if (i == com.getmaya.android.R.drawable.abc_btn_borderless_material) {
                return h(context, 0);
            }
            if (i == com.getmaya.android.R.drawable.abc_btn_colored_material) {
                return h(context, AbstractC0153Bl2.c(context, com.getmaya.android.R.attr.colorAccent));
            }
            if (i == com.getmaya.android.R.drawable.abc_spinner_mtrl_am_alpha || i == com.getmaya.android.R.drawable.abc_spinner_textfield_background_material) {
                return AbstractC9082zT2.i(context, com.getmaya.android.R.color.abc_tint_spinner);
            }
            if (e(i, (int[]) this.b)) {
                return AbstractC0153Bl2.d(context, com.getmaya.android.R.attr.colorControlNormal);
            }
            if (e(i, (int[]) this.e)) {
                return AbstractC9082zT2.i(context, com.getmaya.android.R.color.abc_tint_default);
            }
            if (e(i, (int[]) this.f)) {
                return AbstractC9082zT2.i(context, com.getmaya.android.R.color.abc_tint_btn_checkable);
            }
            if (i == com.getmaya.android.R.drawable.abc_seekbar_thumb_material) {
                return AbstractC9082zT2.i(context, com.getmaya.android.R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3];
        int[] iArr2 = new int[3];
        ColorStateList d = AbstractC0153Bl2.d(context, com.getmaya.android.R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = AbstractC0153Bl2.b;
            iArr2[0] = AbstractC0153Bl2.b(context, com.getmaya.android.R.attr.colorSwitchThumbNormal);
            iArr[1] = AbstractC0153Bl2.e;
            iArr2[1] = AbstractC0153Bl2.c(context, com.getmaya.android.R.attr.colorControlActivated);
            iArr[2] = AbstractC0153Bl2.f;
            iArr2[2] = AbstractC0153Bl2.c(context, com.getmaya.android.R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = AbstractC0153Bl2.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = AbstractC0153Bl2.e;
            iArr2[1] = AbstractC0153Bl2.c(context, com.getmaya.android.R.attr.colorControlActivated);
            iArr[2] = AbstractC0153Bl2.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean n() {
        long j;
        File file = (File) this.a;
        if (file.exists()) {
            j = file.length();
            return j != 0;
        }
        j = 0;
        if (j != 0) {
        }
    }

    public boolean o(ActionMode actionMode, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.c;
            if (interfaceC0439Ef0 != null) {
                interfaceC0439Ef0.a();
            }
        } else if (itemId == 1) {
            InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) this.d;
            if (interfaceC0439Ef02 != null) {
                interfaceC0439Ef02.a();
            }
        } else if (itemId == 2) {
            InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) this.e;
            if (interfaceC0439Ef03 != null) {
                interfaceC0439Ef03.a();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            InterfaceC0439Ef0 interfaceC0439Ef04 = (InterfaceC0439Ef0) this.f;
            if (interfaceC0439Ef04 != null) {
                interfaceC0439Ef04.a();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    public void p(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode".toString());
        }
        if (((InterfaceC0439Ef0) this.c) != null) {
            b(1, menu);
        }
        if (((InterfaceC0439Ef0) this.d) != null) {
            b(2, menu);
        }
        if (((InterfaceC0439Ef0) this.e) != null) {
            b(3, menu);
        }
        if (((InterfaceC0439Ef0) this.f) != null) {
            b(4, menu);
        }
    }

    public String s(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            String str = (String) ((ConcurrentLinkedQueue) this.c).poll();
            if (str == null) {
                break;
            }
            ((AtomicInteger) this.d).decrementAndGet();
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }

    public void t() {
        File file = (File) this.a;
        try {
            try {
                ArrayList j = AbstractC1250Ma0.j(file);
                ArrayList arrayList = new ArrayList();
                Iterator it = j.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String str = (String) next;
                    if ((!AbstractC2396Xa2.p(str)) && EP2.b(str)) {
                        arrayList.add(next);
                    }
                }
                List F = SK.F(arrayList, arrayList.size() / 2);
                AbstractC1250Ma0.o(file, F.isEmpty() ? "" : SK.R(F, "\n", null, "\n", null, 58));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            file.delete();
        }
    }

    public void u(String str) {
        if (str.length() == 0) {
            return;
        }
        synchronized (this.b) {
            try {
                try {
                    if (((File) this.a).length() > 1000000) {
                        t();
                    }
                    AbstractC1250Ma0.d((File) this.a, str);
                    ((File) this.a).length();
                    AbstractC1564Pa2.p0(90, str);
                } catch (Exception e) {
                    e.getMessage();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

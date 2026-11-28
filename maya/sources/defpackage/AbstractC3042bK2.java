package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: bK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3042bK2 {
    public static final long[] a = {600, 1800};

    public static final long a(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void b(C5129jf1 c5129jf1, InterfaceC0216Cb1 interfaceC0216Cb1, P8 p8, String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, InterfaceC0543Ff0 interfaceC0543Ff04, NU0 nu0, TO to, int i) {
        Object obj;
        to.d0(410432995);
        C2657Zo c2657Zo = C7363sb1.S;
        C0644Ge1 c0644Ge1 = C0644Ge1.X;
        C0644Ge1 c0644Ge12 = C0644Ge1.Y;
        int i2 = (-264241153) & i;
        to.c0(1618982084);
        boolean g = to.g(null) | to.g("home") | to.g(nu0);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            C4629hf1 c4629hf1 = new C4629hf1(c5129jf1.v, null);
            nu0.l(c4629hf1);
            C4378gf1 c4378gf1 = (C4378gf1) c4629hf1.a();
            Iterator it = c4629hf1.i.iterator();
            while (it.hasNext()) {
                AbstractC3876ef1 abstractC3876ef1 = (AbstractC3876ef1) it.next();
                if (abstractC3876ef1 != null) {
                    int i3 = abstractC3876ef1.T;
                    String str2 = abstractC3876ef1.U;
                    if (i3 == 0 && str2 == null) {
                        throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
                    }
                    if (c4378gf1.U != null && !(!TX2.b(str2, r14))) {
                        throw new IllegalArgumentException(("Destination " + abstractC3876ef1 + " cannot have the same route as graph " + c4378gf1).toString());
                    }
                    if (i3 == c4378gf1.T) {
                        throw new IllegalArgumentException(("Destination " + abstractC3876ef1 + " cannot have the same id as graph " + c4378gf1).toString());
                    }
                    C8494x72 c8494x72 = c4378gf1.W;
                    AbstractC3876ef1 abstractC3876ef12 = (AbstractC3876ef1) c8494x72.d(i3);
                    if (abstractC3876ef12 == abstractC3876ef1) {
                        continue;
                    } else {
                        if (abstractC3876ef1.O != null) {
                            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
                        }
                        if (abstractC3876ef12 != null) {
                            abstractC3876ef12.O = null;
                        }
                        abstractC3876ef1.O = c4378gf1;
                        c8494x72.f(abstractC3876ef1.T, abstractC3876ef1);
                    }
                }
            }
            String str3 = c4629hf1.h;
            if (str3 == null) {
                if (c4629hf1.c == null) {
                    throw new IllegalStateException("You must set a start destination id");
                }
                throw new IllegalStateException("You must set a start destination route");
            }
            if (!(!str3.equals(c4378gf1.U))) {
                throw new IllegalArgumentException(("Start destination " + str3 + " cannot use the same route as the graph " + c4378gf1).toString());
            }
            if (!(!AbstractC2396Xa2.p(str3))) {
                throw new IllegalArgumentException("Cannot have an empty start destination route".toString());
            }
            c4378gf1.X = "android-app://androidx.navigation/".concat(str3).hashCode();
            c4378gf1.Z = str3;
            to.l0(c4378gf1);
            obj = c4378gf1;
        } else {
            obj = Q;
        }
        to.r(false);
        int i4 = i2 >> 3;
        c(c5129jf1, (C4378gf1) obj, interfaceC0216Cb1, c2657Zo, c0644Ge1, c0644Ge12, c0644Ge1, c0644Ge12, to, (i & 896) | 72 | (i & 7168) | (57344 & i4) | (i4 & 458752));
        C5276kF1 v = to.v();
        if (v == null) {
            return;
        }
        v.d = new C0755Hg0(c5129jf1, interfaceC0216Cb1, c2657Zo, (String) null, c0644Ge1, c0644Ge12, c0644Ge1, c0644Ge12, nu0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C5129jf1 c5129jf1, C4378gf1 c4378gf1, InterfaceC0216Cb1 interfaceC0216Cb1, P8 p8, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, InterfaceC0543Ff0 interfaceC0543Ff04, TO to, int i) {
        InterfaceC9036zI0 interfaceC9036zI0;
        AO ao;
        AO ao2;
        C0128Bf1 c0128Bf1;
        TO to2;
        boolean z;
        boolean z2;
        Object obj;
        Activity activity;
        Intent intent;
        int[] intArray;
        ArrayList parcelableArrayList;
        Bundle bundle;
        int[] iArr;
        ArrayList arrayList;
        C3626df1 f;
        int[] p0;
        ArrayList arrayList2;
        int length;
        int i2;
        String str;
        Bundle bundle2;
        int i3;
        boolean z3;
        AbstractC3876ef1 j;
        Bundle bundle3;
        ArrayList<String> stringArrayList;
        int i4 = 0;
        to.d0(-1818191915);
        InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        InterfaceC0713Gv2 a2 = AbstractC7798uL0.a(to);
        if (a2 == null) {
            throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner".toString());
        }
        C0609Fv2 e = a2.e();
        C2515Ye1 c2515Ye1 = c5129jf1.p;
        C2411Xe1 c2411Xe1 = C2515Ye1.c;
        boolean b = TX2.b(c2515Ye1, (C2515Ye1) new C1121Kt2(e, c2411Xe1, i4).d(AbstractC5784mH1.a(C2515Ye1.class)));
        C3886ei c3886ei = c5129jf1.g;
        if (!b) {
            if (!c3886ei.isEmpty()) {
                throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
            }
            c5129jf1.p = (C2515Ye1) new C1121Kt2(e, c2411Xe1, i4).d(AbstractC5784mH1.a(C2515Ye1.class));
        }
        boolean b2 = TX2.b(c5129jf1.c, c4378gf1);
        C0128Bf1 c0128Bf12 = c5129jf1.v;
        boolean z4 = true;
        if (b2) {
            interfaceC9036zI0 = interfaceC9036zI02;
            ao = null;
            C8494x72 c8494x72 = c4378gf1.W;
            int g = c8494x72.g();
            for (int i5 = 0; i5 < g; i5++) {
                AbstractC3876ef1 abstractC3876ef1 = (AbstractC3876ef1) c8494x72.h(i5);
                int e2 = c5129jf1.c.W.e(i5);
                C8494x72 c8494x722 = c5129jf1.c.W;
                if (c8494x722.N) {
                    AbstractC6817qP2.a(c8494x722);
                }
                int a3 = AbstractC3539dJ2.a(c8494x722.Q, e2, c8494x722.O);
                if (a3 >= 0) {
                    Object[] objArr = c8494x722.P;
                    Object obj2 = objArr[a3];
                    objArr[a3] = abstractC3876ef1;
                }
            }
            Iterator it = c3886ei.iterator();
            while (it.hasNext()) {
                C1995Te1 c1995Te1 = (C1995Te1) it.next();
                int i6 = AbstractC3876ef1.V;
                C3076bT0 c3076bT0 = new C3076bT0(XT1.m(XT1.h(c1995Te1.O, C0644Ge1.U)));
                AbstractC3876ef1 abstractC3876ef12 = c5129jf1.c;
                Iterator it2 = c3076bT0.iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((WK1) it2).O;
                    if (listIterator.hasPrevious()) {
                        AbstractC3876ef1 abstractC3876ef13 = (AbstractC3876ef1) listIterator.previous();
                        if ((!TX2.b(abstractC3876ef13, c5129jf1.c) || !TX2.b(abstractC3876ef12, c4378gf1)) && (abstractC3876ef12 instanceof C4378gf1)) {
                            abstractC3876ef12 = ((C4378gf1) abstractC3876ef12).j(abstractC3876ef13.T, true);
                        }
                    }
                }
                c1995Te1.O = abstractC3876ef12;
            }
        } else {
            C4378gf1 c4378gf12 = c5129jf1.c;
            LinkedHashMap linkedHashMap = c5129jf1.w;
            if (c4378gf12 != null) {
                Iterator it3 = new ArrayList(c5129jf1.m.keySet()).iterator();
                while (it3.hasNext()) {
                    int intValue = ((Integer) it3.next()).intValue();
                    Iterator it4 = linkedHashMap.values().iterator();
                    while (it4.hasNext()) {
                        ((C2307We1) it4.next()).d = z4;
                        it3 = it3;
                    }
                    Iterator it5 = it3;
                    boolean q = c5129jf1.q(intValue, null, new C6380of1(false, z4, -1, false, false, -1, -1, -1, -1));
                    for (Iterator it6 = linkedHashMap.values().iterator(); it6.hasNext(); it6 = it6) {
                        ((C2307We1) it6.next()).d = false;
                    }
                    if (q) {
                        c5129jf1.l(intValue, true, false);
                    }
                    it3 = it5;
                    z4 = true;
                }
                c5129jf1.l(c4378gf12.T, true, false);
            }
            c5129jf1.c = c4378gf1;
            Bundle bundle4 = c5129jf1.d;
            if (bundle4 != null && (stringArrayList = bundle4.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
                Iterator<String> it7 = stringArrayList.iterator();
                while (it7.hasNext()) {
                    String next = it7.next();
                    c0128Bf12.b(next);
                    bundle4.getBundle(next);
                }
            }
            Parcelable[] parcelableArr = c5129jf1.e;
            Context context = c5129jf1.a;
            if (parcelableArr != null) {
                int length2 = parcelableArr.length;
                int i7 = 0;
                while (i7 < length2) {
                    Parcelable[] parcelableArr2 = parcelableArr;
                    C2203Ve1 c2203Ve1 = (C2203Ve1) parcelableArr[i7];
                    int i8 = length2;
                    int i9 = c2203Ve1.O;
                    AbstractC3876ef1 d = c5129jf1.d(i9);
                    if (d == null) {
                        int i10 = AbstractC3876ef1.V;
                        StringBuilder g2 = AbstractC8232w42.g("Restoring the Navigation back stack failed: destination ", UJ2.c(context, i9), " cannot be found from the current destination ");
                        g2.append(c5129jf1.f());
                        throw new IllegalStateException(g2.toString());
                    }
                    EnumC6037nI0 g3 = c5129jf1.g();
                    C2515Ye1 c2515Ye12 = c5129jf1.p;
                    Bundle bundle5 = c2203Ve1.P;
                    if (bundle5 != null) {
                        bundle5.setClassLoader(context.getClassLoader());
                        bundle3 = bundle5;
                    } else {
                        bundle3 = null;
                    }
                    C1995Te1 c1995Te12 = new C1995Te1(context, d, bundle3, g3, c2515Ye12, c2203Ve1.N, c2203Ve1.Q);
                    AbstractC0024Af1 b3 = c0128Bf12.b(d.N);
                    Object obj3 = linkedHashMap.get(b3);
                    Object obj4 = obj3;
                    if (obj3 == null) {
                        C2307We1 c2307We1 = new C2307We1(c5129jf1, b3);
                        linkedHashMap.put(b3, c2307We1);
                        obj4 = c2307We1;
                    }
                    c3886ei.h(c1995Te12);
                    ((C2307We1) obj4).a(c1995Te12);
                    C4378gf1 c4378gf13 = c1995Te12.O.O;
                    if (c4378gf13 != null) {
                        c5129jf1.h(c1995Te12, c5129jf1.e(c4378gf13.T));
                    }
                    i7++;
                    parcelableArr = parcelableArr2;
                    length2 = i8;
                }
                c5129jf1.t();
                c5129jf1.e = null;
            }
            Collection values = CP0.m(c0128Bf12.a).values();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : values) {
                if (!((AbstractC0024Af1) obj5).b) {
                    arrayList3.add(obj5);
                }
            }
            Iterator it8 = arrayList3.iterator();
            while (it8.hasNext()) {
                AbstractC0024Af1 abstractC0024Af1 = (AbstractC0024Af1) it8.next();
                Object obj6 = linkedHashMap.get(abstractC0024Af1);
                if (obj6 == null) {
                    obj6 = new C2307We1(c5129jf1, abstractC0024Af1);
                    linkedHashMap.put(abstractC0024Af1, obj6);
                }
                abstractC0024Af1.a = (C2307We1) obj6;
                abstractC0024Af1.b = true;
            }
            if (c5129jf1.c == null || !c3886ei.isEmpty()) {
                interfaceC9036zI0 = interfaceC9036zI02;
                ao = null;
                c5129jf1.b();
            } else {
                if (c5129jf1.f || (activity = c5129jf1.b) == null || (intent = activity.getIntent()) == null) {
                    interfaceC9036zI0 = interfaceC9036zI02;
                } else {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        try {
                            intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                        } catch (Exception unused) {
                            intent.toString();
                        }
                        parcelableArrayList = extras == null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
                        Bundle bundle6 = new Bundle();
                        bundle = extras == null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                        if (bundle != null) {
                            bundle6.putAll(bundle);
                        }
                        if (intArray != null || intArray.length == 0) {
                            iArr = intArray;
                            arrayList = parcelableArrayList;
                            interfaceC9036zI0 = interfaceC9036zI02;
                            f = c5129jf1.c.f(new C4526hF2(intent.getData(), intent.getAction(), intent.getType(), 28));
                            if (f != null) {
                                AbstractC3876ef1 abstractC3876ef14 = f.N;
                                abstractC3876ef14.getClass();
                                C3886ei c3886ei2 = new C3886ei();
                                AbstractC3876ef1 abstractC3876ef15 = abstractC3876ef14;
                                while (true) {
                                    C4378gf1 c4378gf14 = abstractC3876ef15.O;
                                    if (c4378gf14 == null || c4378gf14.X != abstractC3876ef15.T) {
                                        c3886ei2.f(abstractC3876ef15);
                                    }
                                    if (!TX2.b(c4378gf14, null) && c4378gf14 != null) {
                                        abstractC3876ef15 = c4378gf14;
                                    }
                                }
                                List q0 = SK.q0(c3886ei2);
                                ArrayList arrayList4 = new ArrayList(UK.t(q0, 10));
                                Iterator it9 = q0.iterator();
                                while (it9.hasNext()) {
                                    arrayList4.add(Integer.valueOf(((AbstractC3876ef1) it9.next()).T));
                                }
                                p0 = SK.p0(arrayList4);
                                Bundle e3 = abstractC3876ef14.e(f.O);
                                if (e3 != null) {
                                    bundle6.putAll(e3);
                                }
                                arrayList2 = null;
                                if (p0 != null && p0.length != 0) {
                                    C4378gf1 c4378gf15 = c5129jf1.c;
                                    length = p0.length;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < length) {
                                            str = null;
                                            break;
                                        }
                                        int i11 = p0[i2];
                                        if (i2 == 0) {
                                            j = c5129jf1.c;
                                            i3 = length;
                                            if (j.T != i11) {
                                                j = null;
                                            }
                                            z3 = true;
                                        } else {
                                            i3 = length;
                                            z3 = true;
                                            j = c4378gf15.j(i11, true);
                                        }
                                        if (j == null) {
                                            int i12 = AbstractC3876ef1.V;
                                            str = UJ2.c(context, i11);
                                            break;
                                        }
                                        if (i2 != p0.length - (z3 ? 1 : 0) && (j instanceof C4378gf1)) {
                                            C4378gf1 c4378gf16 = (C4378gf1) j;
                                            while (c4378gf16.j(c4378gf16.X, z3) instanceof C4378gf1) {
                                                c4378gf16 = (C4378gf1) c4378gf16.j(c4378gf16.X, z3);
                                                z3 = true;
                                            }
                                            c4378gf15 = c4378gf16;
                                        }
                                        i2++;
                                        length = i3;
                                    }
                                    if (str == null) {
                                        intent.toString();
                                    } else {
                                        bundle6.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                        int length3 = p0.length;
                                        Bundle[] bundleArr = new Bundle[length3];
                                        for (int i13 = 0; i13 < length3; i13++) {
                                            Bundle bundle7 = new Bundle();
                                            bundle7.putAll(bundle6);
                                            if (arrayList2 != null && (bundle2 = (Bundle) arrayList2.get(i13)) != null) {
                                                bundle7.putAll(bundle2);
                                            }
                                            bundleArr[i13] = bundle7;
                                        }
                                        int flags = intent.getFlags();
                                        int i14 = 268435456 & flags;
                                        if (i14 == 0 || (flags & 32768) != 0) {
                                            int i15 = 0;
                                            if (i14 == 0) {
                                                boolean z5 = true;
                                                C4378gf1 c4378gf17 = c5129jf1.c;
                                                int length4 = p0.length;
                                                int i16 = 0;
                                                while (i16 < length4) {
                                                    int i17 = p0[i16];
                                                    Bundle bundle8 = bundleArr[i16];
                                                    AbstractC3876ef1 j2 = i16 == 0 ? c5129jf1.c : c4378gf17.j(i17, z5);
                                                    if (j2 == null) {
                                                        int i18 = AbstractC3876ef1.V;
                                                        throw new IllegalStateException("Deep Linking failed: destination " + UJ2.c(context, i17) + " cannot be found in graph " + c4378gf17);
                                                    }
                                                    if (i16 == p0.length - (z5 ? 1 : 0)) {
                                                        c5129jf1.j(j2, bundle8, new C6380of1(false, false, c5129jf1.c.T, true, false, 0, 0, -1, -1));
                                                    } else if (j2 instanceof C4378gf1) {
                                                        C4378gf1 c4378gf18 = (C4378gf1) j2;
                                                        while (c4378gf18.j(c4378gf18.X, z5) instanceof C4378gf1) {
                                                            c4378gf18 = (C4378gf1) c4378gf18.j(c4378gf18.X, z5);
                                                            z5 = true;
                                                        }
                                                        c4378gf17 = c4378gf18;
                                                    }
                                                    i16++;
                                                    z5 = true;
                                                }
                                                c5129jf1.f = z5 ? 1 : 0;
                                            } else if (!c3886ei.isEmpty()) {
                                                c5129jf1.l(c5129jf1.c.T, true, false);
                                                while (i15 < p0.length) {
                                                    int i19 = p0[i15];
                                                    int i20 = i15 + 1;
                                                    Bundle bundle9 = bundleArr[i15];
                                                    AbstractC3876ef1 d2 = c5129jf1.d(i19);
                                                    if (d2 == null) {
                                                        int i21 = AbstractC3876ef1.V;
                                                        StringBuilder g4 = AbstractC8232w42.g("Deep Linking failed: destination ", UJ2.c(context, i19), " cannot be found from the current destination ");
                                                        g4.append(c5129jf1.f());
                                                        throw new IllegalStateException(g4.toString());
                                                    }
                                                    c5129jf1.j(d2, bundle9, AbstractC3292cK2.b(new C80(25, d2, c5129jf1)));
                                                    i15 = i20;
                                                }
                                                c5129jf1.f = true;
                                            }
                                        } else {
                                            intent.addFlags(32768);
                                            ArrayList arrayList5 = new ArrayList();
                                            ComponentName component = intent.getComponent();
                                            if (component == null) {
                                                component = intent.resolveActivity(context.getPackageManager());
                                            }
                                            if (component != null) {
                                                int size = arrayList5.size();
                                                try {
                                                    for (Intent a4 = AbstractC4044fK2.a(context, component); a4 != null; a4 = AbstractC4044fK2.a(context, a4.getComponent())) {
                                                        arrayList5.add(size, a4);
                                                    }
                                                } catch (PackageManager.NameNotFoundException e4) {
                                                    throw new IllegalArgumentException(e4);
                                                }
                                            }
                                            arrayList5.add(intent);
                                            if (arrayList5.isEmpty()) {
                                                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
                                            }
                                            Intent[] intentArr = (Intent[]) arrayList5.toArray(new Intent[0]);
                                            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                                            context.startActivities(intentArr, null);
                                            activity.finish();
                                            activity.overridePendingTransition(0, 0);
                                        }
                                        ao = null;
                                    }
                                }
                            }
                        } else {
                            interfaceC9036zI0 = interfaceC9036zI02;
                            iArr = intArray;
                            arrayList = parcelableArrayList;
                        }
                        p0 = iArr;
                        arrayList2 = arrayList;
                        if (p0 != null) {
                            C4378gf1 c4378gf152 = c5129jf1.c;
                            length = p0.length;
                            i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                }
                                i2++;
                                length = i3;
                            }
                            if (str == null) {
                            }
                        }
                    }
                    intArray = null;
                    if (extras == null) {
                    }
                    Bundle bundle62 = new Bundle();
                    if (extras == null) {
                    }
                    if (bundle != null) {
                    }
                    if (intArray != null) {
                    }
                    iArr = intArray;
                    arrayList = parcelableArrayList;
                    interfaceC9036zI0 = interfaceC9036zI02;
                    f = c5129jf1.c.f(new C4526hF2(intent.getData(), intent.getAction(), intent.getType(), 28));
                    if (f != null) {
                    }
                    p0 = iArr;
                    arrayList2 = arrayList;
                    if (p0 != null) {
                    }
                }
                ao = null;
                c5129jf1.j(c5129jf1.c, null, null);
            }
        }
        AbstractC0024Af1 b4 = c0128Bf12.b("composable");
        AO ao3 = b4 instanceof AO ? (AO) b4 : ao;
        if (ao3 == null) {
            C5276kF1 v = to.v();
            if (v == null) {
                return;
            }
            v.d = new C5630lf1(c5129jf1, c4378gf1, interfaceC0216Cb1, p8, interfaceC0543Ff0, interfaceC0543Ff02, interfaceC0543Ff03, interfaceC0543Ff04, i, 1);
            return;
        }
        PU2.a(((List) AbstractC6217o03.b(ao3.b().e, to).getValue()).size() > 1, new C8584xU0(c5129jf1, 6), to, 0, 0);
        InterfaceC9036zI0 interfaceC9036zI03 = interfaceC9036zI0;
        AbstractC6793qJ2.b(interfaceC9036zI03, new C80(26, c5129jf1, interfaceC9036zI03), to);
        C3554dN1 a5 = AbstractC4100fY2.a(to);
        InterfaceC1367Nd1 b5 = AbstractC6217o03.b(c5129jf1.j, to);
        to.c0(-492369756);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        Object obj7 = Q;
        if (Q == c0767Hj0) {
            C2840aX e5 = AbstractC6217o03.e(new C8179vs(b5, 5));
            to.l0(e5);
            obj7 = e5;
        }
        to.r(false);
        J92 j92 = (J92) obj7;
        C1995Te1 c1995Te13 = (C1995Te1) SK.T((List) j92.getValue());
        to.c0(-492369756);
        Object Q2 = to.Q();
        Object obj8 = Q2;
        if (Q2 == c0767Hj0) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            to.l0(linkedHashMap2);
            obj8 = linkedHashMap2;
        }
        to.r(false);
        Map map = (Map) obj8;
        to.c0(1822177954);
        if (c1995Te13 != null) {
            to.c0(1618982084);
            boolean g5 = to.g(ao3) | to.g(interfaceC0543Ff03) | to.g(interfaceC0543Ff0);
            Object Q3 = to.Q();
            if (g5 || Q3 == c0767Hj0) {
                z2 = false;
                C5880mf1 c5880mf1 = new C5880mf1(ao3, interfaceC0543Ff03, interfaceC0543Ff0, false ? 1 : 0);
                to.l0(c5880mf1);
                obj = c5880mf1;
            } else {
                z2 = false;
                obj = Q3;
            }
            to.r(z2);
            InterfaceC0543Ff0 interfaceC0543Ff05 = (InterfaceC0543Ff0) obj;
            to.c0(1618982084);
            boolean g6 = to.g(ao3) | to.g(interfaceC0543Ff04) | to.g(interfaceC0543Ff02);
            Object Q4 = to.Q();
            Object obj9 = Q4;
            if (g6 || Q4 == c0767Hj0) {
                C5880mf1 c5880mf12 = new C5880mf1(ao3, interfaceC0543Ff04, interfaceC0543Ff02, 1);
                to.l0(c5880mf12);
                obj9 = c5880mf12;
            }
            to.r(false);
            C1620Po2 c = AbstractC2036To2.c(c1995Te13, "entry", to, 56, 0);
            ao2 = null;
            to2 = to;
            AbstractC4331gT2.a(c, interfaceC0216Cb1, new P2(map, ao3, interfaceC0543Ff05, (InterfaceC0543Ff0) obj9, j92, 11), p8, C0644Ge1.W, AbstractC1416Np2.j(-1440061047, to, new C4523hF(2, a5, j92)), to, ((i >> 3) & 112) | 221184 | (i & 7168));
            Object c2 = c.c();
            Object value = c.d.getValue();
            c0128Bf1 = c0128Bf12;
            AbstractC6793qJ2.f(c2, value, new C5380kf1(c, map, j92, ao3, null), to2);
            Boolean bool = Boolean.TRUE;
            to2.c0(511388516);
            boolean g7 = to2.g(j92) | to2.g(ao3);
            Object Q5 = to.Q();
            if (g7 || Q5 == c0767Hj0) {
                Q5 = new C80(27, j92, ao3);
                to2.l0(Q5);
            }
            z = false;
            to2.r(false);
            AbstractC6793qJ2.b(bool, (InterfaceC0543Ff0) Q5, to2);
        } else {
            ao2 = ao;
            c0128Bf1 = c0128Bf12;
            to2 = to;
            z = false;
        }
        to2.r(z);
        AbstractC0024Af1 b6 = c0128Bf1.b("dialog");
        C3846eY c3846eY = b6 instanceof C3846eY ? (C3846eY) b6 : ao2;
        if (c3846eY == 0) {
            C5276kF1 v2 = to.v();
            if (v2 == null) {
                return;
            }
            v2.d = new C5630lf1(c5129jf1, c4378gf1, interfaceC0216Cb1, p8, interfaceC0543Ff0, interfaceC0543Ff02, interfaceC0543Ff03, interfaceC0543Ff04, i, 2);
            return;
        }
        GJ2.a(c3846eY, to2, 0);
        C5276kF1 v3 = to.v();
        if (v3 == null) {
            return;
        }
        v3.d = new C5630lf1(c5129jf1, c4378gf1, interfaceC0216Cb1, p8, interfaceC0543Ff0, interfaceC0543Ff02, interfaceC0543Ff03, interfaceC0543Ff04, i, 0);
    }
}

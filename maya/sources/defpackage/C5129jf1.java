package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: jf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5129jf1 {
    public int A;
    public final ArrayList B;
    public final C8601xY1 C;
    public final KE1 D;
    public final Context a;
    public final Activity b;
    public C4378gf1 c;
    public Bundle d;
    public Parcelable[] e;
    public boolean f;
    public final C3886ei g;
    public final M92 h;
    public final M92 i;
    public final ME1 j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public InterfaceC9036zI0 o;
    public C2515Ye1 p;
    public final CopyOnWriteArrayList q;
    public EnumC6037nI0 r;
    public final C8717y1 s;
    public final X70 t;
    public final boolean u;
    public final C0128Bf1 v;
    public final LinkedHashMap w;
    public InterfaceC0543Ff0 x;
    public InterfaceC0543Ff0 y;
    public final LinkedHashMap z;

    public C5129jf1(Context context) {
        Object obj;
        this.a = context;
        Iterator it = XT1.h(context, C0644Ge1.R).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.b = (Activity) obj;
        this.g = new C3886ei();
        H30 h30 = H30.N;
        this.h = AbstractC8066vP2.b(h30);
        M92 b = AbstractC8066vP2.b(h30);
        this.i = b;
        this.j = new ME1(b);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.q = new CopyOnWriteArrayList();
        this.r = EnumC6037nI0.O;
        this.s = new C8717y1(this, 1);
        this.t = new X70(this, 2);
        this.u = true;
        C0128Bf1 c0128Bf1 = new C0128Bf1();
        this.v = c0128Bf1;
        this.w = new LinkedHashMap();
        this.z = new LinkedHashMap();
        c0128Bf1.a(new C4879if1(c0128Bf1));
        c0128Bf1.a(new E2(this.a));
        this.B = new ArrayList();
        C8601xY1 c = AbstractC4315gP2.c(1, 0, 2, 2);
        this.C = c;
        this.D = new KE1(c);
    }

    public static /* synthetic */ void o(C5129jf1 c5129jf1, C1995Te1 c1995Te1) {
        c5129jf1.n(c1995Te1, false, new C3886ei());
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0183, code lost:
    
        r6.f(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0186, code lost:
    
        r2 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x018e, code lost:
    
        if (r2.hasNext() == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0190, code lost:
    
        r4 = (defpackage.C1995Te1) r2.next();
        r5 = r16.w.get(r16.v.b(r4.O.N));
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a6, code lost:
    
        if (r5 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01a8, code lost:
    
        ((defpackage.C2307We1) r5).a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c6, code lost:
    
        throw new java.lang.IllegalStateException(defpackage.AbstractC6454oy.g(new java.lang.StringBuilder("NavigatorBackStack for "), r17.N, " should already be created").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c7, code lost:
    
        r9.addAll(r6);
        r9.h(r19);
        r1 = defpackage.SK.e0(r19, r6).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d9, code lost:
    
        if (r1.hasNext() == false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        r2 = (defpackage.C1995Te1) r1.next();
        r3 = r2.O.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01e5, code lost:
    
        if (r3 == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01e7, code lost:
    
        h(r2, e(r3.T));
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01f1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0146, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x009d, code lost:
    
        r10 = ((defpackage.C1995Te1) r6.first()).O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        r6 = new defpackage.C3886ei();
        r10 = r17 instanceof defpackage.C4378gf1;
        r11 = r16.a;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r10 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        r10 = r10.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r10 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        r13 = r20.listIterator(r20.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r13.hasPrevious() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        r14 = r13.previous();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (defpackage.TX2.b(((defpackage.C1995Te1) r14).O, r10) == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        r14 = (defpackage.C1995Te1) r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r14 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        r14 = defpackage.C3160bo0.h(r11, r10, r18, g(), r16.p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        r6.f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if ((!r9.isEmpty()) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0012, code lost:
    
        if (r6 == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (((defpackage.C1995Te1) r9.last()).O != r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        o(r16, (defpackage.C1995Te1) r9.last());
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        if (r10 == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        if (r10 != r17) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
    
        if (r6.isEmpty() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
    
        if (r10 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        if (d(r10.T) == r10) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00af, code lost:
    
        r10 = r10.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
    
        if (r10 == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b3, code lost:
    
        if (r18 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if (r9.isEmpty() != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b9, code lost:
    
        if (r18.isEmpty() != r7) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00bb, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00be, code lost:
    
        r14 = r20.listIterator(r20.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ca, code lost:
    
        if (r14.hasPrevious() == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cc, code lost:
    
        r15 = r14.previous();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d9, code lost:
    
        if (defpackage.TX2.b(((defpackage.C1995Te1) r15).O, r10) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00df, code lost:
    
        r15 = (defpackage.C1995Te1) r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e1, code lost:
    
        if (r15 != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e3, code lost:
    
        r15 = defpackage.C3160bo0.h(r11, r10, r10.e(r13), g(), r16.p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f1, code lost:
    
        r6.f(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f4, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00de, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00bd, code lost:
    
        r13 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if ((((defpackage.C1995Te1) r9.last()).O instanceof defpackage.InterfaceC0735Hb0) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fa, code lost:
    
        if (r6.isEmpty() == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00fd, code lost:
    
        r5 = ((defpackage.C1995Te1) r6.first()).O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0109, code lost:
    
        if (r9.isEmpty() != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0115, code lost:
    
        if ((((defpackage.C1995Te1) r9.last()).O instanceof defpackage.C4378gf1) == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0127, code lost:
    
        if (((defpackage.C4378gf1) ((defpackage.C1995Te1) r9.last()).O).j(r5.T, false) != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0129, code lost:
    
        o(r16, (defpackage.C1995Te1) r9.last());
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0133, code lost:
    
        r5 = (defpackage.C1995Te1) r9.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0139, code lost:
    
        if (r5 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        r5 = (defpackage.C1995Te1) r6.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0141, code lost:
    
        if (r5 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0143, code lost:
    
        r5 = r5.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x014d, code lost:
    
        if (defpackage.TX2.b(r5, r16.c) != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (l(((defpackage.C1995Te1) r9.last()).O.T, true, false) != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x014f, code lost:
    
        r4 = r20.listIterator(r20.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x015b, code lost:
    
        if (r4.hasPrevious() == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x015d, code lost:
    
        r5 = r4.previous();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016c, code lost:
    
        if (defpackage.TX2.b(((defpackage.C1995Te1) r5).O, r16.c) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x016e, code lost:
    
        r12 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x016f, code lost:
    
        r12 = (defpackage.C1995Te1) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0171, code lost:
    
        if (r12 != null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0173, code lost:
    
        r4 = r16.c;
        r12 = defpackage.C3160bo0.h(r11, r4, r4.e(r18), g(), r16.p);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(AbstractC3876ef1 abstractC3876ef1, Bundle bundle, C1995Te1 c1995Te1, List list) {
        AbstractC3876ef1 abstractC3876ef12 = c1995Te1.O;
        boolean z = abstractC3876ef12 instanceof InterfaceC0735Hb0;
        boolean z2 = true;
        C3886ei c3886ei = this.g;
    }

    public final boolean b() {
        C3886ei c3886ei;
        while (true) {
            c3886ei = this.g;
            if (c3886ei.isEmpty() || !(((C1995Te1) c3886ei.last()).O instanceof C4378gf1)) {
                break;
            }
            o(this, (C1995Te1) c3886ei.last());
        }
        C1995Te1 c1995Te1 = (C1995Te1) c3886ei.m();
        ArrayList arrayList = this.B;
        if (c1995Te1 != null) {
            arrayList.add(c1995Te1);
        }
        this.A++;
        s();
        int i = this.A - 1;
        this.A = i;
        if (i == 0) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C1995Te1 c1995Te12 = (C1995Te1) it.next();
                Iterator it2 = this.q.iterator();
                if (it2.hasNext()) {
                    AbstractC8232w42.l(it2.next());
                    AbstractC3876ef1 abstractC3876ef1 = c1995Te12.O;
                    c1995Te12.g();
                    throw null;
                }
                this.C.o(c1995Te12);
            }
            ArrayList arrayList3 = new ArrayList(c3886ei);
            M92 m92 = this.h;
            m92.getClass();
            m92.j(null, arrayList3);
            ArrayList p = p();
            M92 m922 = this.i;
            m922.getClass();
            m922.j(null, p);
        }
        return c1995Te1 != null;
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, QG1] */
    public final boolean c(ArrayList arrayList, AbstractC3876ef1 abstractC3876ef1, boolean z, boolean z2) {
        String str;
        String str2;
        ?? obj = new Object();
        C3886ei c3886ei = new C3886ei();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            AbstractC0024Af1 abstractC0024Af1 = (AbstractC0024Af1) it.next();
            ?? obj2 = new Object();
            C1995Te1 c1995Te1 = (C1995Te1) this.g.last();
            this.y = new YQ(obj2, obj, this, z2, c3886ei, 2);
            abstractC0024Af1.e(c1995Te1, z2);
            str = null;
            this.y = null;
            if (!obj2.N) {
                break;
            }
        }
        if (z2) {
            LinkedHashMap linkedHashMap = this.m;
            if (!z) {
                C2394Xa0 c2394Xa0 = new C2394Xa0(new C1590Ph0(2, XT1.h(abstractC3876ef1, C0644Ge1.S), new IU0(this, 2)));
                while (c2394Xa0.hasNext()) {
                    Integer valueOf = Integer.valueOf(((AbstractC3876ef1) c2394Xa0.next()).T);
                    C2203Ve1 c2203Ve1 = (C2203Ve1) c3886ei.k();
                    linkedHashMap.put(valueOf, c2203Ve1 != null ? c2203Ve1.N : str);
                }
            }
            if (!c3886ei.isEmpty()) {
                C2203Ve1 c2203Ve12 = (C2203Ve1) c3886ei.first();
                C2394Xa0 c2394Xa02 = new C2394Xa0(new C1590Ph0(2, XT1.h(d(c2203Ve12.O), C0644Ge1.T), new IU0(this, 3)));
                while (true) {
                    boolean hasNext = c2394Xa02.hasNext();
                    str2 = c2203Ve12.N;
                    if (!hasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((AbstractC3876ef1) c2394Xa02.next()).T), str2);
                }
                if (linkedHashMap.values().contains(str2)) {
                    this.n.put(str2, c3886ei);
                }
            }
        }
        t();
        return obj.N;
    }

    public final AbstractC3876ef1 d(int i) {
        AbstractC3876ef1 abstractC3876ef1;
        C4378gf1 c4378gf1 = this.c;
        if (c4378gf1 == null) {
            return null;
        }
        if (c4378gf1.T == i) {
            return c4378gf1;
        }
        C1995Te1 c1995Te1 = (C1995Te1) this.g.m();
        if (c1995Te1 == null || (abstractC3876ef1 = c1995Te1.O) == null) {
            abstractC3876ef1 = this.c;
        }
        if (abstractC3876ef1.T == i) {
            return abstractC3876ef1;
        }
        return (abstractC3876ef1 instanceof C4378gf1 ? (C4378gf1) abstractC3876ef1 : abstractC3876ef1.O).j(i, true);
    }

    public final C1995Te1 e(int i) {
        Object obj;
        C3886ei c3886ei = this.g;
        ListIterator<E> listIterator = c3886ei.listIterator(c3886ei.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((C1995Te1) obj).O.T == i) {
                break;
            }
        }
        C1995Te1 c1995Te1 = (C1995Te1) obj;
        if (c1995Te1 != null) {
            return c1995Te1;
        }
        StringBuilder h = AbstractC1815Rl1.h("No destination with ID ", i, " is on the NavController's back stack. The current destination is ");
        h.append(f());
        throw new IllegalArgumentException(h.toString().toString());
    }

    public final AbstractC3876ef1 f() {
        C1995Te1 c1995Te1 = (C1995Te1) this.g.m();
        if (c1995Te1 != null) {
            return c1995Te1.O;
        }
        return null;
    }

    public final EnumC6037nI0 g() {
        return this.o == null ? EnumC6037nI0.P : this.r;
    }

    public final void h(C1995Te1 c1995Te1, C1995Te1 c1995Te12) {
        this.k.put(c1995Te1, c1995Te12);
        LinkedHashMap linkedHashMap = this.l;
        if (linkedHashMap.get(c1995Te12) == null) {
            linkedHashMap.put(c1995Te12, new AtomicInteger(0));
        }
        ((AtomicInteger) linkedHashMap.get(c1995Te12)).incrementAndGet();
    }

    public final void i(InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        C6380of1 b = AbstractC3292cK2.b(interfaceC0543Ff0);
        int i = AbstractC3876ef1.V;
        Uri parse = Uri.parse(UJ2.b(str));
        Object obj = null;
        C4526hF2 c4526hF2 = new C4526hF2(parse, obj, obj, 28);
        C4378gf1 c4378gf1 = this.c;
        if (c4378gf1 == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + c4526hF2 + ". Navigation graph has not been set for NavController " + this + '.').toString());
        }
        C3626df1 f = c4378gf1.f(c4526hF2);
        if (f == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + c4526hF2 + " cannot be found in the navigation graph " + this.c);
        }
        AbstractC3876ef1 abstractC3876ef1 = f.N;
        Bundle e = abstractC3876ef1.e(f.O);
        if (e == null) {
            e = new Bundle();
        }
        Intent intent = new Intent();
        intent.setDataAndType(parse, null);
        intent.setAction(null);
        e.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        j(abstractC3876ef1, e, b);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01f2 A[LOOP:1: B:20:0x01ec->B:22:0x01f2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf A[LOOP:3: B:53:0x00b9->B:55:0x00bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013b  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, QG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(AbstractC3876ef1 abstractC3876ef1, Bundle bundle, C6380of1 c6380of1) {
        boolean z;
        LinkedHashMap linkedHashMap;
        boolean z2;
        boolean z3;
        C3886ei c3886ei;
        C1995Te1 c1995Te1;
        int i;
        AbstractC3876ef1 abstractC3876ef12;
        ListIterator listIterator;
        int i2;
        Iterator it;
        Iterator it2;
        int i3;
        Iterator it3;
        boolean l;
        LinkedHashMap linkedHashMap2 = this.w;
        Iterator it4 = linkedHashMap2.values().iterator();
        while (it4.hasNext()) {
            ((C2307We1) it4.next()).d = true;
        }
        ?? obj = new Object();
        if (c6380of1 != null) {
            String str = c6380of1.j;
            boolean z4 = c6380of1.e;
            boolean z5 = c6380of1.d;
            if (str != null) {
                l = m(str, z5, z4);
            } else {
                int i4 = c6380of1.c;
                if (i4 != -1) {
                    l = l(i4, z5, z4);
                }
            }
            z = l;
            Bundle e = abstractC3876ef1.e(bundle);
            if (c6380of1 == null && c6380of1.b && this.m.containsKey(Integer.valueOf(abstractC3876ef1.T))) {
                obj.N = q(abstractC3876ef1.T, e, c6380of1);
                linkedHashMap = linkedHashMap2;
                z2 = z;
                z3 = false;
            } else {
                C0128Bf1 c0128Bf1 = this.v;
                if (c6380of1 != null && c6380of1.a) {
                    c3886ei = this.g;
                    c1995Te1 = (C1995Te1) c3886ei.m();
                    if (abstractC3876ef1 instanceof C4378gf1) {
                        i = abstractC3876ef1.T;
                    } else {
                        int i5 = C4378gf1.a0;
                        i = VJ2.b((C4378gf1) abstractC3876ef1).T;
                    }
                    if (c1995Te1 != null && (abstractC3876ef12 = c1995Te1.O) != null && i == abstractC3876ef12.T) {
                        C3886ei c3886ei2 = new C3886ei();
                        listIterator = c3886ei.listIterator(c3886ei.d());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                i2 = -1;
                                break;
                            } else if (((C1995Te1) listIterator.previous()).O == abstractC3876ef1) {
                                i2 = listIterator.nextIndex();
                                break;
                            }
                        }
                        while (TK.l(c3886ei) >= i2) {
                            C1995Te1 c1995Te12 = (C1995Te1) c3886ei.p();
                            r(c1995Te12);
                            C1995Te1 c1995Te13 = new C1995Te1(c1995Te12.N, c1995Te12.O, c1995Te12.O.e(bundle), c1995Te12.Q, c1995Te12.R, c1995Te12.S, c1995Te12.T);
                            c1995Te13.Q = c1995Te12.Q;
                            c1995Te13.h(c1995Te12.X);
                            c3886ei2.f(c1995Te13);
                            i2 = i2;
                            z = z;
                            linkedHashMap2 = linkedHashMap2;
                        }
                        linkedHashMap = linkedHashMap2;
                        z2 = z;
                        it = c3886ei2.iterator();
                        while (it.hasNext()) {
                            C1995Te1 c1995Te14 = (C1995Te1) it.next();
                            C4378gf1 c4378gf1 = c1995Te14.O.O;
                            if (c4378gf1 != null) {
                                h(c1995Te14, e(c4378gf1.T));
                            }
                            c3886ei.h(c1995Te14);
                        }
                        it2 = c3886ei2.iterator();
                        while (it2.hasNext()) {
                            C1995Te1 c1995Te15 = (C1995Te1) it2.next();
                            AbstractC0024Af1 b = c0128Bf1.b(c1995Te15.O.N);
                            AbstractC3876ef1 abstractC3876ef13 = c1995Te15.O;
                            if (!(abstractC3876ef13 instanceof AbstractC3876ef1)) {
                                abstractC3876ef13 = null;
                            }
                            if (abstractC3876ef13 != null) {
                                b.c(abstractC3876ef13);
                                C2307We1 b2 = b.b();
                                ReentrantLock reentrantLock = b2.a;
                                reentrantLock.lock();
                                try {
                                    ArrayList arrayList = new ArrayList((Collection) b2.e.N.getValue());
                                    ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
                                    while (true) {
                                        if (!listIterator2.hasPrevious()) {
                                            i3 = -1;
                                            break;
                                        } else if (TX2.b(((C1995Te1) listIterator2.previous()).S, c1995Te15.S)) {
                                            i3 = listIterator2.nextIndex();
                                            break;
                                        }
                                    }
                                    arrayList.set(i3, c1995Te15);
                                    M92 m92 = b2.b;
                                    m92.getClass();
                                    m92.j(null, arrayList);
                                    reentrantLock.unlock();
                                } catch (Throwable th) {
                                    reentrantLock.unlock();
                                    throw th;
                                }
                            }
                        }
                        z3 = true;
                        if (!z3) {
                            C1995Te1 h = C3160bo0.h(this.a, abstractC3876ef1, e, g(), this.p);
                            AbstractC0024Af1 b3 = c0128Bf1.b(abstractC3876ef1.N);
                            List singletonList = Collections.singletonList(h);
                            this.x = new C5480l4((Object) obj, this, abstractC3876ef1, e, 22);
                            b3.d(singletonList, c6380of1);
                            this.x = null;
                        }
                    }
                }
                linkedHashMap = linkedHashMap2;
                z2 = z;
                z3 = false;
                if (!z3) {
                }
            }
            t();
            it3 = linkedHashMap.values().iterator();
            while (it3.hasNext()) {
                ((C2307We1) it3.next()).d = false;
            }
            if (!z2 || obj.N || z3) {
                b();
            } else {
                s();
                return;
            }
        }
        z = false;
        Bundle e2 = abstractC3876ef1.e(bundle);
        if (c6380of1 == null) {
        }
        C0128Bf1 c0128Bf12 = this.v;
        if (c6380of1 != null) {
            c3886ei = this.g;
            c1995Te1 = (C1995Te1) c3886ei.m();
            if (abstractC3876ef1 instanceof C4378gf1) {
            }
            if (c1995Te1 != null) {
                C3886ei c3886ei22 = new C3886ei();
                listIterator = c3886ei.listIterator(c3886ei.d());
                while (true) {
                    if (listIterator.hasPrevious()) {
                    }
                }
                while (TK.l(c3886ei) >= i2) {
                }
                linkedHashMap = linkedHashMap2;
                z2 = z;
                it = c3886ei22.iterator();
                while (it.hasNext()) {
                }
                it2 = c3886ei22.iterator();
                while (it2.hasNext()) {
                }
                z3 = true;
                if (!z3) {
                }
                t();
                it3 = linkedHashMap.values().iterator();
                while (it3.hasNext()) {
                }
                if (z2) {
                }
                b();
            }
        }
        linkedHashMap = linkedHashMap2;
        z2 = z;
        z3 = false;
        if (!z3) {
        }
        t();
        it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
        }
        if (z2) {
        }
        b();
    }

    public final boolean k() {
        return !this.g.isEmpty() && l(f().T, true, false) && b();
    }

    public final boolean l(int i, boolean z, boolean z2) {
        AbstractC3876ef1 abstractC3876ef1;
        C3886ei c3886ei = this.g;
        if (c3886ei.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = SK.f0(c3886ei).iterator();
        while (true) {
            if (!it.hasNext()) {
                abstractC3876ef1 = null;
                break;
            }
            abstractC3876ef1 = ((C1995Te1) it.next()).O;
            AbstractC0024Af1 b = this.v.b(abstractC3876ef1.N);
            if (z || abstractC3876ef1.T != i) {
                arrayList.add(b);
            }
            if (abstractC3876ef1.T == i) {
                break;
            }
        }
        if (abstractC3876ef1 != null) {
            return c(arrayList, abstractC3876ef1, z, z2);
        }
        int i2 = AbstractC3876ef1.V;
        UJ2.c(this.a, i);
        return false;
    }

    public final boolean m(String str, boolean z, boolean z2) {
        Object obj;
        C3886ei c3886ei = this.g;
        if (c3886ei.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = c3886ei.listIterator(c3886ei.d());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            C1995Te1 c1995Te1 = (C1995Te1) obj;
            AbstractC3876ef1 abstractC3876ef1 = c1995Te1.O;
            Bundle g = c1995Te1.g();
            boolean z3 = true;
            if (!TX2.b(abstractC3876ef1.U, str)) {
                C3626df1 h = abstractC3876ef1.h(str);
                if (abstractC3876ef1.equals(h != null ? h.N : null)) {
                    if (g != null) {
                        Bundle bundle = h.O;
                        if (bundle != null) {
                            for (String str2 : bundle.keySet()) {
                                if (g.containsKey(str2)) {
                                    AbstractC8232w42.l(h.N.S.get(str2));
                                    if (!TX2.b(null, null)) {
                                    }
                                }
                            }
                        }
                    } else {
                        h.getClass();
                    }
                }
                z3 = false;
                break;
            }
            if (z || !z3) {
                arrayList.add(this.v.b(c1995Te1.O.N));
            }
            if (z3) {
                break;
            }
        }
        C1995Te1 c1995Te12 = (C1995Te1) obj;
        AbstractC3876ef1 abstractC3876ef12 = c1995Te12 != null ? c1995Te12.O : null;
        if (abstractC3876ef12 == null) {
            return false;
        }
        return c(arrayList, abstractC3876ef12, z, z2);
    }

    public final void n(C1995Te1 c1995Te1, boolean z, C3886ei c3886ei) {
        C2515Ye1 c2515Ye1;
        C0609Fv2 c0609Fv2;
        ME1 me1;
        Set set;
        C3886ei c3886ei2 = this.g;
        C1995Te1 c1995Te12 = (C1995Te1) c3886ei2.last();
        if (!TX2.b(c1995Te12, c1995Te1)) {
            throw new IllegalStateException(("Attempted to pop " + c1995Te1.O + ", which is not the top of the back stack (" + c1995Te12.O + ')').toString());
        }
        c3886ei2.p();
        C2307We1 c2307We1 = (C2307We1) this.w.get(this.v.b(c1995Te12.O.N));
        boolean z2 = true;
        if ((c2307We1 == null || (me1 = c2307We1.f) == null || (set = (Set) me1.N.getValue()) == null || !set.contains(c1995Te12)) && !this.l.containsKey(c1995Te12)) {
            z2 = false;
        }
        EnumC6037nI0 enumC6037nI0 = c1995Te12.U.d;
        EnumC6037nI0 enumC6037nI02 = EnumC6037nI0.P;
        if (enumC6037nI0.a(enumC6037nI02)) {
            if (z) {
                c1995Te12.h(enumC6037nI02);
                c3886ei.f(new C2203Ve1(c1995Te12));
            }
            if (z2) {
                c1995Te12.h(enumC6037nI02);
            } else {
                c1995Te12.h(EnumC6037nI0.N);
                r(c1995Te12);
            }
        }
        if (z || z2 || (c2515Ye1 = this.p) == null || (c0609Fv2 = (C0609Fv2) c2515Ye1.b.remove(c1995Te12.S)) == null) {
            return;
        }
        c0609Fv2.a();
    }

    public final ArrayList p() {
        EnumC6037nI0 enumC6037nI0;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.w.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            enumC6037nI0 = EnumC6037nI0.Q;
            if (!hasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((C2307We1) it.next()).f.N.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C1995Te1 c1995Te1 = (C1995Te1) obj;
                if (!arrayList.contains(c1995Te1) && !c1995Te1.X.a(enumC6037nI0)) {
                    arrayList2.add(obj);
                }
            }
            YK.w(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C1995Te1 c1995Te12 = (C1995Te1) next;
            if (!arrayList.contains(c1995Te12) && c1995Te12.X.a(enumC6037nI0)) {
                arrayList3.add(next);
            }
        }
        YK.w(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!(((C1995Te1) next2).O instanceof C4378gf1)) {
                arrayList4.add(next2);
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, QG1] */
    public final boolean q(int i, Bundle bundle, C6380of1 c6380of1) {
        AbstractC3876ef1 abstractC3876ef1;
        C1995Te1 c1995Te1;
        AbstractC3876ef1 abstractC3876ef12;
        AbstractC3876ef1 j;
        Bundle bundle2;
        LinkedHashMap linkedHashMap = this.m;
        if (!linkedHashMap.containsKey(Integer.valueOf(i))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            if (TX2.b((String) it.next(), str)) {
                it.remove();
            }
        }
        C3886ei c3886ei = (C3886ei) AbstractC1416Np2.g(this.n).remove(str);
        ArrayList arrayList = new ArrayList();
        C1995Te1 c1995Te12 = (C1995Te1) this.g.m();
        if ((c1995Te12 == null || (abstractC3876ef1 = c1995Te12.O) == null) && (abstractC3876ef1 = this.c) == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        }
        if (c3886ei != null) {
            Iterator it2 = c3886ei.iterator();
            while (it2.hasNext()) {
                C2203Ve1 c2203Ve1 = (C2203Ve1) it2.next();
                int i2 = c2203Ve1.O;
                if (abstractC3876ef1.T == i2) {
                    j = abstractC3876ef1;
                } else {
                    j = (abstractC3876ef1 instanceof C4378gf1 ? (C4378gf1) abstractC3876ef1 : abstractC3876ef1.O).j(i2, true);
                }
                Context context = this.a;
                if (j == null) {
                    int i3 = AbstractC3876ef1.V;
                    throw new IllegalStateException(("Restore State failed: destination " + UJ2.c(context, c2203Ve1.O) + " cannot be found from the current destination " + abstractC3876ef1).toString());
                }
                EnumC6037nI0 g = g();
                C2515Ye1 c2515Ye1 = this.p;
                Bundle bundle3 = c2203Ve1.P;
                if (bundle3 != null) {
                    bundle3.setClassLoader(context.getClassLoader());
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                arrayList.add(new C1995Te1(context, j, bundle2, g, c2515Ye1, c2203Ve1.N, c2203Ve1.Q));
                abstractC3876ef1 = j;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (!(((C1995Te1) next).O instanceof C4378gf1)) {
                arrayList3.add(next);
            }
        }
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            C1995Te1 c1995Te13 = (C1995Te1) it4.next();
            List list = (List) SK.T(arrayList2);
            if (TX2.b((list == null || (c1995Te1 = (C1995Te1) SK.S(list)) == null || (abstractC3876ef12 = c1995Te1.O) == null) ? null : abstractC3876ef12.N, c1995Te13.O.N)) {
                list.add(c1995Te13);
            } else {
                arrayList2.add(TK.o(c1995Te13));
            }
        }
        ?? obj = new Object();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            List list2 = (List) it5.next();
            AbstractC0024Af1 b = this.v.b(((C1995Te1) SK.K(list2)).O.N);
            this.x = new P2(obj, arrayList, new Object(), this, bundle, 10);
            b.d(list2, c6380of1);
            this.x = null;
        }
        return obj.N;
    }

    public final void r(C1995Te1 c1995Te1) {
        C1995Te1 c1995Te12 = (C1995Te1) this.k.remove(c1995Te1);
        if (c1995Te12 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(c1995Te12);
        Integer valueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            C2307We1 c2307We1 = (C2307We1) this.w.get(this.v.b(c1995Te12.O.N));
            if (c2307We1 != null) {
                c2307We1.b(c1995Te12);
            }
            linkedHashMap.remove(c1995Te12);
        }
    }

    public final void s() {
        AtomicInteger atomicInteger;
        ME1 me1;
        Set set;
        ArrayList arrayList = new ArrayList(this.g);
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC3876ef1 abstractC3876ef1 = ((C1995Te1) SK.S(arrayList)).O;
        ArrayList arrayList2 = new ArrayList();
        if (abstractC3876ef1 instanceof InterfaceC0735Hb0) {
            Iterator it = SK.f0(arrayList).iterator();
            while (it.hasNext()) {
                AbstractC3876ef1 abstractC3876ef12 = ((C1995Te1) it.next()).O;
                arrayList2.add(abstractC3876ef12);
                if (!(abstractC3876ef12 instanceof InterfaceC0735Hb0) && !(abstractC3876ef12 instanceof C4378gf1)) {
                    break;
                }
            }
        }
        HashMap hashMap = new HashMap();
        for (C1995Te1 c1995Te1 : SK.f0(arrayList)) {
            EnumC6037nI0 enumC6037nI0 = c1995Te1.X;
            AbstractC3876ef1 abstractC3876ef13 = c1995Te1.O;
            EnumC6037nI0 enumC6037nI02 = EnumC6037nI0.R;
            EnumC6037nI0 enumC6037nI03 = EnumC6037nI0.Q;
            if (abstractC3876ef1 != null && abstractC3876ef13.T == abstractC3876ef1.T) {
                if (enumC6037nI0 != enumC6037nI02) {
                    C2307We1 c2307We1 = (C2307We1) this.w.get(this.v.b(abstractC3876ef13.N));
                    if (TX2.b((c2307We1 == null || (me1 = c2307We1.f) == null || (set = (Set) me1.N.getValue()) == null) ? null : Boolean.valueOf(set.contains(c1995Te1)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.l.get(c1995Te1)) != null && atomicInteger.get() == 0)) {
                        hashMap.put(c1995Te1, enumC6037nI03);
                    } else {
                        hashMap.put(c1995Te1, enumC6037nI02);
                    }
                }
                AbstractC3876ef1 abstractC3876ef14 = (AbstractC3876ef1) SK.M(arrayList2);
                if (abstractC3876ef14 != null && abstractC3876ef14.T == abstractC3876ef13.T) {
                    YK.z(arrayList2);
                }
                abstractC3876ef1 = abstractC3876ef1.O;
            } else if ((!arrayList2.isEmpty()) && abstractC3876ef13.T == ((AbstractC3876ef1) SK.K(arrayList2)).T) {
                AbstractC3876ef1 abstractC3876ef15 = (AbstractC3876ef1) YK.z(arrayList2);
                if (enumC6037nI0 == enumC6037nI02) {
                    c1995Te1.h(enumC6037nI03);
                } else if (enumC6037nI0 != enumC6037nI03) {
                    hashMap.put(c1995Te1, enumC6037nI03);
                }
                C4378gf1 c4378gf1 = abstractC3876ef15.O;
                if (c4378gf1 != null && !arrayList2.contains(c4378gf1)) {
                    arrayList2.add(c4378gf1);
                }
            } else {
                c1995Te1.h(EnumC6037nI0.P);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1995Te1 c1995Te12 = (C1995Te1) it2.next();
            EnumC6037nI0 enumC6037nI04 = (EnumC6037nI0) hashMap.get(c1995Te12);
            if (enumC6037nI04 != null) {
                c1995Te12.h(enumC6037nI04);
            } else {
                c1995Te12.i();
            }
        }
    }

    public final void t() {
        int i;
        boolean z = false;
        if (this.u) {
            C3886ei c3886ei = this.g;
            if ((c3886ei instanceof Collection) && c3886ei.isEmpty()) {
                i = 0;
            } else {
                Iterator it = c3886ei.iterator();
                i = 0;
                while (it.hasNext()) {
                    if ((!(((C1995Te1) it.next()).O instanceof C4378gf1)) && (i = i + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            if (i > 1) {
                z = true;
            }
        }
        X70 x70 = this.t;
        x70.a = z;
        InterfaceC0439Ef0 interfaceC0439Ef0 = x70.c;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
    }
}

package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import android.view.WindowManager;
import java.io.IOException;
import java.io.Serializable;
import java.text.Bidi;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* renamed from: p5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6484p5 implements InterfaceC2143Up1 {
    public static int g = Integer.MIN_VALUE;
    public static int h;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public /* synthetic */ C6484p5(int i, boolean z) {
        this.a = i;
    }

    public static AbstractC5078jS2 x(C5178jr2 c5178jr2, C2044Tq2 c2044Tq2) {
        C2356Wq2 c2356Wq2;
        W7 w7;
        Object rk1;
        AbstractC5078jS2 u7;
        String str = c5178jr2.d;
        String str2 = c5178jr2.c;
        if (str == null) {
            if (c2044Tq2 == null || (c2356Wq2 = (C2356Wq2) c2044Tq2.c) == null || (w7 = c2356Wq2.a) == null) {
                return null;
            }
            if (!TX2.b(w7.b, str2)) {
                w7 = null;
            }
            if (w7 != null) {
                return new U7(w7);
            }
            return null;
        }
        int i = c5178jr2.b;
        if (str == null || AbstractC2396Xa2.p(str)) {
            return new V7(1, "no pack");
        }
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return new V7(1, "not json");
        }
        HashMap hashMap = new HashMap(jSONObject.length() * 2);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            String str3 = opt instanceof String ? (String) opt : null;
            if (str3 != null) {
                hashMap.put(next, str3);
            }
        }
        if (hashMap.isEmpty()) {
            return new V7(1, "empty pack");
        }
        if (i < 1) {
            u7 = new V7(2, AbstractC5894mj.i("pack v", i, ", this build needs v1"));
        } else {
            List list = T7.f;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                CharSequence charSequence = (CharSequence) hashMap.get((String) obj);
                if (charSequence == null || charSequence.length() == 0) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return new V7(3, "missing ".concat(SK.R(SK.l0(arrayList, 4), ",", null, null, null, 62)));
            }
            if (AbstractC2396Xa2.p(str2)) {
                return new V7(1, "no id");
            }
            u7 = new U7(new W7(i, str2, CP0.m(hashMap)));
        }
        return u7;
    }

    public void A(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.b) {
            try {
                if (s(interfaceC9036zI0)) {
                    if (((ArrayDeque) this.e).isEmpty()) {
                        ((ArrayDeque) this.e).push(interfaceC9036zI0);
                    } else {
                        C8861yb c8861yb = (C8861yb) this.f;
                        if (c8861yb == null || c8861yb.N != 2) {
                            InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) ((ArrayDeque) this.e).peek();
                            if (!interfaceC9036zI0.equals(interfaceC9036zI02)) {
                                D(interfaceC9036zI02);
                                ((ArrayDeque) this.e).remove(interfaceC9036zI0);
                                ((ArrayDeque) this.e).push(interfaceC9036zI0);
                            }
                        }
                    }
                    E(interfaceC9036zI0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void B(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.b) {
            try {
                ((ArrayDeque) this.e).remove(interfaceC9036zI0);
                D(interfaceC9036zI0);
                if (!((ArrayDeque) this.e).isEmpty()) {
                    E((InterfaceC9036zI0) ((ArrayDeque) this.e).peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public HF1 C(Executor executor, PQ pq) {
        long j;
        C0358Dl c0358Dl;
        int i;
        C0358Dl c0358Dl2;
        AbstractC9082zT2.g(executor, "Listener Executor can't be null.");
        this.f = executor;
        this.e = pq;
        final EF1 ef1 = (EF1) this.c;
        ef1.getClass();
        synchronized (ef1.f) {
            try {
                j = ef1.m + 1;
                ef1.m = j;
                c0358Dl = null;
                i = 0;
                switch (ef1.h.ordinal()) {
                    case 0:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        DF1 df1 = ef1.h;
                        DF1 df12 = DF1.Q;
                        if (df1 == df12) {
                            AbstractC9082zT2.h("Expected recorder to be idle but a recording is either pending or in progress.", ef1.k == null && ef1.l == null);
                        }
                        try {
                            C0358Dl c0358Dl3 = new C0358Dl((CP2) this.d, (Executor) this.f, (PQ) this.e, j);
                            c0358Dl3.g((Context) this.b);
                            ef1.l = c0358Dl3;
                            DF1 df13 = ef1.h;
                            if (df13 == df12) {
                                ef1.z(DF1.O);
                                final int i2 = 0;
                                ef1.c.execute(new Runnable() { // from class: sF1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        C0358Dl c0358Dl4;
                                        int i3;
                                        C0358Dl c0358Dl5;
                                        switch (i2) {
                                            case 0:
                                                EF1 ef12 = ef1;
                                                synchronized (ef12.f) {
                                                    try {
                                                        int ordinal = ef12.h.ordinal();
                                                        boolean z2 = true;
                                                        z = false;
                                                        c0358Dl4 = null;
                                                        if (ordinal == 1) {
                                                            z2 = false;
                                                        } else if (ordinal != 2) {
                                                            i3 = 0;
                                                            c0358Dl5 = null;
                                                        }
                                                        if (ef12.k == null && !ef12.U) {
                                                            if (ef12.a0 == 3) {
                                                                C0358Dl c0358Dl6 = ef12.l;
                                                                ef12.l = null;
                                                                ef12.w();
                                                                Set set = EF1.b0;
                                                                boolean z3 = z2;
                                                                c0358Dl5 = c0358Dl6;
                                                                i3 = 4;
                                                                z = z3;
                                                            } else if (ef12.B != null) {
                                                                c0358Dl4 = ef12.p(ef12.h);
                                                                i3 = 0;
                                                                z = z2;
                                                                c0358Dl5 = null;
                                                            }
                                                        }
                                                        i3 = 0;
                                                        z = z2;
                                                        c0358Dl5 = null;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                if (c0358Dl4 != null) {
                                                    ef12.C(c0358Dl4, z);
                                                    return;
                                                } else {
                                                    if (c0358Dl5 != null) {
                                                        ef12.i(c0358Dl5, i3);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            default:
                                                EF1 ef13 = ef1;
                                                C5373kd2 c5373kd2 = ef13.v;
                                                if (c5373kd2 == null) {
                                                    throw new AssertionError("surface request is required to retry initialization.");
                                                }
                                                ef13.g(c5373kd2, ef13.Y);
                                                return;
                                        }
                                    }
                                });
                            } else if (df13 == DF1.V) {
                                ef1.z(DF1.O);
                                final int i3 = 1;
                                ef1.c.execute(new Runnable() { // from class: sF1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        C0358Dl c0358Dl4;
                                        int i32;
                                        C0358Dl c0358Dl5;
                                        switch (i3) {
                                            case 0:
                                                EF1 ef12 = ef1;
                                                synchronized (ef12.f) {
                                                    try {
                                                        int ordinal = ef12.h.ordinal();
                                                        boolean z2 = true;
                                                        z = false;
                                                        c0358Dl4 = null;
                                                        if (ordinal == 1) {
                                                            z2 = false;
                                                        } else if (ordinal != 2) {
                                                            i32 = 0;
                                                            c0358Dl5 = null;
                                                        }
                                                        if (ef12.k == null && !ef12.U) {
                                                            if (ef12.a0 == 3) {
                                                                C0358Dl c0358Dl6 = ef12.l;
                                                                ef12.l = null;
                                                                ef12.w();
                                                                Set set = EF1.b0;
                                                                boolean z3 = z2;
                                                                c0358Dl5 = c0358Dl6;
                                                                i32 = 4;
                                                                z = z3;
                                                            } else if (ef12.B != null) {
                                                                c0358Dl4 = ef12.p(ef12.h);
                                                                i32 = 0;
                                                                z = z2;
                                                                c0358Dl5 = null;
                                                            }
                                                        }
                                                        i32 = 0;
                                                        z = z2;
                                                        c0358Dl5 = null;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                if (c0358Dl4 != null) {
                                                    ef12.C(c0358Dl4, z);
                                                    return;
                                                } else {
                                                    if (c0358Dl5 != null) {
                                                        ef12.i(c0358Dl5, i32);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            default:
                                                EF1 ef13 = ef1;
                                                C5373kd2 c5373kd2 = ef13.v;
                                                if (c5373kd2 == null) {
                                                    throw new AssertionError("surface request is required to retry initialization.");
                                                }
                                                ef13.g(c5373kd2, ef13.Y);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                ef1.z(DF1.O);
                            }
                            e = null;
                            break;
                        } catch (IOException e) {
                            e = e;
                            i = 5;
                            break;
                        }
                        break;
                    case 1:
                    case 2:
                        c0358Dl2 = ef1.l;
                        c0358Dl2.getClass();
                        c0358Dl = c0358Dl2;
                        e = null;
                        break;
                    case 4:
                    case 5:
                        c0358Dl2 = ef1.k;
                        c0358Dl = c0358Dl2;
                        e = null;
                        break;
                    default:
                        e = null;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0358Dl != null) {
            throw new IllegalStateException("A recording is already in progress. Previous recordings must be stopped before a new recording can be started.");
        }
        if (i == 0) {
            return new HF1((EF1) this.c, j, (CP2) this.d, false);
        }
        Objects.toString(e);
        ef1.i(new C0358Dl((CP2) this.d, (Executor) this.f, (PQ) this.e, j), i);
        return new HF1((EF1) this.c, j, (CP2) this.d, true);
    }

    public void D(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.b) {
            try {
                C6787qI0 o = o(interfaceC9036zI0);
                if (o == null) {
                    return;
                }
                Iterator it = ((Set) ((HashMap) this.d).get(o)).iterator();
                while (it.hasNext()) {
                    C6537pI0 c6537pI0 = (C6537pI0) ((HashMap) this.c).get((C6152nl) it.next());
                    c6537pI0.getClass();
                    c6537pI0.r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void E(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.b) {
            try {
                Iterator it = ((Set) ((HashMap) this.d).get(o(interfaceC9036zI0))).iterator();
                while (it.hasNext()) {
                    C6537pI0 c6537pI0 = (C6537pI0) ((HashMap) this.c).get((C6152nl) it.next());
                    c6537pI0.getClass();
                    if (!c6537pI0.q().isEmpty()) {
                        c6537pI0.s();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC2143Up1
    public float a() {
        return ((Number) ((InterfaceC6021nE0) this.d).getValue()).floatValue();
    }

    @Override // defpackage.InterfaceC2143Up1
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C2039Tp1) arrayList.get(i)).a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC2143Up1
    public float c() {
        return ((Number) ((InterfaceC6021nE0) this.e).getValue()).floatValue();
    }

    public void d() {
        Object rk1;
        InterfaceC4176fr2 interfaceC4176fr2 = (InterfaceC4176fr2) this.c;
        try {
            ((C2740a8) interfaceC4176fr2).b();
            rk1 = null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) rk1;
        if (c1727Qp1 == null) {
            return;
        }
        AbstractC8232w42.l(c1727Qp1.N);
        try {
            ((C2740a8) interfaceC4176fr2).c(IQ2.a((C2148Uq2) c1727Qp1.O, (C2252Vq2) ((InterfaceC0439Ef0) this.d).a()));
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (r1.getRunCount() == 1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bidi e(int i) {
        Bidi bidi;
        boolean[] zArr = (boolean[]) this.e;
        boolean z = zArr[i];
        ArrayList arrayList = (ArrayList) this.d;
        if (z) {
            return (Bidi) arrayList.get(i);
        }
        ArrayList arrayList2 = (ArrayList) this.c;
        int intValue = i == 0 ? 0 : ((Number) arrayList2.get(i - 1)).intValue();
        int intValue2 = ((Number) arrayList2.get(i)).intValue();
        int i2 = intValue2 - intValue;
        char[] cArr = (char[]) this.f;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        Layout layout = (Layout) this.b;
        TextUtils.getChars(layout.getText(), intValue, intValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(q(i))) == -1 ? 1 : 0);
        }
        bidi = null;
        arrayList.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f = cArr2;
        return bidi;
    }

    public void f(C6537pI0 c6537pI0, List list, List list2, C8861yb c8861yb) {
        synchronized (this.b) {
            AbstractC9082zT2.e(!list2.isEmpty());
            this.f = c8861yb;
            InterfaceC9036zI0 p = c6537pI0.p();
            Set set = (Set) ((HashMap) this.d).get(o(p));
            C8861yb c8861yb2 = (C8861yb) this.f;
            if (c8861yb2 == null || c8861yb2.N != 2) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C6537pI0 c6537pI02 = (C6537pI0) ((HashMap) this.c).get((C6152nl) it.next());
                    c6537pI02.getClass();
                    if (!c6537pI02.equals(c6537pI0) && !c6537pI02.q().isEmpty()) {
                        throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                    }
                }
            }
            try {
                C0306Cy c0306Cy = c6537pI0.P;
                synchronized (c0306Cy.X) {
                    c0306Cy.U = null;
                }
                C0306Cy c0306Cy2 = c6537pI0.P;
                synchronized (c0306Cy2.X) {
                    c0306Cy2.V = list;
                }
                c6537pI0.o(list2);
                if (p.f().d.a(EnumC6037nI0.Q)) {
                    A(p);
                }
            } catch (C9203zy e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
    }

    public C1393Nk g() {
        String str = ((Range) this.b) == null ? " bitrate" : "";
        if (((Integer) this.c) == null) {
            str = str.concat(" sourceFormat");
        }
        if (((Integer) this.d) == null) {
            str = AbstractC5894mj.j(str, " source");
        }
        if (((Range) this.e) == null) {
            str = AbstractC5894mj.j(str, " sampleRate");
        }
        if (((Integer) this.f) == null) {
            str = AbstractC5894mj.j(str, " channelCount");
        }
        if (str.isEmpty()) {
            return new C1393Nk((Range) this.b, ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (Range) this.e, ((Integer) this.f).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public C0774Hl h() {
        String str = ((AbstractC4842iW) this.b) == null ? " surface" : "";
        if (((List) this.c) == null) {
            str = str.concat(" sharedSurfaces");
        }
        if (((Integer) this.e) == null) {
            str = AbstractC5894mj.j(str, " surfaceGroupId");
        }
        if (((V10) this.f) == null) {
            str = AbstractC5894mj.j(str, " dynamicRange");
        }
        if (str.isEmpty()) {
            return new C0774Hl((AbstractC4842iW) this.b, (List) this.c, (String) this.d, ((Integer) this.e).intValue(), (V10) this.f);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void i() {
        WindowManager.LayoutParams layoutParams;
        C6983r5 c6983r5 = (C6983r5) this.d;
        if (c6983r5 == null || (layoutParams = (WindowManager.LayoutParams) this.e) == null) {
            return;
        }
        DisplayMetrics displayMetrics = ((Context) this.b).getResources().getDisplayMetrics();
        layoutParams.x = BU2.l(layoutParams.x, 0, Math.max(0, displayMetrics.widthPixels - (c6983r5.getCollapsed() ? k(52) : k(240))));
        int l = BU2.l(layoutParams.y, 0, Math.max(0, displayMetrics.heightPixels - k(52)));
        layoutParams.y = l;
        g = layoutParams.x;
        h = l;
        try {
            ((WindowManager) this.c).updateViewLayout(c6983r5, layoutParams);
        } catch (Exception unused) {
        }
    }

    public C4836iU1 j() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.e;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        C4083fU1 e = C4083fU1.e((J91) this.d, size);
        e.b.c = 1;
        C5447kw0 c5447kw0 = new C5447kw0(surface);
        this.b = c5447kw0;
        OJ2.a(OJ2.g(c5447kw0.e), new C6527pF2(surface, surfaceTexture, false, 9), AbstractC7102rY2.k());
        e.c((C5447kw0) this.b, V10.d);
        e.a(new InterfaceC4334gU1() { // from class: I91
            @Override // defpackage.InterfaceC4334gU1
            public final void a() {
                C6484p5 c6484p5 = C6484p5.this;
                c6484p5.c = c6484p5.j();
                C6696pw c6696pw = (C6696pw) c6484p5.f;
                if (c6696pw != null) {
                    C8945yw c8945yw = c6696pw.N;
                    c8945yw.getClass();
                    try {
                        if (((Boolean) AbstractC4853iY2.b(new C6696pw(c8945yw)).O.get()).booleanValue()) {
                            C6484p5 c6484p52 = c8945yw.d0;
                            c8945yw.P.execute(new RunnableC7445sw(c8945yw, C8945yw.t(c6484p52), (C4836iU1) c6484p52.c, (J91) c6484p52.d, 0));
                        }
                    } catch (InterruptedException | ExecutionException e2) {
                        throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e2);
                    }
                }
            }
        });
        return e.d();
    }

    public int k(int i) {
        return (int) (i * ((Context) this.b).getResources().getDisplayMetrics().density);
    }

    public int l() {
        int u;
        AbstractC2811aP2.a();
        AbstractC9082zT2.h("The ImageReader is not initialized.", ((NM1) this.d) != null);
        NM1 nm1 = (NM1) this.d;
        synchronized (nm1.N) {
            u = nm1.Q.u() - nm1.O;
        }
        return u;
    }

    public float m(int i, boolean z) {
        Layout layout = (Layout) this.b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public float n(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4 = i;
        if (!z2) {
            return m(i, z);
        }
        Layout layout = (Layout) this.b;
        int b = HY2.b(layout, i4, z2);
        int lineStart = layout.getLineStart(b);
        int lineEnd = layout.getLineEnd(b);
        if (i4 != lineStart && i4 != lineEnd) {
            return m(i, z);
        }
        if (i4 == 0 || i4 == layout.getText().length()) {
            return m(i, z);
        }
        int p = p(i4, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(q(p))) == -1;
        int t = t(lineEnd, lineStart);
        int q = q(p);
        int i5 = lineStart - q;
        int i6 = t - q;
        Bidi e = e(p);
        Bidi createLineBidi = e != null ? e.createLineBidi(i5, i6) : null;
        if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == isRtlCharAt) {
                z3 = !z3;
            }
            return i4 == lineStart ? z3 : !z3 ? layout.getLineLeft(b) : layout.getLineRight(b);
        }
        int runCount = createLineBidi.getRunCount();
        ID0[] id0Arr = new ID0[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            id0Arr[i7] = new ID0(createLineBidi.getRunStart(i7) + lineStart, createLineBidi.getRunLimit(i7) + lineStart, createLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = createLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) createLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, id0Arr, 0, runCount);
        if (i4 == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (id0Arr[i9].a == i4) {
                    i3 = i9;
                    break;
                }
                i9++;
            }
            boolean z4 = (z || z3 == id0Arr[i3].c) ? !z3 : z3;
            return (i3 == 0 && z4) ? layout.getLineLeft(b) : (i3 != runCount - 1 || z4) ? z4 ? layout.getPrimaryHorizontal(id0Arr[i3 - 1].a) : layout.getPrimaryHorizontal(id0Arr[i3 + 1].a) : layout.getLineRight(b);
        }
        if (i4 > t) {
            i4 = t(i4, lineStart);
        }
        int i10 = 0;
        while (true) {
            if (i10 >= runCount) {
                i2 = -1;
                break;
            }
            if (id0Arr[i10].b == i4) {
                i2 = i10;
                break;
            }
            i10++;
        }
        boolean z5 = (z || z3 == id0Arr[i2].c) ? z3 : !z3;
        return (i2 == 0 && z5) ? layout.getLineLeft(b) : (i2 != runCount - 1 || z5) ? z5 ? layout.getPrimaryHorizontal(id0Arr[i2 - 1].b) : layout.getPrimaryHorizontal(id0Arr[i2 + 1].b) : layout.getLineRight(b);
    }

    public C6787qI0 o(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.b) {
            try {
                for (C6787qI0 c6787qI0 : ((HashMap) this.d).keySet()) {
                    if (interfaceC9036zI0.equals(c6787qI0.O)) {
                        return c6787qI0;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int p(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        int j = TK.j(arrayList, Integer.valueOf(i));
        int i2 = j < 0 ? -(j + 1) : j + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    public int q(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.c).get(i - 1)).intValue();
    }

    public C2044Tq2 r(C1727Qp1 c1727Qp1, C2044Tq2 c2044Tq2, String str, int i, long j) {
        if (c1727Qp1 != null) {
            AbstractC8232w42.l(c1727Qp1.N);
            try {
                ((C2740a8) ((InterfaceC4176fr2) this.c)).c(IQ2.a((C2148Uq2) c1727Qp1.O, (C2252Vq2) ((InterfaceC0439Ef0) this.d).a()));
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.e;
        if (c2044Tq2 != null) {
            long j2 = c2044Tq2.b;
            if (j2 > 0) {
                long j3 = c2044Tq2.a;
                if (j3 >= 0 && j3 < Math.min(j2, 259200000L)) {
                    long min = Math.min(j2, 259200000L) - j3;
                    C2356Wq2 c2356Wq2 = (C2356Wq2) c2044Tq2.c;
                    String str2 = c2356Wq2.h;
                    StringBuilder n = AbstractC8195vw.n("AGENTIC unlock ", str, " -> grace used from=memory age_min=", j3 / 60000);
                    YK1.f(n, " left_h=", min / 3600000, " kid=");
                    AbstractC6454oy.h(i, str2, " attempts=", " ms=", n);
                    n.append(j);
                    interfaceC0543Ff0.l(n.toString());
                    return new C2044Tq2(new C3424cr2(c2356Wq2, 2, j3), Math.min(300000L, BU2.f(min, 1L)), c2044Tq2.b);
                }
            }
        }
        StringBuilder q = AbstractC5894mj.q("AGENTIC unlock ", i, str, " -> no grace (none) attempts=", " ms=");
        q.append(j);
        interfaceC0543Ff0.l(q.toString());
        return null;
    }

    public boolean s(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.b) {
            try {
                C6787qI0 o = o(interfaceC9036zI0);
                if (o == null) {
                    return false;
                }
                Iterator it = ((Set) ((HashMap) this.d).get(o)).iterator();
                while (it.hasNext()) {
                    C6537pI0 c6537pI0 = (C6537pI0) ((HashMap) this.c).get((C6152nl) it.next());
                    c6537pI0.getClass();
                    if (!c6537pI0.q().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int t(int i, int i2) {
        while (i > i2) {
            char charAt = ((Layout) this.b).getText().charAt(i - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((TX2.c(charAt, 8192) < 0 || TX2.c(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                break;
            }
            i--;
        }
        return i;
    }

    public String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.b) + ", mProviderPackage: " + ((String) this.c) + ", mQuery: " + ((String) this.d) + ", mCertificates:");
                int i = 0;
                while (true) {
                    List list = (List) this.e;
                    if (i >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i++;
                }
            default:
                return super.toString();
        }
    }

    public void u(InterfaceC7188ru0 interfaceC7188ru0) {
        AbstractC2811aP2.a();
        if (((MC1) this.c) == null) {
            Objects.toString(interfaceC7188ru0);
            interfaceC7188ru0.close();
            return;
        }
        Object obj = interfaceC7188ru0.p().d().a.get(((MC1) this.c).g);
        Objects.requireNonNull(obj);
        Integer num = (Integer) obj;
        int intValue = num.intValue();
        HashSet hashSet = (HashSet) this.b;
        AbstractC9082zT2.h("Received an unexpected stage id" + intValue, hashSet.contains(num));
        hashSet.remove(num);
        C2433Xk c2433Xk = (C2433Xk) this.e;
        Objects.requireNonNull(c2433Xk);
        c2433Xk.a.a(interfaceC7188ru0);
        if (hashSet.isEmpty()) {
            MC1 mc1 = (MC1) this.c;
            this.c = null;
            WJ1 wj1 = mc1.f;
            wj1.getClass();
            AbstractC2811aP2.a();
            if (wj1.g) {
                return;
            }
            wj1.e.b(null);
        }
    }

    public void v(MC1 mc1) {
        AbstractC2811aP2.a();
        AbstractC9082zT2.h("Too many acquire images. Close image to be able to process next.", l() > 0);
        MC1 mc12 = (MC1) this.c;
        HashSet hashSet = (HashSet) this.b;
        AbstractC9082zT2.h("The previous request is not complete", mc12 == null || hashSet.isEmpty());
        this.c = mc1;
        hashSet.addAll(mc1.h);
        C2433Xk c2433Xk = (C2433Xk) this.e;
        Objects.requireNonNull(c2433Xk);
        c2433Xk.b.a(mc1);
        OJ2.a(mc1.i, new C6527pF2(3, this, mc1), AbstractC7102rY2.k());
    }

    public AbstractC5929mr2 w(String str, Long l) {
        Object rk1;
        try {
            rk1 = (AbstractC5929mr2) ((InterfaceC0959Jf0) this.b).j(str, l);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            rk1 = new C5679lr2(1, a.getClass().getSimpleName());
        }
        return (AbstractC5929mr2) rk1;
    }

    public void y(C6537pI0 c6537pI0) {
        synchronized (this.b) {
            try {
                InterfaceC9036zI0 p = c6537pI0.p();
                C6152nl c6152nl = new C6152nl(p, c6537pI0.P.Q);
                C6787qI0 o = o(p);
                Set hashSet = o != null ? (Set) ((HashMap) this.d).get(o) : new HashSet();
                hashSet.add(c6152nl);
                ((HashMap) this.c).put(c6152nl, c6537pI0);
                if (o == null) {
                    C6787qI0 c6787qI0 = new C6787qI0(p, this);
                    ((HashMap) this.d).put(c6787qI0, hashSet);
                    p.f().a(c6787qI0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(C4182ft0 c4182ft0) {
        boolean z;
        AbstractC2811aP2.a();
        MC1 mc1 = (MC1) this.c;
        if (mc1 != null) {
            WJ1 wj1 = mc1.f;
            wj1.getClass();
            AbstractC2811aP2.a();
            if (wj1.g) {
                return;
            }
            C2021Tl c2021Tl = wj1.a;
            c2021Tl.getClass();
            AbstractC2811aP2.a();
            int i = c2021Tl.a;
            if (i > 0) {
                z = true;
                c2021Tl.a = i - 1;
            } else {
                z = false;
            }
            if (!z) {
                AbstractC2811aP2.a();
                c2021Tl.getClass();
                c2021Tl.b.execute(new RunnableC4731i40(26, c2021Tl, c4182ft0));
            }
            wj1.a();
            wj1.e.c(c4182ft0);
            if (z) {
                C9130zf2 c9130zf2 = wj1.b;
                c9130zf2.getClass();
                AbstractC2811aP2.a();
                c9130zf2.N.addFirst(c2021Tl);
                c9130zf2.b();
            }
        }
    }

    public /* synthetic */ C6484p5(Object obj, Serializable serializable, Object obj2, Serializable serializable2, Serializable serializable3, int i) {
        this.a = i;
        this.b = obj;
        this.c = serializable;
        this.d = obj2;
        this.e = serializable2;
        this.f = serializable3;
    }

    public C6484p5(Context context) {
        this.a = 0;
        this.b = context;
        this.c = (WindowManager) context.getSystemService("window");
    }

    public C6484p5(Layout layout) {
        this.a = 9;
        this.b = layout;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            int K = AbstractC1564Pa2.K(((Layout) this.b).getText(), '\n', i, false, 4);
            i = K < 0 ? ((Layout) this.b).getText().length() : K + 1;
            arrayList.add(Integer.valueOf(i));
        } while (i < ((Layout) this.b).getText().length());
        this.c = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        this.d = arrayList2;
        this.e = new boolean[((ArrayList) this.c).size()];
        ((ArrayList) this.c).size();
    }

    public C6484p5(IQ0 iq0, InterfaceC7329sT interfaceC7329sT, E11 e11) {
        this.a = 1;
        Object obj = new Object();
        this.b = iq0;
        this.c = interfaceC7329sT;
        this.d = obj;
        this.e = e11;
    }

    public C6484p5(C9119zd c9119zd, C6655pl2 c6655pl2, List list, PW pw, InterfaceC0119Bd0 interfaceC0119Bd0) {
        C2351Wp1 c2351Wp1;
        int i;
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        String str;
        int i3;
        int i4;
        int i5;
        C9119zd c9119zd2 = c9119zd;
        this.a = 12;
        this.b = c9119zd2;
        this.c = list;
        this.d = AbstractC3102bZ2.d(new C2195Vc1(this, 1));
        this.e = AbstractC3102bZ2.d(new C2195Vc1(this, 0));
        C9119zd c9119zd3 = AbstractC0014Ad.a;
        int length = c9119zd2.N.length();
        List list2 = c9119zd2.P;
        list2 = list2 == null ? H30.N : list2;
        ArrayList arrayList3 = new ArrayList();
        int size = list2.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            c2351Wp1 = c6655pl2.b;
            if (i6 >= size) {
                break;
            }
            C8869yd c8869yd = (C8869yd) list2.get(i6);
            C2351Wp1 c2351Wp12 = (C2351Wp1) c8869yd.a;
            int i8 = c8869yd.b;
            if (i8 != i7) {
                arrayList3.add(new C8869yd(c2351Wp1, i7, i8));
            }
            C2351Wp1 a = c2351Wp1.a(c2351Wp12);
            int i9 = c8869yd.c;
            arrayList3.add(new C8869yd(a, i8, i9));
            i6++;
            i7 = i9;
        }
        if (i7 != length) {
            arrayList3.add(new C8869yd(c2351Wp1, i7, length));
        }
        if (arrayList3.isEmpty()) {
            arrayList3.add(new C8869yd(c2351Wp1, 0, 0));
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            C8869yd c8869yd2 = (C8869yd) arrayList3.get(i10);
            int i11 = c8869yd2.b;
            int i12 = c8869yd2.c;
            String substring = i11 != i12 ? c9119zd2.N.substring(i11, i12) : "";
            C9119zd c9119zd4 = new C9119zd(substring, AbstractC0014Ad.b(c9119zd2, i11, i12), null, null);
            C2351Wp1 c2351Wp13 = (C2351Wp1) c8869yd2.a;
            if (C2536Yj2.a(c2351Wp13.b, Integer.MIN_VALUE)) {
                i = size2;
                arrayList = arrayList3;
                i2 = i10;
                arrayList2 = arrayList4;
                str = substring;
                i3 = i12;
                c2351Wp13 = new C2351Wp1(c2351Wp13.a, c2351Wp1.b, c2351Wp13.c, c2351Wp13.d, c2351Wp13.e, c2351Wp13.f, c2351Wp13.g, c2351Wp13.h, c2351Wp13.i);
            } else {
                arrayList2 = arrayList4;
                i = size2;
                arrayList = arrayList3;
                i2 = i10;
                i3 = i12;
                str = substring;
            }
            C6655pl2 c6655pl22 = new C6655pl2(c6655pl2.a, c2351Wp1.a(c2351Wp13));
            List b = c9119zd4.b();
            List list3 = (List) this.c;
            ArrayList arrayList5 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i13 = 0;
            while (true) {
                i4 = c8869yd2.b;
                if (i13 >= size3) {
                    break;
                }
                Object obj = list3.get(i13);
                C8869yd c8869yd3 = (C8869yd) obj;
                int i14 = i3;
                if (AbstractC0014Ad.c(i4, i14, c8869yd3.b, c8869yd3.c)) {
                    arrayList5.add(obj);
                }
                i13++;
                i3 = i14;
            }
            int i15 = i3;
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size4 = arrayList5.size();
            for (int i16 = 0; i16 < size4; i16++) {
                C8869yd c8869yd4 = (C8869yd) arrayList5.get(i16);
                int i17 = c8869yd4.b;
                if (i4 <= i17 && (i5 = c8869yd4.c) <= i15) {
                    arrayList6.add(new C8869yd(c8869yd4.a, i17 - i4, i5 - i4));
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
            }
            C2039Tp1 c2039Tp1 = new C2039Tp1(new C0422Eb(str, c6655pl22, b, arrayList6, interfaceC0119Bd0, pw), i4, i15);
            ArrayList arrayList7 = arrayList2;
            arrayList7.add(c2039Tp1);
            i10 = i2 + 1;
            size2 = i;
            arrayList4 = arrayList7;
            arrayList3 = arrayList;
            c9119zd2 = c9119zd;
        }
        this.f = arrayList4;
    }

    public C6484p5(String str, String str2, String str3, List list) {
        this.a = 7;
        str.getClass();
        this.b = str;
        str2.getClass();
        this.c = str2;
        this.d = str3;
        list.getClass();
        this.e = list;
        this.f = AbstractC3830eU.l(str, "-", str2, "-", str3);
    }

    public C6484p5(Context context, EF1 ef1, CP2 cp2) {
        this.a = 13;
        this.b = p13.a(context);
        this.c = ef1;
        this.d = cp2;
    }

    public C6484p5(C4495h8 c4495h8, C2740a8 c2740a8, E0 e0) {
        this.a = 14;
        G1 g1 = G1.e0;
        C5917mo2 c5917mo2 = C5917mo2.Y;
        this.b = c4495h8;
        this.c = c2740a8;
        this.d = e0;
        this.f = c5917mo2;
        this.e = g1;
    }

    public C6484p5(int i) {
        this.a = i;
        switch (i) {
            case 10:
                this.b = new Object();
                this.c = new HashMap();
                this.d = new HashMap();
                this.e = new ArrayDeque();
                return;
            default:
                this.b = new HashSet();
                this.c = null;
                return;
        }
    }

    public C6484p5(C7199rx c7199rx, C8349wY c8349wY, C6696pw c6696pw) {
        Size size;
        this.a = 11;
        C1364Nc2 c1364Nc2 = new C1364Nc2();
        this.d = new J91();
        this.f = c6696pw;
        Size[] q = c7199rx.b().q(34);
        if (q == null) {
            size = new Size(0, 0);
        } else {
            if (c1364Nc2.a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                ArrayList arrayList = new ArrayList();
                for (Size size2 : q) {
                    if (C1364Nc2.c.compare(size2, C1364Nc2.b) >= 0) {
                        arrayList.add(size2);
                    }
                }
                q = (Size[]) arrayList.toArray(new Size[0]);
            }
            List asList = Arrays.asList(q);
            Collections.sort(asList, new C4356ga(5));
            Size e = c8349wY.e();
            long min = Math.min(e.getWidth() * e.getHeight(), 307200L);
            int length = q.length;
            Size size3 = null;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Size size4 = q[i];
                long width = size4.getWidth() * size4.getHeight();
                if (width == min) {
                    size = size4;
                    break;
                } else if (width <= min) {
                    i++;
                    size3 = size4;
                } else if (size3 != null) {
                    size = size3;
                }
            }
            size = (Size) asList.get(0);
        }
        this.e = size;
        Objects.toString(size);
        this.c = j();
    }
}

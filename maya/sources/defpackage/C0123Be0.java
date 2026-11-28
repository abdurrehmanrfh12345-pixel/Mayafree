package defpackage;

import android.R;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Be0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0123Be0 implements InterfaceC0138Bi, InterfaceC2310Wf0, FB0, InterfaceC2269Vv, YB1, TD1 {
    public final /* synthetic */ int N;
    public Object O;

    public /* synthetic */ C0123Be0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    private final void h(Throwable th) {
    }

    public static C8651xl j(C5402kl c5402kl) {
        C8651xl c8651xl = c5402kl.a;
        InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) c8651xl.a;
        Rect rect = c8651xl.e;
        try {
            byte[] c = AbstractC5090jV2.c(interfaceC7188ru0, rect, c5402kl.b, c8651xl.f);
            try {
                Y50 y50 = new Y50(new C4988j60(new ByteArrayInputStream(c)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                RectF rectF = AbstractC0373Do2.a;
                Matrix matrix = new Matrix(c8651xl.g);
                matrix.postTranslate(-rect.left, -rect.top);
                return new C8651xl(c, y50, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, size, rect2, c8651xl.f, matrix, c8651xl.h);
            } catch (IOException e) {
                throw new C4182ft0(0, "Failed to extract Exif from YUV-generated JPEG", e);
            }
        } catch (C1542Ov0 e2) {
            throw new C4182ft0(1, "Failed to encode the image to JPEG.", e2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [zl2, pC1] */
    @Override // defpackage.YB1
    public void a(C5373kd2 c5373kd2) {
        C6373od2 c6373od2;
        boolean d = AbstractC2811aP2.d();
        C6264oC1 c6264oC1 = (C6264oC1) this.O;
        if (!d) {
            RQ2.c(c6264oC1.getContext()).execute(new RunnableC4731i40(15, this, c5373kd2));
            return;
        }
        InterfaceC1030Jx interfaceC1030Jx = c5373kd2.e;
        c6264oC1.U = interfaceC1030Jx.h();
        c5373kd2.c(RQ2.c(c6264oC1.getContext()), new C6958qz(this, interfaceC1030Jx, c5373kd2, 3));
        AbstractC6514pC1 abstractC6514pC1 = c6264oC1.O;
        EnumC5264kC1 enumC5264kC1 = c6264oC1.N;
        if (!(abstractC6514pC1 instanceof C6373od2) || C6264oC1.b(c5373kd2, enumC5264kC1)) {
            boolean b = C6264oC1.b(c5373kd2, c6264oC1.N);
            CE0 ce0 = c6264oC1.P;
            if (b) {
                ?? abstractC6514pC12 = new AbstractC6514pC1(c6264oC1, ce0);
                abstractC6514pC12.i = false;
                abstractC6514pC12.k = new AtomicReference();
                c6373od2 = abstractC6514pC12;
            } else {
                c6373od2 = new C6373od2(c6264oC1, ce0);
            }
            c6264oC1.O = c6373od2;
        }
        C4262gC1 c4262gC1 = new C4262gC1(interfaceC1030Jx.h(), c6264oC1.R, c6264oC1.O);
        c6264oC1.S.set(c4262gC1);
        interfaceC1030Jx.j().c(RQ2.c(c6264oC1.getContext()), c4262gC1);
        c6264oC1.O.e(c5373kd2, new C6958qz(this, c4262gC1, interfaceC1030Jx, 4));
    }

    @Override // defpackage.InterfaceC0138Bi
    public InterfaceFutureC8790yJ0 apply(Object obj) {
        return OJ2.f(((InterfaceC1478Of0) this.O).apply(obj));
    }

    public void b(T91... t91Arr) {
        for (T91 t91 : t91Arr) {
            int i = t91.a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.O;
            Integer valueOf = Integer.valueOf(i);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                linkedHashMap.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            int i2 = t91.b;
            if (treeMap.containsKey(Integer.valueOf(i2))) {
                Objects.toString(treeMap.get(Integer.valueOf(i2)));
                t91.toString();
            }
            treeMap.put(Integer.valueOf(i2), t91);
        }
    }

    public Object c(Object obj) {
        C8651xl j;
        C5402kl c5402kl = (C5402kl) obj;
        C8651xl c8651xl = c5402kl.a;
        try {
            int i = c8651xl.c;
            Object obj2 = c8651xl.a;
            if (i == 35) {
                j = j(c5402kl);
            } else {
                if (i != 256) {
                    throw new IllegalArgumentException("Unexpected format: " + i);
                }
                j = i(c5402kl);
            }
            ((InterfaceC7188ru0) obj2).close();
            return j;
        } catch (Throwable th) {
            ((InterfaceC7188ru0) c8651xl.a).close();
            throw th;
        }
    }

    public void d() {
        ((U41) this.O).K = true;
        ((U41) this.O).e0.J();
        InterfaceC3945ew2 interfaceC3945ew2 = ((U41) this.O).W;
        if (interfaceC3945ew2 == null) {
            interfaceC3945ew2 = null;
        }
        interfaceC3945ew2.i();
        ((U41) this.O).H = new StringBuilder();
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        switch (this.N) {
            case 5:
                return;
            case 23:
                EF1 ef1 = (EF1) this.O;
                ef1.h(ef1.O);
                return;
            default:
                C3619dd2 c3619dd2 = (C3619dd2) obj;
                c3619dd2.getClass();
                C3087bW c3087bW = (C3087bW) ((C0556Fi1) this.O).O;
                if (c3087bW.e.get()) {
                    c3619dd2.close();
                    return;
                } else {
                    c3087bW.b(new D7(21, c3087bW, c3619dd2), new Q9(c3619dd2, 20));
                    return;
                }
        }
    }

    @Override // defpackage.FB0
    public int f(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long a = AbstractC7102rY2.a(keyEvent.getKeyCode());
            if (ZA0.a(a, BP0.i)) {
                i = 35;
            } else if (ZA0.a(a, BP0.j)) {
                i = 36;
            } else if (ZA0.a(a, BP0.k)) {
                i = 38;
            } else if (ZA0.a(a, BP0.l)) {
                i = 37;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long a2 = AbstractC7102rY2.a(keyEvent.getKeyCode());
            if (ZA0.a(a2, BP0.i)) {
                i = 4;
            } else if (ZA0.a(a2, BP0.j)) {
                i = 3;
            } else if (ZA0.a(a2, BP0.k)) {
                i = 6;
            } else if (ZA0.a(a2, BP0.l)) {
                i = 5;
            } else if (ZA0.a(a2, BP0.c)) {
                i = 20;
            } else if (ZA0.a(a2, BP0.t)) {
                i = 23;
            } else if (ZA0.a(a2, BP0.s)) {
                i = 22;
            } else if (ZA0.a(a2, BP0.h)) {
                i = 43;
            }
        } else if (keyEvent.isShiftPressed()) {
            long a3 = AbstractC7102rY2.a(keyEvent.getKeyCode());
            if (ZA0.a(a3, BP0.o)) {
                i = 41;
            } else if (ZA0.a(a3, BP0.p)) {
                i = 42;
            }
        } else if (keyEvent.isAltPressed()) {
            long a4 = AbstractC7102rY2.a(keyEvent.getKeyCode());
            if (ZA0.a(a4, BP0.s)) {
                i = 24;
            } else if (ZA0.a(a4, BP0.t)) {
                i = 25;
            }
        }
        return i == 0 ? ((FB0) this.O).f(keyEvent) : i;
    }

    public void g() {
        View view = (View) this.O;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // defpackage.TD1
    public Object get() {
        C5182js2 c5182js2 = (C5182js2) ((TD1) this.O).get();
        HashMap hashMap = new HashMap();
        EnumC7763uC1 enumC7763uC1 = EnumC7763uC1.N;
        Set emptySet = Collections.emptySet();
        if (emptySet == null) {
            throw new NullPointerException("Null flags");
        }
        Long l = 30000L;
        Long l2 = 86400000L;
        hashMap.put(enumC7763uC1, new C0670Gl(l.longValue(), l2.longValue(), emptySet));
        EnumC7763uC1 enumC7763uC12 = EnumC7763uC1.P;
        Set emptySet2 = Collections.emptySet();
        if (emptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        Long l3 = 1000L;
        Long l4 = 86400000L;
        hashMap.put(enumC7763uC12, new C0670Gl(l3.longValue(), l4.longValue(), emptySet2));
        EnumC7763uC1 enumC7763uC13 = EnumC7763uC1.O;
        if (Collections.emptySet() == null) {
            throw new NullPointerException("Null flags");
        }
        Long l5 = 86400000L;
        Long l6 = 86400000L;
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(GO1.N, GO1.O)));
        if (unmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(enumC7763uC13, new C0670Gl(l5.longValue(), l6.longValue(), unmodifiableSet));
        if (c5182js2 == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (hashMap.keySet().size() < EnumC7763uC1.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C0566Fl(c5182js2, hashMap);
    }

    public C8651xl i(C5402kl c5402kl) {
        byte[] bArr;
        byte b;
        C8651xl c8651xl = c5402kl.a;
        InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) c8651xl.a;
        int i = 0;
        if (((C7946uw0) ((C2258Vs0) this.O).O) == null) {
            ByteBuffer r = interfaceC7188ru0.k()[0].r();
            bArr = new byte[r.capacity()];
            r.rewind();
            r.get(bArr);
        } else {
            ByteBuffer r2 = interfaceC7188ru0.k()[0].r();
            int capacity = r2.capacity();
            byte[] bArr2 = new byte[capacity];
            r2.rewind();
            r2.get(bArr2);
            int i2 = 2;
            for (int i3 = 2; i3 + 4 <= capacity && (b = bArr2[i3]) == -1; i3 += (((bArr2[i3 + 2] & 255) << 8) | (bArr2[i3 + 3] & 255)) + 2) {
                if (b == -1 && bArr2[i3 + 1] == -38) {
                    break;
                }
            }
            while (true) {
                int i4 = i2 + 1;
                if (i4 > capacity) {
                    i = -1;
                    break;
                }
                if (bArr2[i2] == -1 && bArr2[i4] == -40) {
                    i = i2;
                    break;
                }
                i2 = i4;
            }
            if (i == -1) {
                bArr = bArr2;
            }
            bArr = Arrays.copyOfRange(bArr2, i, r2.limit());
        }
        byte[] bArr3 = bArr;
        Y50 y50 = c8651xl.b;
        Objects.requireNonNull(y50);
        return new C8651xl(bArr3, y50, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, c8651xl.d, c8651xl.e, c8651xl.f, c8651xl.g, c8651xl.h);
    }

    public C4862ib k(C4275gF2 c4275gF2, InterfaceC4258gB1 interfaceC4258gB1) {
        Object obj;
        boolean z;
        long j;
        long j2;
        List list;
        int i;
        List list2 = (List) c4275gF2.O;
        C6553pM0 c6553pM0 = new C6553pM0(list2.size());
        int size = list2.size();
        int i2 = 0;
        while (i2 < size) {
            QA1 qa1 = (QA1) list2.get(i2);
            long j3 = qa1.a;
            C6553pM0 c6553pM02 = (C6553pM0) this.O;
            int b = AbstractC3539dJ2.b(c6553pM02.O, c6553pM02.Q, j3);
            if (b < 0 || (obj = c6553pM02.P[b]) == AbstractC5297kK2.a) {
                obj = null;
            }
            PA1 pa1 = (PA1) obj;
            if (pa1 == null) {
                j2 = qa1.b;
                j = qa1.d;
                z = false;
            } else {
                long C = ((C4105fa) interfaceC4258gB1).C(pa1.b);
                long j4 = pa1.a;
                z = pa1.c;
                j = C;
                j2 = j4;
            }
            long j5 = qa1.k;
            ArrayList arrayList = (ArrayList) qa1.i;
            long j6 = qa1.a;
            c6553pM0.c(j6, new OA1(j6, qa1.b, qa1.d, qa1.e, qa1.f, j2, j, z, qa1.g, arrayList, qa1.j, j5));
            long j7 = qa1.a;
            boolean z2 = qa1.e;
            if (z2) {
                i = i2;
                list = list2;
                c6553pM02.c(j7, new PA1(qa1.b, qa1.c, z2));
            } else {
                list = list2;
                i = i2;
                c6553pM02.d(j7);
            }
            i2 = i + 1;
            list2 = list;
        }
        return new C4862ib(c6553pM0, c4275gF2);
    }

    public void l(String str) {
        U41 u41 = (U41) this.O;
        InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
        if (interfaceC3945ew2 == null) {
            interfaceC3945ew2 = null;
        }
        Set set = AbstractC7016rD0.a;
        interfaceC3945ew2.h(AbstractC7016rD0.a(str, u41.P));
    }

    public void m() {
        View view;
        View view2 = (View) this.O;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new WB1(view, 5));
    }

    public void n() {
        C3680dt0 c3680dt0 = (C3680dt0) this.O;
        synchronized (c3680dt0.n) {
            try {
                Integer num = (Integer) c3680dt0.n.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != c3680dt0.E()) {
                    c3680dt0.K();
                }
            } finally {
            }
        }
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        switch (this.N) {
            case 5:
                ((InterfaceC7188ru0) this.O).close();
                return;
            case 23:
                EF1 ef1 = (EF1) this.O;
                AbstractC9082zT2.h("In-progress recording shouldn't be null", ef1.n != null);
                if (ef1.n.X) {
                    return;
                }
                Objects.toString(th);
                ef1.h(ef1.y == null ? 8 : 6);
                return;
            default:
                return;
        }
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        C6041nJ0 c6041nJ0 = (C6041nJ0) this.O;
        AbstractC9082zT2.h("The result can only set once!", c6041nJ0.S == null);
        c6041nJ0.S = c2165Uv;
        return "ListFuture[" + this + "]";
    }

    public C0123Be0(PW pw) {
        this.N = 28;
        this.O = new C9112zb0(AbstractC5499l82.a, pw);
    }

    public C0123Be0(C6522pE1 c6522pE1) {
        this.N = 4;
        this.O = new C2258Vs0(c6522pE1);
    }

    public C0123Be0(int i) {
        this.N = i;
        switch (i) {
            case 8:
                this.O = new SparseArray(10);
                return;
            case 11:
                this.O = new C2199Vd1(new UE0[16]);
                return;
            case TYPE_ENUM_VALUE:
                this.O = (I60) MX.a.b(I60.class);
                return;
            case 16:
                this.O = new CopyOnWriteArrayList();
                new HashMap();
                return;
            case TYPE_SINT64_VALUE:
                this.O = new C6553pM0((Object) null);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.O = new LinkedHashMap();
                return;
            case 25:
                return;
            case 26:
                this.O = UP2.a;
                return;
            default:
                this.O = null;
                return;
        }
    }
}
